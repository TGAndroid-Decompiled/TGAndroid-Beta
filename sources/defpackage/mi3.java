package defpackage;

import android.content.ContentResolver;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import java.util.HashMap;
import org.json.JSONObject;
public final class mi3 implements szd {
    public final String a;

    public mi3(String str) {
        this.a = str;
    }

    public static void a(z63 z63Var, zta ztaVar) {
        String str = ztaVar.a;
        if (str != null) {
            z63Var.w("X-CRASHLYTICS-GOOGLE-APP-ID", str);
        }
        z63Var.w("X-CRASHLYTICS-API-CLIENT-TYPE", "android");
        z63Var.w("X-CRASHLYTICS-API-CLIENT-VERSION", "20.1.1");
        z63Var.w("Accept", "application/json");
        z63Var.w("X-CRASHLYTICS-DEVICE-MODEL", ztaVar.b);
        String str2 = ztaVar.c;
        if (str2 != null) {
            z63Var.w("X-CRASHLYTICS-OS-BUILD-VERSION", str2);
        }
        String str3 = ztaVar.d;
        if (str3 != null) {
            z63Var.w("X-CRASHLYTICS-OS-DISPLAY-VERSION", str3);
        }
        String str4 = ztaVar.e.c().a;
        if (str4 != null) {
            z63Var.w("X-CRASHLYTICS-INSTALLATION-ID", str4);
        }
    }

    public static HashMap b(zta ztaVar) {
        HashMap hashMap = new HashMap();
        hashMap.put("build_version", ztaVar.h);
        hashMap.put("display_version", ztaVar.g);
        hashMap.put("source", Integer.toString(ztaVar.i));
        String str = ztaVar.f;
        if (!TextUtils.isEmpty(str)) {
            hashMap.put("instance", str);
        }
        return hashMap;
    }

    public final JSONObject c(wu5 wu5Var) {
        int i = wu5Var.b;
        mqf mqfVar = mqf.d;
        mqfVar.w4("Settings response code was: " + i);
        String str = this.a;
        if (i != 200 && i != 201 && i != 202 && i != 203) {
            String str2 = "Settings request failed; (status: " + i + ") from " + str;
            if (mqfVar.C1(6)) {
                Log.e("FirebaseCrashlytics", str2, null);
            }
            return null;
        }
        String str3 = wu5Var.c;
        try {
            return new JSONObject(str3);
        } catch (Exception e) {
            mqfVar.z4("Failed to parse settings JSON from ".concat(str), e);
            mqfVar.z4("Settings response " + str3, null);
            return null;
        }
    }

    @Override
    public final Object zzp() {
        Object obj;
        boolean z;
        String str = this.a;
        ContentResolver contentResolver = sxd.g.getContentResolver();
        Uri uri = t8g.a;
        synchronized (t8g.class) {
            t8g.c(contentResolver);
            obj = t8g.k;
        }
        HashMap hashMap = t8g.g;
        Boolean bool = Boolean.FALSE;
        Boolean bool2 = (Boolean) t8g.a(hashMap, str, bool);
        if (bool2 != null) {
            z = bool2.booleanValue();
        } else {
            String b = t8g.b(contentResolver, str);
            boolean z2 = false;
            if (b != null && !b.equals("")) {
                if (t8g.c.matcher(b).matches()) {
                    bool = Boolean.TRUE;
                    z2 = true;
                } else if (!t8g.d.matcher(b).matches()) {
                    Log.w("Gservices", y50.j("attempt to read gservices key ", str, " (value \"", b, "\") as boolean"));
                }
                t8g.e(obj, hashMap, str, bool);
                z = z2;
            }
            bool = bool2;
            t8g.e(obj, hashMap, str, bool);
            z = z2;
        }
        return Boolean.valueOf(z);
    }

    public mi3(String str, twf twfVar) {
        this.a = str;
    }
}
