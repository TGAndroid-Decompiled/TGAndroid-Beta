package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import j$.util.Objects;
import java.util.Locale;
import java.util.UUID;
import java.util.regex.Pattern;
public final class ms5 {
    public static final Pattern g = Pattern.compile("[^\\p{Alnum}]");
    public static final String h = "\\Q/\\E";
    public final gx5 a;
    public final Context b;
    public final String c;
    public final mn4 d;
    public final p83 e;
    public zb0 f;

    public ms5(Context context, String str, mn4 mn4Var, p83 p83Var) {
        if (context != null) {
            if (str != null) {
                this.b = context;
                this.c = str;
                this.d = mn4Var;
                this.e = p83Var;
                this.a = new Object();
                return;
            }
            ji6.l("appIdentifier must not be null");
            throw null;
        }
        ji6.l("appContext must not be null");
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

    public final defpackage.in4 b(boolean r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ms5.b(boolean):in4");
    }

    public final synchronized zb0 c() {
        String str;
        zb0 zb0Var = this.f;
        if (zb0Var != null && (zb0Var.b != null || !this.e.a())) {
            return this.f;
        }
        k1i k1iVar = k1i.d;
        k1iVar.j("Determining Crashlytics installation ID...");
        SharedPreferences sharedPreferences = this.b.getSharedPreferences("com.google.firebase.crashlytics", 0);
        String string = sharedPreferences.getString("firebase.installation.id", null);
        k1iVar.j("Cached Firebase Installation ID: " + string);
        if (this.e.a()) {
            in4 b = b(false);
            k1iVar.j("Fetched Firebase Installation ID: " + b.a);
            if (b.a == null) {
                if (string == null) {
                    str = "SYN_" + UUID.randomUUID().toString();
                } else {
                    str = string;
                }
                b = new in4(str, null);
            }
            if (Objects.equals(b.a, string)) {
                this.f = new zb0(sharedPreferences.getString("crashlytics.installation.id", null), b.a, b.b);
            } else {
                this.f = new zb0(a(b.a, sharedPreferences), b.a, b.b);
            }
        } else if (string != null && string.startsWith("SYN_")) {
            this.f = new zb0(sharedPreferences.getString("crashlytics.installation.id", null), null, null);
        } else {
            this.f = new zb0(a("SYN_" + UUID.randomUUID().toString(), sharedPreferences), null, null);
        }
        k1iVar.j("Install IDs: " + this.f);
        return this.f;
    }

    public final String d() {
        String str;
        gx5 gx5Var = this.a;
        Context context = this.b;
        synchronized (gx5Var) {
            String str2 = gx5Var.a;
            if (str2 == null) {
                String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
                if (installerPackageName == null) {
                    installerPackageName = "";
                }
                str2 = installerPackageName;
                gx5Var.a = str2;
            }
            if ("".equals(str2)) {
                str = null;
            } else {
                str = gx5Var.a;
            }
        }
        return str;
    }
}
