package defpackage;

import android.os.Bundle;
import android.util.Log;
import java.math.BigInteger;
import java.util.Map;
public final class eqf {
    public static final jq6 d = new jq6("ApplicationAnalyticsUtils", null);
    public static final String e = "21.4.0";
    public final String a;
    public final Map b;
    public final Map c;

    public eqf(String str, Bundle bundle) {
        this.a = str;
        this.b = oqf.a("com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_ERROR", bundle);
        this.c = oqf.a("com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_CHANGE_REASON", bundle);
    }

    public final defpackage.ztf a(defpackage.nmf r5, int r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eqf.a(nmf, int):ztf");
    }

    public final xtf b(nmf nmfVar) {
        long j;
        xtf m = ztf.m();
        long j2 = nmfVar.d;
        m.c();
        ztf.t((ztf) m.b, j2);
        int i = nmfVar.e;
        nmfVar.e = i + 1;
        m.c();
        ztf.o((ztf) m.b, i);
        String str = nmfVar.c;
        if (str != null) {
            m.c();
            ztf.y((ztf) m.b, str);
        }
        String str2 = nmfVar.h;
        if (str2 != null) {
            m.c();
            ztf.u((ztf) m.b, str2);
        }
        gtf l = jtf.l();
        l.c();
        jtf.n((jtf) l.b, e);
        l.c();
        jtf.m((jtf) l.b, this.a);
        m.c();
        ztf.r((ztf) m.b, (jtf) l.a());
        ltf l2 = mtf.l();
        if (nmfVar.b != null) {
            fwf l3 = hwf.l();
            String str3 = nmfVar.b;
            l3.c();
            hwf.m((hwf) l3.b, str3);
            l2.c();
            mtf.o((mtf) l2.b, (hwf) l3.a());
        }
        l2.c();
        boolean z = false;
        mtf.p((mtf) l2.b, false);
        String str4 = nmfVar.f;
        if (str4 != null) {
            try {
                String replace = str4.replace("-", "");
                j = new BigInteger(replace.substring(0, Math.min(16, replace.length())), 16).longValue();
            } catch (NumberFormatException e2) {
                Object[] objArr = {str4};
                jq6 jq6Var = d;
                Log.w(jq6Var.a, jq6Var.d("receiverSessionId %s is not valid for hash", objArr), e2);
                j = 0;
            }
            l2.c();
            mtf.q((mtf) l2.b, j);
        }
        int i2 = nmfVar.g;
        l2.c();
        mtf.t((mtf) l2.b, i2);
        if (nmfVar.a.c == 2) {
            z = true;
        }
        l2.c();
        mtf.u((mtf) l2.b, z);
        boolean z2 = nmfVar.i;
        l2.c();
        mtf.x((mtf) l2.b, z2);
        m.c();
        ztf.p((ztf) m.b, (mtf) l2.a());
        return m;
    }
}
