package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import j$.util.Objects;
import java.util.Locale;
import java.util.UUID;
import java.util.regex.Pattern;
public final class ls5 {
    public static final Pattern g = Pattern.compile("[^\\p{Alnum}]");
    public static final String h = "\\Q/\\E";
    public final cw2 a;
    public final Context b;
    public final String c;
    public final sm4 d;
    public final k93 e;
    public gb0 f;

    public ls5(Context context, String str, sm4 sm4Var, k93 k93Var) {
        if (context != null) {
            if (str != null) {
                this.b = context;
                this.c = str;
                this.d = sm4Var;
                this.e = k93Var;
                this.a = new Object();
                return;
            }
            ji6.j("appIdentifier must not be null");
            throw null;
        }
        ji6.j("appContext must not be null");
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

    public final defpackage.om4 b(boolean r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ls5.b(boolean):om4");
    }

    public final synchronized gb0 c() {
        String str;
        gb0 gb0Var = this.f;
        if (gb0Var != null && (gb0Var.b != null || !this.e.a())) {
            return this.f;
        }
        yle yleVar = yle.b;
        yleVar.k("Determining Crashlytics installation ID...");
        SharedPreferences sharedPreferences = this.b.getSharedPreferences("com.google.firebase.crashlytics", 0);
        String string = sharedPreferences.getString("firebase.installation.id", null);
        yleVar.k("Cached Firebase Installation ID: " + string);
        if (this.e.a()) {
            om4 b = b(false);
            yleVar.k("Fetched Firebase Installation ID: " + b.a);
            if (b.a == null) {
                if (string == null) {
                    str = "SYN_" + UUID.randomUUID().toString();
                } else {
                    str = string;
                }
                b = new om4(str, null);
            }
            if (Objects.equals(b.a, string)) {
                this.f = new gb0(sharedPreferences.getString("crashlytics.installation.id", null), b.a, b.b);
            } else {
                this.f = new gb0(a(b.a, sharedPreferences), b.a, b.b);
            }
        } else if (string != null && string.startsWith("SYN_")) {
            this.f = new gb0(sharedPreferences.getString("crashlytics.installation.id", null), null, null);
        } else {
            this.f = new gb0(a("SYN_" + UUID.randomUUID().toString(), sharedPreferences), null, null);
        }
        yleVar.k("Install IDs: " + this.f);
        return this.f;
    }

    public final String d() {
        String str;
        cw2 cw2Var = this.a;
        Context context = this.b;
        synchronized (cw2Var) {
            String str2 = cw2Var.a;
            if (str2 == null) {
                String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
                if (installerPackageName == null) {
                    installerPackageName = "";
                }
                str2 = installerPackageName;
                cw2Var.a = str2;
            }
            if ("".equals(str2)) {
                str = null;
            } else {
                str = cw2Var.a;
            }
        }
        return str;
    }
}
