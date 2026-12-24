package defpackage;

import android.content.ContentResolver;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import java.util.HashMap;
import org.json.JSONObject;
public final class kf3 implements lrd {
    public final byte a;
    public final String b;

    public kf3(String str, gxf gxfVar) {
        this.a = (byte) 0;
        this.b = str;
    }

    public static void a(ue3 ue3Var, jna jnaVar) {
        String str = jnaVar.a;
        if (str != null) {
            ue3Var.z("X-CRASHLYTICS-GOOGLE-APP-ID", str);
        }
        ue3Var.z("X-CRASHLYTICS-API-CLIENT-TYPE", "android");
        ue3Var.z("X-CRASHLYTICS-API-CLIENT-VERSION", "20.1.1");
        ue3Var.z("Accept", "application/json");
        ue3Var.z("X-CRASHLYTICS-DEVICE-MODEL", jnaVar.b);
        String str2 = jnaVar.c;
        if (str2 != null) {
            ue3Var.z("X-CRASHLYTICS-OS-BUILD-VERSION", str2);
        }
        String str3 = jnaVar.d;
        if (str3 != null) {
            ue3Var.z("X-CRASHLYTICS-OS-DISPLAY-VERSION", str3);
        }
        String str4 = jnaVar.e.c().a;
        if (str4 != null) {
            ue3Var.z("X-CRASHLYTICS-INSTALLATION-ID", str4);
        }
    }

    public static HashMap b(jna jnaVar) {
        HashMap hashMap = new HashMap();
        hashMap.put("build_version", jnaVar.h);
        hashMap.put("display_version", jnaVar.g);
        hashMap.put("source", Integer.toString(jnaVar.i));
        String str = jnaVar.f;
        if (!TextUtils.isEmpty(str)) {
            hashMap.put("instance", str);
        }
        return hashMap;
    }

    public final JSONObject c(mp5 mp5Var) {
        int i = mp5Var.b;
        gpe gpeVar = gpe.b;
        gpeVar.l("Settings response code was: " + i);
        String str = this.b;
        if (i != 200 && i != 201 && i != 202 && i != 203) {
            String str2 = "Settings request failed; (status: " + i + ") from " + str;
            if (gpeVar.e(6)) {
                Log.e("FirebaseCrashlytics", str2, null);
            }
            return null;
        }
        String str3 = mp5Var.c;
        try {
            return new JSONObject(str3);
        } catch (Exception e) {
            gpeVar.m("Failed to parse settings JSON from ".concat(str), e);
            gpeVar.m("Settings response " + str3, null);
            return null;
        }
    }

    public final String toString() {
        switch (this.a) {
            case 2:
                return "<" + this.b + '>';
            default:
                return super.toString();
        }
    }

    @Override
    public final Object zzp() {
        Object obj;
        boolean z;
        String str = this.b;
        ContentResolver contentResolver = lpd.g.getContentResolver();
        Uri uri = s0g.a;
        synchronized (s0g.class) {
            s0g.c(contentResolver);
            obj = s0g.k;
        }
        HashMap hashMap = s0g.g;
        Boolean bool = Boolean.FALSE;
        Boolean bool2 = (Boolean) s0g.a(hashMap, str, bool);
        if (bool2 != null) {
            z = bool2.booleanValue();
        } else {
            String b = s0g.b(contentResolver, str);
            boolean z2 = false;
            if (b != null && !b.equals("")) {
                if (s0g.c.matcher(b).matches()) {
                    bool = Boolean.TRUE;
                    z2 = true;
                } else if (!s0g.d.matcher(b).matches()) {
                    Log.w("Gservices", o40.k("attempt to read gservices key ", str, " (value \"", b, "\") as boolean"));
                }
                s0g.e(obj, hashMap, str, bool);
                z = z2;
            }
            bool = bool2;
            s0g.e(obj, hashMap, str, bool);
            z = z2;
        }
        return Boolean.valueOf(z);
    }

    public kf3(String str, byte b) {
        this.a = b;
        this.b = str;
    }
}
