package defpackage;

import android.content.ContentResolver;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import java.util.HashMap;
import org.json.JSONObject;
public final class ud3 implements ylg {
    public final String a;

    public ud3(String str) {
        this.a = str;
    }

    public static void a(oh2 oh2Var, rfa rfaVar) {
        String str = rfaVar.a;
        if (str != null) {
            oh2Var.A("X-CRASHLYTICS-GOOGLE-APP-ID", str);
        }
        oh2Var.A("X-CRASHLYTICS-API-CLIENT-TYPE", "android");
        oh2Var.A("X-CRASHLYTICS-API-CLIENT-VERSION", "20.1.1");
        oh2Var.A("Accept", "application/json");
        oh2Var.A("X-CRASHLYTICS-DEVICE-MODEL", rfaVar.b);
        String str2 = rfaVar.c;
        if (str2 != null) {
            oh2Var.A("X-CRASHLYTICS-OS-BUILD-VERSION", str2);
        }
        String str3 = rfaVar.d;
        if (str3 != null) {
            oh2Var.A("X-CRASHLYTICS-OS-DISPLAY-VERSION", str3);
        }
        String str4 = rfaVar.e.c().a;
        if (str4 != null) {
            oh2Var.A("X-CRASHLYTICS-INSTALLATION-ID", str4);
        }
    }

    public static HashMap b(rfa rfaVar) {
        HashMap hashMap = new HashMap();
        hashMap.put("build_version", rfaVar.h);
        hashMap.put("display_version", rfaVar.g);
        hashMap.put("source", Integer.toString(rfaVar.i));
        String str = rfaVar.f;
        if (!TextUtils.isEmpty(str)) {
            hashMap.put("instance", str);
        }
        return hashMap;
    }

    public final JSONObject c(am5 am5Var) {
        int i = am5Var.b;
        qci qciVar = qci.d;
        qciVar.h("Settings response code was: " + i);
        String str = this.a;
        if (i != 200 && i != 201 && i != 202 && i != 203) {
            String str2 = "Settings request failed; (status: " + i + ") from " + str;
            if (qciVar.e(6)) {
                Log.e("FirebaseCrashlytics", str2, null);
            }
            return null;
        }
        String str3 = am5Var.c;
        try {
            return new JSONObject(str3);
        } catch (Exception e) {
            qciVar.j("Failed to parse settings JSON from ".concat(str), e);
            qciVar.j("Settings response " + str3, null);
            return null;
        }
    }

    @Override
    public final Object zzp() {
        Object obj;
        boolean z;
        String str = this.a;
        ContentResolver contentResolver = yjg.g.getContentResolver();
        Uri uri = vui.a;
        synchronized (vui.class) {
            vui.c(contentResolver);
            obj = vui.k;
        }
        HashMap hashMap = vui.g;
        Boolean bool = Boolean.FALSE;
        Boolean bool2 = (Boolean) vui.a(hashMap, str, bool);
        if (bool2 != null) {
            z = bool2.booleanValue();
        } else {
            String b = vui.b(contentResolver, str);
            boolean z2 = false;
            if (b != null && !b.equals("")) {
                if (vui.c.matcher(b).matches()) {
                    bool = Boolean.TRUE;
                    z2 = true;
                } else if (!vui.d.matcher(b).matches()) {
                    Log.w("Gservices", c50.j("attempt to read gservices key ", str, " (value \"", b, "\") as boolean"));
                }
                vui.e(obj, hashMap, str, bool);
                z = z2;
            }
            bool = bool2;
            vui.e(obj, hashMap, str, bool);
            z = z2;
        }
        return Boolean.valueOf(z);
    }

    public ud3(String str, bj5 bj5Var) {
        this.a = str;
    }
}
