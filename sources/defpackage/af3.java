package defpackage;

import android.content.ContentResolver;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import java.util.HashMap;
import org.json.JSONObject;
public final class af3 implements xld {
    public final String a;

    public af3(String str) {
        this.a = str;
    }

    public static void a(wo3 wo3Var, uja ujaVar) {
        String str = ujaVar.a;
        if (str != null) {
            wo3Var.A("X-CRASHLYTICS-GOOGLE-APP-ID", str);
        }
        wo3Var.A("X-CRASHLYTICS-API-CLIENT-TYPE", "android");
        wo3Var.A("X-CRASHLYTICS-API-CLIENT-VERSION", "20.1.1");
        wo3Var.A("Accept", "application/json");
        wo3Var.A("X-CRASHLYTICS-DEVICE-MODEL", ujaVar.b);
        String str2 = ujaVar.c;
        if (str2 != null) {
            wo3Var.A("X-CRASHLYTICS-OS-BUILD-VERSION", str2);
        }
        String str3 = ujaVar.d;
        if (str3 != null) {
            wo3Var.A("X-CRASHLYTICS-OS-DISPLAY-VERSION", str3);
        }
        String str4 = ujaVar.e.c().a;
        if (str4 != null) {
            wo3Var.A("X-CRASHLYTICS-INSTALLATION-ID", str4);
        }
    }

    public static HashMap b(uja ujaVar) {
        HashMap hashMap = new HashMap();
        hashMap.put("build_version", ujaVar.h);
        hashMap.put("display_version", ujaVar.g);
        hashMap.put("source", Integer.toString(ujaVar.i));
        String str = ujaVar.f;
        if (!TextUtils.isEmpty(str)) {
            hashMap.put("instance", str);
        }
        return hashMap;
    }

    public final JSONObject c(bo5 bo5Var) {
        int i = bo5Var.b;
        rje rjeVar = rje.b;
        rjeVar.k("Settings response code was: " + i);
        String str = this.a;
        if (i != 200 && i != 201 && i != 202 && i != 203) {
            String str2 = "Settings request failed; (status: " + i + ") from " + str;
            if (rjeVar.f(6)) {
                Log.e("FirebaseCrashlytics", str2, null);
            }
            return null;
        }
        String str3 = bo5Var.c;
        try {
            return new JSONObject(str3);
        } catch (Exception e) {
            rjeVar.l("Failed to parse settings JSON from ".concat(str), e);
            rjeVar.l("Settings response " + str3, null);
            return null;
        }
    }

    @Override
    public final Object zzp() {
        Object obj;
        boolean z;
        String str = this.a;
        ContentResolver contentResolver = wjd.g.getContentResolver();
        Uri uri = evf.a;
        synchronized (evf.class) {
            evf.c(contentResolver);
            obj = evf.k;
        }
        HashMap hashMap = evf.g;
        Boolean bool = Boolean.FALSE;
        Boolean bool2 = (Boolean) evf.a(hashMap, str, bool);
        if (bool2 != null) {
            z = bool2.booleanValue();
        } else {
            String b = evf.b(contentResolver, str);
            boolean z2 = false;
            if (b != null && !b.equals("")) {
                if (evf.c.matcher(b).matches()) {
                    bool = Boolean.TRUE;
                    z2 = true;
                } else if (!evf.d.matcher(b).matches()) {
                    Log.w("Gservices", j10.j("attempt to read gservices key ", str, " (value \"", b, "\") as boolean"));
                }
                evf.e(obj, hashMap, str, bool);
                z = z2;
            }
            bool = bool2;
            evf.e(obj, hashMap, str, bool);
            z = z2;
        }
        return Boolean.valueOf(z);
    }

    public af3(String str, rrf rrfVar) {
        this.a = str;
    }
}
