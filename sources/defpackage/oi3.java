package defpackage;

import android.content.ContentResolver;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import java.util.HashMap;
import org.json.JSONObject;
public final class oi3 implements b1e {
    public final String a;

    public oi3(String str) {
        this.a = str;
    }

    public static void a(b73 b73Var, zua zuaVar) {
        String str = zuaVar.a;
        if (str != null) {
            b73Var.w("X-CRASHLYTICS-GOOGLE-APP-ID", str);
        }
        b73Var.w("X-CRASHLYTICS-API-CLIENT-TYPE", "android");
        b73Var.w("X-CRASHLYTICS-API-CLIENT-VERSION", "20.1.1");
        b73Var.w("Accept", "application/json");
        b73Var.w("X-CRASHLYTICS-DEVICE-MODEL", zuaVar.b);
        String str2 = zuaVar.c;
        if (str2 != null) {
            b73Var.w("X-CRASHLYTICS-OS-BUILD-VERSION", str2);
        }
        String str3 = zuaVar.d;
        if (str3 != null) {
            b73Var.w("X-CRASHLYTICS-OS-DISPLAY-VERSION", str3);
        }
        String str4 = zuaVar.e.c().a;
        if (str4 != null) {
            b73Var.w("X-CRASHLYTICS-INSTALLATION-ID", str4);
        }
    }

    public static HashMap b(zua zuaVar) {
        HashMap hashMap = new HashMap();
        hashMap.put("build_version", zuaVar.h);
        hashMap.put("display_version", zuaVar.g);
        hashMap.put("source", Integer.toString(zuaVar.i));
        String str = zuaVar.f;
        if (!TextUtils.isEmpty(str)) {
            hashMap.put("instance", str);
        }
        return hashMap;
    }

    public final JSONObject c(av5 av5Var) {
        int i = av5Var.b;
        vrf vrfVar = vrf.d;
        vrfVar.w4("Settings response code was: " + i);
        String str = this.a;
        if (i != 200 && i != 201 && i != 202 && i != 203) {
            String str2 = "Settings request failed; (status: " + i + ") from " + str;
            if (vrfVar.D1(6)) {
                Log.e("FirebaseCrashlytics", str2, null);
            }
            return null;
        }
        String str3 = av5Var.c;
        try {
            return new JSONObject(str3);
        } catch (Exception e) {
            vrfVar.z4("Failed to parse settings JSON from ".concat(str), e);
            vrfVar.z4("Settings response " + str3, null);
            return null;
        }
    }

    @Override
    public final Object zzp() {
        Object obj;
        boolean z;
        String str = this.a;
        ContentResolver contentResolver = bzd.g.getContentResolver();
        Uri uri = cag.a;
        synchronized (cag.class) {
            cag.c(contentResolver);
            obj = cag.k;
        }
        HashMap hashMap = cag.g;
        Boolean bool = Boolean.FALSE;
        Boolean bool2 = (Boolean) cag.a(hashMap, str, bool);
        if (bool2 != null) {
            z = bool2.booleanValue();
        } else {
            String b = cag.b(contentResolver, str);
            boolean z2 = false;
            if (b != null && !b.equals("")) {
                if (cag.c.matcher(b).matches()) {
                    bool = Boolean.TRUE;
                    z2 = true;
                } else if (!cag.d.matcher(b).matches()) {
                    Log.w("Gservices", y50.j("attempt to read gservices key ", str, " (value \"", b, "\") as boolean"));
                }
                cag.e(obj, hashMap, str, bool);
                z = z2;
            }
            bool = bool2;
            cag.e(obj, hashMap, str, bool);
            z = z2;
        }
        return Boolean.valueOf(z);
    }

    public oi3(String str, cyf cyfVar) {
        this.a = str;
    }
}
