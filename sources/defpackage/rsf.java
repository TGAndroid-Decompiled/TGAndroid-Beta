package defpackage;

import android.os.Bundle;
import android.util.Log;
import java.math.BigInteger;
import java.util.Map;
public final class rsf {
    public static final sr6 d = new sr6("ApplicationAnalyticsUtils", null);
    public static final String e = "21.4.0";
    public final String a;
    public final Map b;
    public final Map c;

    public rsf(String str, Bundle bundle) {
        this.a = str;
        this.b = btf.a("com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_ERROR", bundle);
        this.c = btf.a("com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_CHANGE_REASON", bundle);
    }

    public final defpackage.mwf a(defpackage.apf r5, int r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rsf.a(apf, int):mwf");
    }

    public final kwf b(apf apfVar) {
        long j;
        kwf m = mwf.m();
        long j2 = apfVar.d;
        m.c();
        mwf.t((mwf) m.b, j2);
        int i = apfVar.e;
        apfVar.e = i + 1;
        m.c();
        mwf.o((mwf) m.b, i);
        String str = apfVar.c;
        if (str != null) {
            m.c();
            mwf.y((mwf) m.b, str);
        }
        String str2 = apfVar.h;
        if (str2 != null) {
            m.c();
            mwf.u((mwf) m.b, str2);
        }
        tvf l = wvf.l();
        l.c();
        wvf.n((wvf) l.b, e);
        l.c();
        wvf.m((wvf) l.b, this.a);
        m.c();
        mwf.r((mwf) m.b, (wvf) l.a());
        yvf l2 = zvf.l();
        if (apfVar.b != null) {
            syf l3 = uyf.l();
            String str3 = apfVar.b;
            l3.c();
            uyf.m((uyf) l3.b, str3);
            l2.c();
            zvf.o((zvf) l2.b, (uyf) l3.a());
        }
        l2.c();
        boolean z = false;
        zvf.p((zvf) l2.b, false);
        String str4 = apfVar.f;
        if (str4 != null) {
            try {
                String replace = str4.replace("-", "");
                j = new BigInteger(replace.substring(0, Math.min(16, replace.length())), 16).longValue();
            } catch (NumberFormatException e2) {
                Object[] objArr = {str4};
                sr6 sr6Var = d;
                Log.w(sr6Var.a, sr6Var.d("receiverSessionId %s is not valid for hash", objArr), e2);
                j = 0;
            }
            l2.c();
            zvf.q((zvf) l2.b, j);
        }
        int i2 = apfVar.g;
        l2.c();
        zvf.t((zvf) l2.b, i2);
        if (apfVar.a.c == 2) {
            z = true;
        }
        l2.c();
        zvf.u((zvf) l2.b, z);
        boolean z2 = apfVar.i;
        l2.c();
        zvf.x((zvf) l2.b, z2);
        m.c();
        mwf.p((mwf) m.b, (zvf) l2.a());
        return m;
    }
}
