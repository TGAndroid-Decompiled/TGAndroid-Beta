package defpackage;

import android.content.ContentResolver;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import java.util.HashMap;
import org.json.JSONObject;
public final class cf3 implements emd {
    public final String a;

    public cf3(String str) {
        this.a = str;
    }

    public static void a(xo3 xo3Var, bka bkaVar) {
        String str = bkaVar.a;
        if (str != null) {
            xo3Var.A("X-CRASHLYTICS-GOOGLE-APP-ID", str);
        }
        xo3Var.A("X-CRASHLYTICS-API-CLIENT-TYPE", "android");
        xo3Var.A("X-CRASHLYTICS-API-CLIENT-VERSION", "20.1.1");
        xo3Var.A("Accept", "application/json");
        xo3Var.A("X-CRASHLYTICS-DEVICE-MODEL", bkaVar.b);
        String str2 = bkaVar.c;
        if (str2 != null) {
            xo3Var.A("X-CRASHLYTICS-OS-BUILD-VERSION", str2);
        }
        String str3 = bkaVar.d;
        if (str3 != null) {
            xo3Var.A("X-CRASHLYTICS-OS-DISPLAY-VERSION", str3);
        }
        String str4 = bkaVar.e.c().a;
        if (str4 != null) {
            xo3Var.A("X-CRASHLYTICS-INSTALLATION-ID", str4);
        }
    }

    public static HashMap b(bka bkaVar) {
        HashMap hashMap = new HashMap();
        hashMap.put("build_version", bkaVar.h);
        hashMap.put("display_version", bkaVar.g);
        hashMap.put("source", Integer.toString(bkaVar.i));
        String str = bkaVar.f;
        if (!TextUtils.isEmpty(str)) {
            hashMap.put("instance", str);
        }
        return hashMap;
    }

    public final JSONObject c(co5 co5Var) {
        int i = co5Var.b;
        yje yjeVar = yje.b;
        yjeVar.k("Settings response code was: " + i);
        String str = this.a;
        if (i != 200 && i != 201 && i != 202 && i != 203) {
            String str2 = "Settings request failed; (status: " + i + ") from " + str;
            if (yjeVar.f(6)) {
                Log.e("FirebaseCrashlytics", str2, null);
            }
            return null;
        }
        String str3 = co5Var.c;
        try {
            return new JSONObject(str3);
        } catch (Exception e) {
            yjeVar.m("Failed to parse settings JSON from ".concat(str), e);
            yjeVar.m("Settings response " + str3, null);
            return null;
        }
    }

    @Override
    public final Object zzp() {
        Object obj;
        boolean z;
        String str = this.a;
        ContentResolver contentResolver = ekd.g.getContentResolver();
        Uri uri = mvf.a;
        synchronized (mvf.class) {
            mvf.c(contentResolver);
            obj = mvf.k;
        }
        HashMap hashMap = mvf.g;
        Boolean bool = Boolean.FALSE;
        Boolean bool2 = (Boolean) mvf.a(hashMap, str, bool);
        if (bool2 != null) {
            z = bool2.booleanValue();
        } else {
            String b = mvf.b(contentResolver, str);
            boolean z2 = false;
            if (b != null && !b.equals("")) {
                if (mvf.c.matcher(b).matches()) {
                    bool = Boolean.TRUE;
                    z2 = true;
                } else if (!mvf.d.matcher(b).matches()) {
                    Log.w("Gservices", k10.j("attempt to read gservices key ", str, " (value \"", b, "\") as boolean"));
                }
                mvf.e(obj, hashMap, str, bool);
                z = z2;
            }
            bool = bool2;
            mvf.e(obj, hashMap, str, bool);
            z = z2;
        }
        return Boolean.valueOf(z);
    }

    public cf3(String str, zrf zrfVar) {
        this.a = str;
    }
}
