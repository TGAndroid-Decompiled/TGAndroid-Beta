package defpackage;

import android.text.TextUtils;
import android.util.Log;
import j$.util.Objects;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;
public final class se3 {
    public String a;

    public se3(String str) {
        str.getClass();
        this.a = str;
    }

    public static void b(oo3 oo3Var, oha ohaVar) {
        String str = ohaVar.a;
        if (str != null) {
            oo3Var.A("X-CRASHLYTICS-GOOGLE-APP-ID", str);
        }
        oo3Var.A("X-CRASHLYTICS-API-CLIENT-TYPE", "android");
        oo3Var.A("X-CRASHLYTICS-API-CLIENT-VERSION", "20.1.1");
        oo3Var.A("Accept", "application/json");
        oo3Var.A("X-CRASHLYTICS-DEVICE-MODEL", ohaVar.b);
        String str2 = ohaVar.c;
        if (str2 != null) {
            oo3Var.A("X-CRASHLYTICS-OS-BUILD-VERSION", str2);
        }
        String str3 = ohaVar.d;
        if (str3 != null) {
            oo3Var.A("X-CRASHLYTICS-OS-DISPLAY-VERSION", str3);
        }
        String str4 = ohaVar.e.c().a;
        if (str4 != null) {
            oo3Var.A("X-CRASHLYTICS-INSTALLATION-ID", str4);
        }
    }

    public static HashMap c(oha ohaVar) {
        HashMap hashMap = new HashMap();
        hashMap.put("build_version", ohaVar.h);
        hashMap.put("display_version", ohaVar.g);
        hashMap.put("source", Integer.toString(ohaVar.i));
        String str = ohaVar.f;
        if (!TextUtils.isEmpty(str)) {
            hashMap.put("instance", str);
        }
        return hashMap;
    }

    public static CharSequence f(Object obj) {
        Objects.requireNonNull(obj);
        if (obj instanceof CharSequence) {
            return (CharSequence) obj;
        }
        return obj.toString();
    }

    public final void a(StringBuilder sb, Iterator it) {
        try {
            if (it.hasNext()) {
                sb.append(f(it.next()));
                while (it.hasNext()) {
                    sb.append((CharSequence) this.a);
                    sb.append(f(it.next()));
                }
            }
        } catch (IOException e) {
            c37.c(e);
        }
    }

    public final JSONObject d(lm5 lm5Var) {
        String str = this.a;
        int i = lm5Var.b;
        khe kheVar = khe.b;
        kheVar.k("Settings response code was: " + i);
        if (i != 200 && i != 201 && i != 202 && i != 203) {
            String str2 = "Settings request failed; (status: " + i + ") from " + str;
            if (kheVar.g(6)) {
                Log.e("FirebaseCrashlytics", str2, null);
            }
            return null;
        }
        String str3 = lm5Var.c;
        try {
            return new JSONObject(str3);
        } catch (Exception e) {
            kheVar.l("Failed to parse settings JSON from ".concat(str), e);
            kheVar.l("Settings response " + str3, null);
            return null;
        }
    }

    public final String e(List list) {
        Iterator it = list.iterator();
        StringBuilder sb = new StringBuilder();
        a(sb, it);
        return sb.toString();
    }
}
