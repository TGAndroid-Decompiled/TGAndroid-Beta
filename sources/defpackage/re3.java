package defpackage;

import android.text.TextUtils;
import android.util.Log;
import j$.util.Objects;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;
public final class re3 {
    public String a;

    public re3(String str) {
        str.getClass();
        this.a = str;
    }

    public static void b(no3 no3Var, nha nhaVar) {
        String str = nhaVar.a;
        if (str != null) {
            no3Var.A("X-CRASHLYTICS-GOOGLE-APP-ID", str);
        }
        no3Var.A("X-CRASHLYTICS-API-CLIENT-TYPE", "android");
        no3Var.A("X-CRASHLYTICS-API-CLIENT-VERSION", "20.1.1");
        no3Var.A("Accept", "application/json");
        no3Var.A("X-CRASHLYTICS-DEVICE-MODEL", nhaVar.b);
        String str2 = nhaVar.c;
        if (str2 != null) {
            no3Var.A("X-CRASHLYTICS-OS-BUILD-VERSION", str2);
        }
        String str3 = nhaVar.d;
        if (str3 != null) {
            no3Var.A("X-CRASHLYTICS-OS-DISPLAY-VERSION", str3);
        }
        String str4 = nhaVar.e.c().a;
        if (str4 != null) {
            no3Var.A("X-CRASHLYTICS-INSTALLATION-ID", str4);
        }
    }

    public static HashMap c(nha nhaVar) {
        HashMap hashMap = new HashMap();
        hashMap.put("build_version", nhaVar.h);
        hashMap.put("display_version", nhaVar.g);
        hashMap.put("source", Integer.toString(nhaVar.i));
        String str = nhaVar.f;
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
            a37.c(e);
        }
    }

    public final JSONObject d(jm5 jm5Var) {
        String str = this.a;
        int i = jm5Var.b;
        khe kheVar = khe.b;
        kheVar.k("Settings response code was: " + i);
        if (i != 200 && i != 201 && i != 202 && i != 203) {
            String str2 = "Settings request failed; (status: " + i + ") from " + str;
            if (kheVar.g(6)) {
                Log.e("FirebaseCrashlytics", str2, null);
            }
            return null;
        }
        String str3 = jm5Var.c;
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
