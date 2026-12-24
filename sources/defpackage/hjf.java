package defpackage;

import android.os.Bundle;
import android.util.Log;
import java.math.BigInteger;
import java.util.Map;
public final class hjf {
    public static final ql6 d = new ql6("ApplicationAnalyticsUtils", null);
    public static final String e = "21.4.0";
    public final String a;
    public final Map b;
    public final Map c;

    public hjf(String str, Bundle bundle) {
        this.a = str;
        this.b = rif.a("com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_ERROR", bundle);
        this.c = rif.a("com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_CHANGE_REASON", bundle);
    }

    public final defpackage.cnf a(defpackage.qff r5, int r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hjf.a(qff, int):cnf");
    }

    public final anf b(qff qffVar) {
        long j;
        anf m = cnf.m();
        long j2 = qffVar.d;
        m.c();
        cnf.t((cnf) m.b, j2);
        int i = qffVar.e;
        qffVar.e = i + 1;
        m.c();
        cnf.o((cnf) m.b, i);
        String str = qffVar.c;
        if (str != null) {
            m.c();
            cnf.y((cnf) m.b, str);
        }
        String str2 = qffVar.h;
        if (str2 != null) {
            m.c();
            cnf.u((cnf) m.b, str2);
        }
        jmf l = mmf.l();
        l.c();
        mmf.n((mmf) l.b, e);
        l.c();
        mmf.m((mmf) l.b, this.a);
        m.c();
        cnf.r((cnf) m.b, (mmf) l.a());
        omf l2 = pmf.l();
        if (qffVar.b != null) {
            ipf l3 = kpf.l();
            String str3 = qffVar.b;
            l3.c();
            kpf.m((kpf) l3.b, str3);
            l2.c();
            pmf.o((pmf) l2.b, (kpf) l3.a());
        }
        l2.c();
        boolean z = false;
        pmf.p((pmf) l2.b, false);
        String str4 = qffVar.f;
        if (str4 != null) {
            try {
                String replace = str4.replace("-", "");
                j = new BigInteger(replace.substring(0, Math.min(16, replace.length())), 16).longValue();
            } catch (NumberFormatException e2) {
                Object[] objArr = {str4};
                ql6 ql6Var = d;
                Log.w(ql6Var.a, ql6Var.d("receiverSessionId %s is not valid for hash", objArr), e2);
                j = 0;
            }
            l2.c();
            pmf.q((pmf) l2.b, j);
        }
        int i2 = qffVar.g;
        l2.c();
        pmf.t((pmf) l2.b, i2);
        if (qffVar.a.c == 2) {
            z = true;
        }
        l2.c();
        pmf.u((pmf) l2.b, z);
        boolean z2 = qffVar.i;
        l2.c();
        pmf.x((pmf) l2.b, z2);
        m.c();
        cnf.p((cnf) m.b, (pmf) l2.a());
        return m;
    }
}
