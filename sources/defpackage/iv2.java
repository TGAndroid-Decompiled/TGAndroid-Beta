package defpackage;

import android.content.ContentResolver;
import android.net.Uri;
import android.util.Log;
import java.util.HashMap;
public final class iv2 implements qjd {
    public String a;

    public iv2(String str) {
        this.a = str;
    }

    public static iv2 a(c38 c38Var) {
        String str;
        String str2;
        c38Var.O(2);
        int A = c38Var.A();
        int i = A >> 1;
        int A2 = ((A & 1) << 5) | ((c38Var.A() >> 3) & 31);
        if (i != 4 && i != 5 && i != 7 && i != 8) {
            if (i == 9) {
                str = "dvav";
            } else if (i == 10) {
                str = "dav1";
            } else {
                return null;
            }
        } else {
            str = "dvhe";
        }
        StringBuilder sb = new StringBuilder(str);
        String str3 = ".";
        if (i >= 10) {
            str2 = ".";
        } else {
            str2 = ".0";
        }
        sb.append(str2);
        sb.append(i);
        if (A2 < 10) {
            str3 = ".0";
        }
        sb.append(str3);
        sb.append(A2);
        return new iv2(sb.toString());
    }

    @Override
    public final Object zzp() {
        Object obj;
        boolean z;
        String str = this.a;
        ContentResolver contentResolver = qhd.g.getContentResolver();
        Uri uri = xsf.a;
        synchronized (xsf.class) {
            xsf.c(contentResolver);
            obj = xsf.k;
        }
        HashMap hashMap = xsf.g;
        Boolean bool = Boolean.FALSE;
        Boolean bool2 = (Boolean) xsf.a(hashMap, str, bool);
        if (bool2 != null) {
            z = bool2.booleanValue();
        } else {
            String b = xsf.b(contentResolver, str);
            boolean z2 = false;
            if (b != null && !b.equals("")) {
                if (xsf.c.matcher(b).matches()) {
                    bool = Boolean.TRUE;
                    z2 = true;
                } else if (!xsf.d.matcher(b).matches()) {
                    Log.w("Gservices", z00.j("attempt to read gservices key ", str, " (value \"", b, "\") as boolean"));
                }
                xsf.e(obj, hashMap, str, bool);
                z = z2;
            }
            bool = bool2;
            xsf.e(obj, hashMap, str, bool);
            z = z2;
        }
        return Boolean.valueOf(z);
    }
}
