package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import j$.util.Objects;
import java.util.Locale;
import java.util.UUID;
import java.util.regex.Pattern;
public final class tp5 {
    public static final Pattern g = Pattern.compile("[^\\p{Alnum}]");
    public static final String h = "\\Q/\\E";
    public final iu5 a;
    public final Context b;
    public final String c;
    public final ll4 d;
    public final o83 e;
    public ua0 f;

    public tp5(Context context, String str, ll4 ll4Var, o83 o83Var) {
        if (context != null) {
            if (str != null) {
                this.b = context;
                this.c = str;
                this.d = ll4Var;
                this.e = o83Var;
                this.a = new iu5();
                return;
            }
            of6.i("appIdentifier must not be null");
            throw null;
        }
        of6.i("appContext must not be null");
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tp5.b(boolean):hl4");
    }

    public final synchronized ua0 c() {
        String str;
        ua0 ua0Var = this.f;
        if (ua0Var != null && (ua0Var.b != null || !this.e.a())) {
            return this.f;
        }
        lhe lheVar = lhe.b;
        lheVar.k("Determining Crashlytics installation ID...");
        SharedPreferences sharedPreferences = this.b.getSharedPreferences("com.google.firebase.crashlytics", 0);
        String string = sharedPreferences.getString("firebase.installation.id", null);
        lheVar.k("Cached Firebase Installation ID: " + string);
        if (this.e.a()) {
            hl4 b = b(false);
            lheVar.k("Fetched Firebase Installation ID: " + b.a);
            if (b.a == null) {
                if (string == null) {
                    str = "SYN_" + UUID.randomUUID().toString();
                } else {
                    str = string;
                }
                b = new hl4(str, null);
            }
            if (Objects.equals(b.a, string)) {
                this.f = new ua0(sharedPreferences.getString("crashlytics.installation.id", null), b.a, b.b);
            } else {
                this.f = new ua0(a(b.a, sharedPreferences), b.a, b.b);
            }
        } else if (string != null && string.startsWith("SYN_")) {
            this.f = new ua0(sharedPreferences.getString("crashlytics.installation.id", null), null, null);
        } else {
            this.f = new ua0(a("SYN_" + UUID.randomUUID().toString(), sharedPreferences), null, null);
        }
        lheVar.k("Install IDs: " + this.f);
        return this.f;
    }

    public final String d() {
        String str;
        iu5 iu5Var = this.a;
        Context context = this.b;
        synchronized (iu5Var) {
            String str2 = iu5Var.b;
            if (str2 == null) {
                String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
                if (installerPackageName == null) {
                    installerPackageName = "";
                }
                str2 = installerPackageName;
                iu5Var.b = str2;
            }
            if ("".equals(str2)) {
                str = null;
            } else {
                str = iu5Var.b;
            }
        }
        return str;
    }
}
