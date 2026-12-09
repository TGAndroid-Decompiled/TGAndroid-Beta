package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import j$.util.Objects;
import java.util.Locale;
import java.util.UUID;
import java.util.regex.Pattern;
public final class mr5 {
    public static final Pattern g = Pattern.compile("[^\\p{Alnum}]");
    public static final String h = "\\Q/\\E";
    public final sv2 a;
    public final Context b;
    public final String c;
    public final bm4 d;
    public final y83 e;
    public fb0 f;

    public mr5(Context context, String str, bm4 bm4Var, y83 y83Var) {
        if (context != null) {
            if (str != null) {
                this.b = context;
                this.c = str;
                this.d = bm4Var;
                this.e = y83Var;
                this.a = new sv2((byte) 2);
                return;
            }
            jh6.j("appIdentifier must not be null");
            throw null;
        }
        jh6.j("appContext must not be null");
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

    public final defpackage.xl4 b(boolean r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mr5.b(boolean):xl4");
    }

    public final synchronized fb0 c() {
        String str;
        fb0 fb0Var = this.f;
        if (fb0Var != null && (fb0Var.b != null || !this.e.a())) {
            return this.f;
        }
        yje yjeVar = yje.b;
        yjeVar.k("Determining Crashlytics installation ID...");
        SharedPreferences sharedPreferences = this.b.getSharedPreferences("com.google.firebase.crashlytics", 0);
        String string = sharedPreferences.getString("firebase.installation.id", null);
        yjeVar.k("Cached Firebase Installation ID: " + string);
        if (this.e.a()) {
            xl4 b = b(false);
            yjeVar.k("Fetched Firebase Installation ID: " + b.a);
            if (b.a == null) {
                if (string == null) {
                    str = "SYN_" + UUID.randomUUID().toString();
                } else {
                    str = string;
                }
                b = new xl4(str, null);
            }
            if (Objects.equals(b.a, string)) {
                this.f = new fb0(sharedPreferences.getString("crashlytics.installation.id", null), b.a, b.b);
            } else {
                this.f = new fb0(a(b.a, sharedPreferences), b.a, b.b);
            }
        } else if (string != null && string.startsWith("SYN_")) {
            this.f = new fb0(sharedPreferences.getString("crashlytics.installation.id", null), null, null);
        } else {
            this.f = new fb0(a("SYN_" + UUID.randomUUID().toString(), sharedPreferences), null, null);
        }
        yjeVar.k("Install IDs: " + this.f);
        return this.f;
    }

    public final String d() {
        String str;
        sv2 sv2Var = this.a;
        Context context = this.b;
        synchronized (sv2Var) {
            String str2 = sv2Var.b;
            if (str2 == null) {
                String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
                if (installerPackageName == null) {
                    installerPackageName = "";
                }
                str2 = installerPackageName;
                sv2Var.b = str2;
            }
            if ("".equals(str2)) {
                str = null;
            } else {
                str = sv2Var.b;
            }
        }
        return str;
    }
}
