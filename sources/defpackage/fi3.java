package defpackage;

import android.content.ContentResolver;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import java.util.HashMap;
import org.json.JSONObject;
public final class fi3 implements oz3, ikf {
    public final byte a;
    public final String b;

    public fi3(String str, ihh ihhVar) {
        this.a = (byte) 0;
        this.b = str;
    }

    public static void c(t63 t63Var, rua ruaVar) {
        String str = ruaVar.a;
        if (str != null) {
            t63Var.w("X-CRASHLYTICS-GOOGLE-APP-ID", str);
        }
        t63Var.w("X-CRASHLYTICS-API-CLIENT-TYPE", "android");
        t63Var.w("X-CRASHLYTICS-API-CLIENT-VERSION", "20.1.1");
        t63Var.w("Accept", "application/json");
        t63Var.w("X-CRASHLYTICS-DEVICE-MODEL", ruaVar.b);
        String str2 = ruaVar.c;
        if (str2 != null) {
            t63Var.w("X-CRASHLYTICS-OS-BUILD-VERSION", str2);
        }
        String str3 = ruaVar.d;
        if (str3 != null) {
            t63Var.w("X-CRASHLYTICS-OS-DISPLAY-VERSION", str3);
        }
        String str4 = ruaVar.e.c().a;
        if (str4 != null) {
            t63Var.w("X-CRASHLYTICS-INSTALLATION-ID", str4);
        }
    }

    public static HashMap d(rua ruaVar) {
        HashMap hashMap = new HashMap();
        hashMap.put("build_version", ruaVar.h);
        hashMap.put("display_version", ruaVar.g);
        hashMap.put("source", Integer.toString(ruaVar.i));
        String str = ruaVar.f;
        if (!TextUtils.isEmpty(str)) {
            hashMap.put("instance", str);
        }
        return hashMap;
    }

    @Override
    public final int a(int i) {
        return -1;
    }

    @Override
    public final boolean b(int i) {
        return false;
    }

    @Override
    public final char charAt(int i) {
        return this.b.charAt(i);
    }

    public final JSONObject e(ru5 ru5Var) {
        int i = ru5Var.b;
        bbh bbhVar = bbh.d;
        bbhVar.w4("Settings response code was: " + i);
        String str = this.b;
        if (i != 200 && i != 201 && i != 202 && i != 203) {
            String str2 = "Settings request failed; (status: " + i + ") from " + str;
            if (bbhVar.C1(6)) {
                Log.e("FirebaseCrashlytics", str2, null);
            }
            return null;
        }
        String str3 = ru5Var.c;
        try {
            return new JSONObject(str3);
        } catch (Exception e) {
            bbhVar.z4("Failed to parse settings JSON from ".concat(str), e);
            bbhVar.z4("Settings response " + str3, null);
            return null;
        }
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
            case 1:
                return this.b;
            default:
                return super.toString();
        }
    }

    @Override
    public final Object zzp() {
        Object obj;
        boolean z;
        String str = this.b;
        ContentResolver contentResolver = iif.g.getContentResolver();
        Uri uri = jth.a;
        synchronized (jth.class) {
            jth.c(contentResolver);
            obj = jth.k;
        }
        HashMap hashMap = jth.g;
        Boolean bool = Boolean.FALSE;
        Boolean bool2 = (Boolean) jth.a(hashMap, str, bool);
        if (bool2 != null) {
            z = bool2.booleanValue();
        } else {
            String b = jth.b(contentResolver, str);
            boolean z2 = false;
            if (b != null && !b.equals("")) {
                if (jth.c.matcher(b).matches()) {
                    bool = Boolean.TRUE;
                    z2 = true;
                } else if (!jth.d.matcher(b).matches()) {
                    Log.w("Gservices", w50.j("attempt to read gservices key ", str, " (value \"", b, "\") as boolean"));
                }
                jth.e(obj, hashMap, str, bool);
                z = z2;
            }
            bool = bool2;
            jth.e(obj, hashMap, str, bool);
            z = z2;
        }
        return Boolean.valueOf(z);
    }

    public fi3(String str, byte b) {
        this.a = b;
        this.b = str;
    }
}
