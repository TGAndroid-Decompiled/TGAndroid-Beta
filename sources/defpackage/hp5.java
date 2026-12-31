package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import j$.util.Objects;
import java.util.Locale;
import java.util.UUID;
import java.util.regex.Pattern;
public final class hp5 {
    public static final Pattern g = Pattern.compile("[^\\p{Alnum}]");
    public static final String h = "\\Q/\\E";
    public final b93 a;
    public final Context b;
    public final String c;
    public final al4 d;
    public final b73 e;
    public ub0 f;

    public hp5(Context context, String str, al4 al4Var, b73 b73Var) {
        if (context != null) {
            if (str != null) {
                this.b = context;
                this.c = str;
                this.d = al4Var;
                this.e = b73Var;
                this.a = new Object();
                return;
            }
            qf6.j("appIdentifier must not be null");
            throw null;
        }
        qf6.j("appContext must not be null");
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

    public final defpackage.wk4 b(boolean r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hp5.b(boolean):wk4");
    }

    public final synchronized ub0 c() {
        String str;
        ub0 ub0Var = this.f;
        if (ub0Var != null && (ub0Var.b != null || !this.e.a())) {
            return this.f;
        }
        qci qciVar = qci.d;
        qciVar.h("Determining Crashlytics installation ID...");
        SharedPreferences sharedPreferences = this.b.getSharedPreferences("com.google.firebase.crashlytics", 0);
        String string = sharedPreferences.getString("firebase.installation.id", null);
        qciVar.h("Cached Firebase Installation ID: " + string);
        if (this.e.a()) {
            wk4 b = b(false);
            qciVar.h("Fetched Firebase Installation ID: " + b.a);
            if (b.a == null) {
                if (string == null) {
                    str = "SYN_" + UUID.randomUUID().toString();
                } else {
                    str = string;
                }
                b = new wk4(str, null);
            }
            if (Objects.equals(b.a, string)) {
                this.f = new ub0(sharedPreferences.getString("crashlytics.installation.id", null), b.a, b.b);
            } else {
                this.f = new ub0(a(b.a, sharedPreferences), b.a, b.b);
            }
        } else if (string != null && string.startsWith("SYN_")) {
            this.f = new ub0(sharedPreferences.getString("crashlytics.installation.id", null), null, null);
        } else {
            this.f = new ub0(a("SYN_" + UUID.randomUUID().toString(), sharedPreferences), null, null);
        }
        qciVar.h("Install IDs: " + this.f);
        return this.f;
    }

    public final String d() {
        String str;
        b93 b93Var = this.a;
        Context context = this.b;
        synchronized (b93Var) {
            String str2 = (String) b93Var.a;
            if (str2 == null) {
                String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
                if (installerPackageName == null) {
                    installerPackageName = "";
                }
                str2 = installerPackageName;
                b93Var.a = str2;
            }
            if ("".equals(str2)) {
                str = null;
            } else {
                str = (String) b93Var.a;
            }
        }
        return str;
    }
}
