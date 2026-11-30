package defpackage;

import android.text.TextUtils;
import android.util.Log;
import java.util.HashMap;
import org.json.JSONObject;
public final class ed3 {
    public final String a;

    public ed3(String str) {
        this.a = str;
    }

    public static void a(cn3 cn3Var, ufa ufaVar) {
        String str = ufaVar.a;
        if (str != null) {
            cn3Var.A("X-CRASHLYTICS-GOOGLE-APP-ID", str);
        }
        cn3Var.A("X-CRASHLYTICS-API-CLIENT-TYPE", "android");
        cn3Var.A("X-CRASHLYTICS-API-CLIENT-VERSION", "20.1.1");
        cn3Var.A("Accept", "application/json");
        cn3Var.A("X-CRASHLYTICS-DEVICE-MODEL", ufaVar.b);
        String str2 = ufaVar.c;
        if (str2 != null) {
            cn3Var.A("X-CRASHLYTICS-OS-BUILD-VERSION", str2);
        }
        String str3 = ufaVar.d;
        if (str3 != null) {
            cn3Var.A("X-CRASHLYTICS-OS-DISPLAY-VERSION", str3);
        }
        String str4 = ufaVar.e.c().a;
        if (str4 != null) {
            cn3Var.A("X-CRASHLYTICS-INSTALLATION-ID", str4);
        }
    }

    public static HashMap b(ufa ufaVar) {
        HashMap hashMap = new HashMap();
        hashMap.put("build_version", ufaVar.h);
        hashMap.put("display_version", ufaVar.g);
        hashMap.put("source", Integer.toString(ufaVar.i));
        String str = ufaVar.f;
        if (!TextUtils.isEmpty(str)) {
            hashMap.put("instance", str);
        }
        return hashMap;
    }

    public final JSONObject c(sk5 sk5Var) {
        int i = sk5Var.b;
        jfe jfeVar = jfe.b;
        jfeVar.k("Settings response code was: " + i);
        String str = this.a;
        if (i != 200 && i != 201 && i != 202 && i != 203) {
            String str2 = "Settings request failed; (status: " + i + ") from " + str;
            if (jfeVar.d(6)) {
                Log.e("FirebaseCrashlytics", str2, null);
            }
            return null;
        }
        String str3 = sk5Var.c;
        try {
            return new JSONObject(str3);
        } catch (Exception e) {
            jfeVar.l("Failed to parse settings JSON from ".concat(str), e);
            jfeVar.l("Settings response " + str3, null);
            return null;
        }
    }

    public ed3(String str, jnf jnfVar) {
        this.a = str;
    }
}
