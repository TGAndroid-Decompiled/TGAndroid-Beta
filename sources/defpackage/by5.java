package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import j$.util.Objects;
import java.util.Locale;
import java.util.UUID;
import java.util.regex.Pattern;
public final class by5 {
    public static final Pattern g = Pattern.compile("[^\\p{Alnum}]");
    public static final String h = "\\Q/\\E";
    public final dy2 a;
    public final Context b;
    public final String c;
    public final hr4 d;
    public final mb3 e;
    public pc0 f;

    public by5(Context context, String str, hr4 hr4Var, mb3 mb3Var) {
        if (context != null) {
            if (str != null) {
                this.b = context;
                this.c = str;
                this.d = hr4Var;
                this.e = mb3Var;
                this.a = new dy2((byte) 1);
                return;
            }
            po6.j("appIdentifier must not be null");
            throw null;
        }
        po6.j("appContext must not be null");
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

    public final defpackage.dr4 b(boolean r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.by5.b(boolean):dr4");
    }

    public final synchronized pc0 c() {
        String str;
        pc0 pc0Var = this.f;
        if (pc0Var != null && (pc0Var.b != null || !this.e.a())) {
            return this.f;
        }
        bbh bbhVar = bbh.d;
        bbhVar.w4("Determining Crashlytics installation ID...");
        SharedPreferences sharedPreferences = this.b.getSharedPreferences("com.google.firebase.crashlytics", 0);
        String string = sharedPreferences.getString("firebase.installation.id", null);
        bbhVar.w4("Cached Firebase Installation ID: " + string);
        if (this.e.a()) {
            dr4 b = b(false);
            bbhVar.w4("Fetched Firebase Installation ID: " + b.a);
            if (b.a == null) {
                if (string == null) {
                    str = "SYN_" + UUID.randomUUID().toString();
                } else {
                    str = string;
                }
                b = new dr4(str, null);
            }
            if (Objects.equals(b.a, string)) {
                this.f = new pc0(sharedPreferences.getString("crashlytics.installation.id", null), b.a, b.b);
            } else {
                this.f = new pc0(a(b.a, sharedPreferences), b.a, b.b);
            }
        } else if (string != null && string.startsWith("SYN_")) {
            this.f = new pc0(sharedPreferences.getString("crashlytics.installation.id", null), null, null);
        } else {
            this.f = new pc0(a("SYN_" + UUID.randomUUID().toString(), sharedPreferences), null, null);
        }
        bbhVar.w4("Install IDs: " + this.f);
        return this.f;
    }

    public final String d() {
        String str;
        dy2 dy2Var = this.a;
        Context context = this.b;
        synchronized (dy2Var) {
            String str2 = dy2Var.b;
            if (str2 == null) {
                String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
                if (installerPackageName == null) {
                    installerPackageName = "";
                }
                str2 = installerPackageName;
                dy2Var.b = str2;
            }
            if ("".equals(str2)) {
                str = null;
            } else {
                str = dy2Var.b;
            }
        }
        return str;
    }
}
