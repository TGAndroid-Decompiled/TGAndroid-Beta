package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import j$.util.Objects;
import java.util.Locale;
import java.util.UUID;
import java.util.regex.Pattern;
public final class bo5 {
    public static final Pattern g = Pattern.compile("[^\\p{Alnum}]");
    public static final String h = "\\Q/\\E";
    public final vt2 a;
    public final Context b;
    public final String c;
    public final vj4 d;
    public final b73 e;
    public x90 f;

    public bo5(Context context, String str, vj4 vj4Var, b73 b73Var) {
        if (context != null) {
            if (str != null) {
                this.b = context;
                this.c = str;
                this.d = vj4Var;
                this.e = b73Var;
                this.a = new Object();
                return;
            }
            wd6.i("appIdentifier must not be null");
            throw null;
        }
        wd6.i("appContext must not be null");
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

    public final defpackage.rj4 b(boolean r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bo5.b(boolean):rj4");
    }

    public final synchronized x90 c() {
        String str;
        x90 x90Var = this.f;
        if (x90Var != null && (x90Var.b != null || !this.e.a())) {
            return this.f;
        }
        jfe jfeVar = jfe.b;
        jfeVar.k("Determining Crashlytics installation ID...");
        SharedPreferences sharedPreferences = this.b.getSharedPreferences("com.google.firebase.crashlytics", 0);
        String string = sharedPreferences.getString("firebase.installation.id", null);
        jfeVar.k("Cached Firebase Installation ID: " + string);
        if (this.e.a()) {
            rj4 b = b(false);
            jfeVar.k("Fetched Firebase Installation ID: " + b.a);
            if (b.a == null) {
                if (string == null) {
                    str = "SYN_" + UUID.randomUUID().toString();
                } else {
                    str = string;
                }
                b = new rj4(str, null);
            }
            if (Objects.equals(b.a, string)) {
                this.f = new x90(sharedPreferences.getString("crashlytics.installation.id", null), b.a, b.b);
            } else {
                this.f = new x90(a(b.a, sharedPreferences), b.a, b.b);
            }
        } else if (string != null && string.startsWith("SYN_")) {
            this.f = new x90(sharedPreferences.getString("crashlytics.installation.id", null), null, null);
        } else {
            this.f = new x90(a("SYN_" + UUID.randomUUID().toString(), sharedPreferences), null, null);
        }
        jfeVar.k("Install IDs: " + this.f);
        return this.f;
    }

    public final String d() {
        String str;
        vt2 vt2Var = this.a;
        Context context = this.b;
        synchronized (vt2Var) {
            String str2 = vt2Var.a;
            if (str2 == null) {
                String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
                if (installerPackageName == null) {
                    installerPackageName = "";
                }
                str2 = installerPackageName;
                vt2Var.a = str2;
            }
            if ("".equals(str2)) {
                str = null;
            } else {
                str = vt2Var.a;
            }
        }
        return str;
    }
}
