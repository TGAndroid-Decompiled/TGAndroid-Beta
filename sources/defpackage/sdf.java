package defpackage;

import android.os.Bundle;
import android.util.Log;
import java.math.BigInteger;
import java.util.Map;
public final class sdf {
    public static final dk6 d = new dk6("ApplicationAnalyticsUtils", null);
    public static final String e = "21.4.0";
    public final String a;
    public final Map b;
    public final Map c;

    public sdf(String str, Bundle bundle) {
        this.a = str;
        this.b = ddf.a("com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_ERROR", bundle);
        this.c = ddf.a("com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_CHANGE_REASON", bundle);
    }

    public final defpackage.nhf a(defpackage.aaf r5, int r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sdf.a(aaf, int):nhf");
    }

    public final lhf b(aaf aafVar) {
        long j;
        lhf m = nhf.m();
        long j2 = aafVar.d;
        m.c();
        nhf.t((nhf) m.b, j2);
        int i = aafVar.e;
        aafVar.e = i + 1;
        m.c();
        nhf.o((nhf) m.b, i);
        String str = aafVar.c;
        if (str != null) {
            m.c();
            nhf.y((nhf) m.b, str);
        }
        String str2 = aafVar.h;
        if (str2 != null) {
            m.c();
            nhf.u((nhf) m.b, str2);
        }
        ugf l = xgf.l();
        l.c();
        xgf.n((xgf) l.b, e);
        l.c();
        xgf.m((xgf) l.b, this.a);
        m.c();
        nhf.r((nhf) m.b, (xgf) l.a());
        zgf l2 = ahf.l();
        if (aafVar.b != null) {
            tjf l3 = vjf.l();
            String str3 = aafVar.b;
            l3.c();
            vjf.m((vjf) l3.b, str3);
            l2.c();
            ahf.o((ahf) l2.b, (vjf) l3.a());
        }
        l2.c();
        boolean z = false;
        ahf.p((ahf) l2.b, false);
        String str4 = aafVar.f;
        if (str4 != null) {
            try {
                String replace = str4.replace("-", "");
                j = new BigInteger(replace.substring(0, Math.min(16, replace.length())), 16).longValue();
            } catch (NumberFormatException e2) {
                Object[] objArr = {str4};
                dk6 dk6Var = d;
                Log.w(dk6Var.a, dk6Var.d("receiverSessionId %s is not valid for hash", objArr), e2);
                j = 0;
            }
            l2.c();
            ahf.q((ahf) l2.b, j);
        }
        int i2 = aafVar.g;
        l2.c();
        ahf.t((ahf) l2.b, i2);
        if (aafVar.a.c == 2) {
            z = true;
        }
        l2.c();
        ahf.u((ahf) l2.b, z);
        boolean z2 = aafVar.i;
        l2.c();
        ahf.x((ahf) l2.b, z2);
        m.c();
        nhf.p((nhf) m.b, (ahf) l2.a());
        return m;
    }
}
