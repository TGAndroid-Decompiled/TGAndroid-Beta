package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import j$.util.Objects;
import java.util.Locale;
import java.util.UUID;
import java.util.regex.Pattern;
public final class sn5 {
    public static final Pattern g = Pattern.compile("[^\\p{Alnum}]");
    public static final String h = "\\Q/\\E";
    public final ru2 a;
    public final Context b;
    public final String c;
    public final xj4 d;
    public final x73 e;
    public xa0 f;

    public sn5(Context context, String str, xj4 xj4Var, x73 x73Var) {
        if (context != null) {
            if (str != null) {
                this.b = context;
                this.c = str;
                this.d = xj4Var;
                this.e = x73Var;
                this.a = new Object();
                return;
            }
            no5.i("appIdentifier must not be null");
            throw null;
        }
        no5.i("appContext must not be null");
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

    public final defpackage.tj4 b(boolean r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sn5.b(boolean):tj4");
    }

    public final synchronized xa0 c() {
        String str;
        xa0 xa0Var = this.f;
        if (xa0Var != null && (xa0Var.b != null || !this.e.a())) {
            return this.f;
        }
        dee deeVar = dee.b;
        deeVar.k("Determining Crashlytics installation ID...");
        SharedPreferences sharedPreferences = this.b.getSharedPreferences("com.google.firebase.crashlytics", 0);
        String string = sharedPreferences.getString("firebase.installation.id", null);
        deeVar.k("Cached Firebase Installation ID: " + string);
        if (this.e.a()) {
            tj4 b = b(false);
            deeVar.k("Fetched Firebase Installation ID: " + b.a);
            if (b.a == null) {
                if (string == null) {
                    str = "SYN_" + UUID.randomUUID().toString();
                } else {
                    str = string;
                }
                b = new tj4(str, null);
            }
            if (Objects.equals(b.a, string)) {
                this.f = new xa0(sharedPreferences.getString("crashlytics.installation.id", null), b.a, b.b);
            } else {
                this.f = new xa0(a(b.a, sharedPreferences), b.a, b.b);
            }
        } else if (string != null && string.startsWith("SYN_")) {
            this.f = new xa0(sharedPreferences.getString("crashlytics.installation.id", null), null, null);
        } else {
            this.f = new xa0(a("SYN_" + UUID.randomUUID().toString(), sharedPreferences), null, null);
        }
        deeVar.k("Install IDs: " + this.f);
        return this.f;
    }

    public final String d() {
        String str;
        ru2 ru2Var = this.a;
        Context context = this.b;
        synchronized (ru2Var) {
            String str2 = ru2Var.a;
            if (str2 == null) {
                String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
                if (installerPackageName == null) {
                    installerPackageName = "";
                }
                str2 = installerPackageName;
                ru2Var.a = str2;
            }
            if ("".equals(str2)) {
                str = null;
            } else {
                str = ru2Var.a;
            }
        }
        return str;
    }
}
