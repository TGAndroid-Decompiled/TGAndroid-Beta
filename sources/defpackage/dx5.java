package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import j$.util.Objects;
import java.util.Locale;
import java.util.UUID;
import java.util.regex.Pattern;
public final class dx5 {
    public static final Pattern g = Pattern.compile("[^\\p{Alnum}]");
    public static final String h = "\\Q/\\E";
    public final ah3 a;
    public final Context b;
    public final String c;
    public final jq4 d;
    public final qa3 e;
    public rb0 f;

    public dx5(Context context, String str, jq4 jq4Var, qa3 qa3Var) {
        if (context != null) {
            if (str != null) {
                this.b = context;
                this.c = str;
                this.d = jq4Var;
                this.e = qa3Var;
                this.a = new Object();
                return;
            }
            nn6.k("appIdentifier must not be null");
            throw null;
        }
        nn6.k("appContext must not be null");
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

    public final defpackage.fq4 b(boolean r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dx5.b(boolean):fq4");
    }

    public final synchronized rb0 c() {
        String str;
        rb0 rb0Var = this.f;
        if (rb0Var != null && (rb0Var.b != null || !this.e.a())) {
            return this.f;
        }
        ipf ipfVar = ipf.d;
        ipfVar.w4("Determining Crashlytics installation ID...");
        SharedPreferences sharedPreferences = this.b.getSharedPreferences("com.google.firebase.crashlytics", 0);
        String string = sharedPreferences.getString("firebase.installation.id", null);
        ipfVar.w4("Cached Firebase Installation ID: " + string);
        if (this.e.a()) {
            fq4 b = b(false);
            ipfVar.w4("Fetched Firebase Installation ID: " + b.a);
            if (b.a == null) {
                if (string == null) {
                    str = "SYN_" + UUID.randomUUID().toString();
                } else {
                    str = string;
                }
                b = new fq4(str, null);
            }
            if (Objects.equals(b.a, string)) {
                this.f = new rb0(sharedPreferences.getString("crashlytics.installation.id", null), b.a, b.b);
            } else {
                this.f = new rb0(a(b.a, sharedPreferences), b.a, b.b);
            }
        } else if (string != null && string.startsWith("SYN_")) {
            this.f = new rb0(sharedPreferences.getString("crashlytics.installation.id", null), null, null);
        } else {
            this.f = new rb0(a("SYN_" + UUID.randomUUID().toString(), sharedPreferences), null, null);
        }
        ipfVar.w4("Install IDs: " + this.f);
        return this.f;
    }

    public final String d() {
        String str;
        ah3 ah3Var = this.a;
        Context context = this.b;
        synchronized (ah3Var) {
            String str2 = (String) ah3Var.a;
            if (str2 == null) {
                String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
                if (installerPackageName == null) {
                    installerPackageName = "";
                }
                str2 = installerPackageName;
                ah3Var.a = str2;
            }
            if ("".equals(str2)) {
                str = null;
            } else {
                str = (String) ah3Var.a;
            }
        }
        return str;
    }
}
