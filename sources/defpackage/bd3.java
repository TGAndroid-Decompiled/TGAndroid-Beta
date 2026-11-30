package defpackage;

import android.text.TextUtils;
import android.util.Log;
import java.util.HashMap;
import org.json.JSONObject;
public final class bd3 {
    public String a;

    public static void a(zm3 zm3Var, oea oeaVar) {
        String str = oeaVar.a;
        if (str != null) {
            zm3Var.A("X-CRASHLYTICS-GOOGLE-APP-ID", str);
        }
        zm3Var.A("X-CRASHLYTICS-API-CLIENT-TYPE", "android");
        zm3Var.A("X-CRASHLYTICS-API-CLIENT-VERSION", "20.1.1");
        zm3Var.A("Accept", "application/json");
        zm3Var.A("X-CRASHLYTICS-DEVICE-MODEL", oeaVar.b);
        String str2 = oeaVar.c;
        if (str2 != null) {
            zm3Var.A("X-CRASHLYTICS-OS-BUILD-VERSION", str2);
        }
        String str3 = oeaVar.d;
        if (str3 != null) {
            zm3Var.A("X-CRASHLYTICS-OS-DISPLAY-VERSION", str3);
        }
        String str4 = oeaVar.e.c().a;
        if (str4 != null) {
            zm3Var.A("X-CRASHLYTICS-INSTALLATION-ID", str4);
        }
    }

    public static HashMap b(oea oeaVar) {
        HashMap hashMap = new HashMap();
        hashMap.put("build_version", oeaVar.h);
        hashMap.put("display_version", oeaVar.g);
        hashMap.put("source", Integer.toString(oeaVar.i));
        String str = oeaVar.f;
        if (!TextUtils.isEmpty(str)) {
            hashMap.put("instance", str);
        }
        return hashMap;
    }

    public final JSONObject c(oj5 oj5Var) {
        String str = this.a;
        int i = oj5Var.b;
        pde pdeVar = pde.b;
        pdeVar.k("Settings response code was: " + i);
        if (i != 200 && i != 201 && i != 202 && i != 203) {
            String d = a2f.d("Settings request failed; (status: ", i, ") from ", str);
            if (pdeVar.d(6)) {
                Log.e("FirebaseCrashlytics", d, null);
            }
            return null;
        }
        String str2 = oj5Var.c;
        try {
            return new JSONObject(str2);
        } catch (Exception e) {
            pdeVar.l("Failed to parse settings JSON from ".concat(str), e);
            pdeVar.l("Settings response " + str2, null);
            return null;
        }
    }
}
