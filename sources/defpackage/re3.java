package defpackage;

import android.text.TextUtils;
import android.util.Log;
import j$.util.Objects;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;
public final class re3 implements cv3 {
    public final byte a;
    public String b;

    public re3(String str, byte b) {
        this.a = b;
        switch (b) {
            case 3:
                this.b = str;
                return;
            default:
                str.getClass();
                this.b = str;
                return;
        }
    }

    public static void d(oo3 oo3Var, via viaVar) {
        String str = viaVar.a;
        if (str != null) {
            oo3Var.A("X-CRASHLYTICS-GOOGLE-APP-ID", str);
        }
        oo3Var.A("X-CRASHLYTICS-API-CLIENT-TYPE", "android");
        oo3Var.A("X-CRASHLYTICS-API-CLIENT-VERSION", "20.1.1");
        oo3Var.A("Accept", "application/json");
        oo3Var.A("X-CRASHLYTICS-DEVICE-MODEL", viaVar.b);
        String str2 = viaVar.c;
        if (str2 != null) {
            oo3Var.A("X-CRASHLYTICS-OS-BUILD-VERSION", str2);
        }
        String str3 = viaVar.d;
        if (str3 != null) {
            oo3Var.A("X-CRASHLYTICS-OS-DISPLAY-VERSION", str3);
        }
        String str4 = viaVar.e.c().a;
        if (str4 != null) {
            oo3Var.A("X-CRASHLYTICS-INSTALLATION-ID", str4);
        }
    }

    public static HashMap e(via viaVar) {
        HashMap hashMap = new HashMap();
        hashMap.put("build_version", viaVar.h);
        hashMap.put("display_version", viaVar.g);
        hashMap.put("source", Integer.toString(viaVar.i));
        String str = viaVar.f;
        if (!TextUtils.isEmpty(str)) {
            hashMap.put("instance", str);
        }
        return hashMap;
    }

    public static CharSequence h(Object obj) {
        Objects.requireNonNull(obj);
        if (obj instanceof CharSequence) {
            return (CharSequence) obj;
        }
        return obj.toString();
    }

    @Override
    public final int a(int i) {
        return -1;
    }

    @Override
    public final boolean b(int i) {
        return false;
    }

    public final void c(StringBuilder sb, Iterator it) {
        try {
            if (it.hasNext()) {
                sb.append(h(it.next()));
                while (it.hasNext()) {
                    sb.append((CharSequence) this.b);
                    sb.append(h(it.next()));
                }
            }
        } catch (IOException e) {
            m37.b(e);
        }
    }

    @Override
    public final char charAt(int i) {
        return this.b.charAt(i);
    }

    public final JSONObject f(sm5 sm5Var) {
        String str = this.b;
        int i = sm5Var.b;
        aje ajeVar = aje.b;
        ajeVar.k("Settings response code was: " + i);
        if (i != 200 && i != 201 && i != 202 && i != 203) {
            String str2 = "Settings request failed; (status: " + i + ") from " + str;
            if (ajeVar.g(6)) {
                Log.e("FirebaseCrashlytics", str2, null);
            }
            return null;
        }
        String str3 = sm5Var.c;
        try {
            return new JSONObject(str3);
        } catch (Exception e) {
            ajeVar.l("Failed to parse settings JSON from ".concat(str), e);
            ajeVar.l("Settings response " + str3, null);
            return null;
        }
    }

    public final String g(List list) {
        Iterator it = list.iterator();
        StringBuilder sb = new StringBuilder();
        c(sb, it);
        return sb.toString();
    }

    @Override
    public final int length() {
        return this.b.length();
    }

    @Override
    public final CharSequence subSequence(int i, int i2) {
        return this.b.subSequence(i, i2);
    }

    public final String toString() {
        switch (this.a) {
            case 2:
                return this.b;
            default:
                return super.toString();
        }
    }

    public re3(String str, arf arfVar) {
        this.a = (byte) 0;
        this.b = str;
    }

    public re3() {
        this.a = (byte) 2;
    }
}
