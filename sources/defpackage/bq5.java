package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import j$.util.Objects;
import java.util.Locale;
import java.util.UUID;
import java.util.regex.Pattern;
public final class bq5 {
    public static final Pattern g = Pattern.compile("[^\\p{Alnum}]");
    public static final String h = "\\Q/\\E";
    public final qu5 a;
    public final Context b;
    public final String c;
    public final vl4 d;
    public final o83 e;
    public va0 f;

    public bq5(Context context, String str, vl4 vl4Var, o83 o83Var) {
        if (context != null) {
            if (str != null) {
                this.b = context;
                this.c = str;
                this.d = vl4Var;
                this.e = o83Var;
                this.a = new Object();
                return;
            }
            zf6.i("appIdentifier must not be null");
            throw null;
        }
        zf6.i("appContext must not be null");
        throw null;
    }

    public final synchronized String a(String str, SharedPreferences sharedPreferences) {
        String lowerCase;
        lowerCase = g.matcher(UUID.randomUUID().toString()).replaceAll("").toLowerCase(Locale.US);
        String str2 = "Created new Crashlytics installation ID: " + lowerCase + " for FID: " + str;
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", str2, null);
        }
        sharedPreferences.edit().putString("crashlytics.installation.id", lowerCase).putString("firebase.installation.id", str).apply();
        return lowerCase;
    }

    public final defpackage.rl4 b(boolean r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bq5.b(boolean):rl4");
    }

    public final synchronized va0 c() {
        String str;
        va0 va0Var = this.f;
        if (va0Var != null && (va0Var.b != null || !this.e.a())) {
            return this.f;
        }
        aje ajeVar = aje.b;
        ajeVar.k("Determining Crashlytics installation ID...");
        SharedPreferences sharedPreferences = this.b.getSharedPreferences("com.google.firebase.crashlytics", 0);
        String string = sharedPreferences.getString("firebase.installation.id", null);
        ajeVar.k("Cached Firebase Installation ID: " + string);
        if (this.e.a()) {
            rl4 b = b(false);
            ajeVar.k("Fetched Firebase Installation ID: " + b.a);
            if (b.a == null) {
                if (string == null) {
                    str = "SYN_" + UUID.randomUUID().toString();
                } else {
                    str = string;
                }
                b = new rl4(str, null);
            }
            if (Objects.equals(b.a, string)) {
                this.f = new va0(sharedPreferences.getString("crashlytics.installation.id", null), b.a, b.b);
            } else {
                this.f = new va0(a(b.a, sharedPreferences), b.a, b.b);
            }
        } else if (string != null && string.startsWith("SYN_")) {
            this.f = new va0(sharedPreferences.getString("crashlytics.installation.id", null), null, null);
        } else {
            this.f = new va0(a("SYN_" + UUID.randomUUID().toString(), sharedPreferences), null, null);
        }
        ajeVar.k("Install IDs: " + this.f);
        return this.f;
    }

    public final String d() {
        String str;
        qu5 qu5Var = this.a;
        Context context = this.b;
        synchronized (qu5Var) {
            String str2 = qu5Var.a;
            if (str2 == null) {
                String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
                if (installerPackageName == null) {
                    installerPackageName = "";
                }
                str2 = installerPackageName;
                qu5Var.a = str2;
            }
            if ("".equals(str2)) {
                str = null;
            } else {
                str = qu5Var.a;
            }
        }
        return str;
    }
}
