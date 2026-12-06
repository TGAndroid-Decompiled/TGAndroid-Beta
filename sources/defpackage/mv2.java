package defpackage;

import android.content.ContentResolver;
import android.net.Uri;
import android.util.Log;
import java.util.HashMap;
public final class mv2 implements lld {
    public String a;

    public mv2(String str) {
        this.a = str;
    }

    public static mv2 a(r48 r48Var) {
        String str;
        String str2;
        r48Var.O(2);
        int A = r48Var.A();
        int i = A >> 1;
        int A2 = ((A & 1) << 5) | ((r48Var.A() >> 3) & 31);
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
        return new mv2(sb.toString());
    }

    @Override
    public final Object zzp() {
        Object obj;
        boolean z;
        String str = this.a;
        ContentResolver contentResolver = ljd.g.getContentResolver();
        Uri uri = tuf.a;
        synchronized (tuf.class) {
            tuf.c(contentResolver);
            obj = tuf.k;
        }
        HashMap hashMap = tuf.g;
        Boolean bool = Boolean.FALSE;
        Boolean bool2 = (Boolean) tuf.a(hashMap, str, bool);
        if (bool2 != null) {
            z = bool2.booleanValue();
        } else {
            String b = tuf.b(contentResolver, str);
            boolean z2 = false;
            if (b != null && !b.equals("")) {
                if (tuf.c.matcher(b).matches()) {
                    bool = Boolean.TRUE;
                    z2 = true;
                } else if (!tuf.d.matcher(b).matches()) {
                    Log.w("Gservices", f10.j("attempt to read gservices key ", str, " (value \"", b, "\") as boolean"));
                }
                tuf.e(obj, hashMap, str, bool);
                z = z2;
            }
            bool = bool2;
            tuf.e(obj, hashMap, str, bool);
            z = z2;
        }
        return Boolean.valueOf(z);
    }
}
