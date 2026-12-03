package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import j$.util.Objects;
import java.util.Locale;
import java.util.UUID;
import java.util.regex.Pattern;
public final class up5 {
    public static final Pattern g = Pattern.compile("[^\\p{Alnum}]");
    public static final String h = "\\Q/\\E";
    public final ju5 a;
    public final Context b;
    public final String c;
    public final ll4 d;
    public final p83 e;
    public va0 f;

    public up5(Context context, String str, ll4 ll4Var, p83 p83Var) {
        if (context != null) {
            if (str != null) {
                this.b = context;
                this.c = str;
                this.d = ll4Var;
                this.e = p83Var;
                this.a = new ju5();
                return;
            }
            pf6.i("appIdentifier must not be null");
            throw null;
        }
        pf6.i("appContext must not be null");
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

    public final defpackage.hl4 b(boolean r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.up5.b(boolean):hl4");
    }

    public final synchronized va0 c() {
        String str;
        va0 va0Var = this.f;
        if (va0Var != null && (va0Var.b != null || !this.e.a())) {
            return this.f;
        }
        khe kheVar = khe.b;
        kheVar.k("Determining Crashlytics installation ID...");
        SharedPreferences sharedPreferences = this.b.getSharedPreferences("com.google.firebase.crashlytics", 0);
        String string = sharedPreferences.getString("firebase.installation.id", null);
        kheVar.k("Cached Firebase Installation ID: " + string);
        if (this.e.a()) {
            hl4 b = b(false);
            kheVar.k("Fetched Firebase Installation ID: " + b.a);
            if (b.a == null) {
                if (string == null) {
                    str = "SYN_" + UUID.randomUUID().toString();
                } else {
                    str = string;
                }
                b = new hl4(str, null);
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
        kheVar.k("Install IDs: " + this.f);
        return this.f;
    }

    public final String d() {
        String str;
        ju5 ju5Var = this.a;
        Context context = this.b;
        synchronized (ju5Var) {
            String str2 = ju5Var.b;
            if (str2 == null) {
                String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
                if (installerPackageName == null) {
                    installerPackageName = "";
                }
                str2 = installerPackageName;
                ju5Var.b = str2;
            }
            if ("".equals(str2)) {
                str = null;
            } else {
                str = ju5Var.b;
            }
        }
        return str;
    }
}
