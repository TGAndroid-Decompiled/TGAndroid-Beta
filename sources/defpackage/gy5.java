package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import j$.util.Objects;
import java.util.Locale;
import java.util.UUID;
import java.util.regex.Pattern;
public final class gy5 {
    public static final Pattern g = Pattern.compile("[^\\p{Alnum}]");
    public static final String h = "\\Q/\\E";
    public final a36 a;
    public final Context b;
    public final String c;
    public final or4 d;
    public final sb3 e;
    public rc0 f;

    public gy5(Context context, String str, or4 or4Var, sb3 sb3Var) {
        if (context != null) {
            if (str != null) {
                this.b = context;
                this.c = str;
                this.d = or4Var;
                this.e = sb3Var;
                this.a = new a36((byte) 0);
                return;
            }
            to6.k("appIdentifier must not be null");
            throw null;
        }
        to6.k("appContext must not be null");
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

    public final defpackage.kr4 b(boolean r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gy5.b(boolean):kr4");
    }

    public final synchronized rc0 c() {
        String str;
        rc0 rc0Var = this.f;
        if (rc0Var != null && (rc0Var.b != null || !this.e.a())) {
            return this.f;
        }
        mqf mqfVar = mqf.d;
        mqfVar.w4("Determining Crashlytics installation ID...");
        SharedPreferences sharedPreferences = this.b.getSharedPreferences("com.google.firebase.crashlytics", 0);
        String string = sharedPreferences.getString("firebase.installation.id", null);
        mqfVar.w4("Cached Firebase Installation ID: " + string);
        if (this.e.a()) {
            kr4 b = b(false);
            mqfVar.w4("Fetched Firebase Installation ID: " + b.a);
            if (b.a == null) {
                if (string == null) {
                    str = "SYN_" + UUID.randomUUID().toString();
                } else {
                    str = string;
                }
                b = new kr4(str, null);
            }
            if (Objects.equals(b.a, string)) {
                this.f = new rc0(sharedPreferences.getString("crashlytics.installation.id", null), b.a, b.b);
            } else {
                this.f = new rc0(a(b.a, sharedPreferences), b.a, b.b);
            }
        } else if (string != null && string.startsWith("SYN_")) {
            this.f = new rc0(sharedPreferences.getString("crashlytics.installation.id", null), null, null);
        } else {
            this.f = new rc0(a("SYN_" + UUID.randomUUID().toString(), sharedPreferences), null, null);
        }
        mqfVar.w4("Install IDs: " + this.f);
        return this.f;
    }

    public final String d() {
        String str;
        a36 a36Var = this.a;
        Context context = this.b;
        synchronized (a36Var) {
            String str2 = a36Var.b;
            if (str2 == null) {
                String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
                if (installerPackageName == null) {
                    installerPackageName = "";
                }
                str2 = installerPackageName;
                a36Var.b = str2;
            }
            if ("".equals(str2)) {
                str = null;
            } else {
                str = a36Var.b;
            }
        }
        return str;
    }
}
