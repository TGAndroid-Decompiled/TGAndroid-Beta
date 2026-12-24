package defpackage;

import android.os.Bundle;
import android.util.Log;
import java.math.BigInteger;
import java.util.Map;
public final class gjf {
    public static final ql6 d = new ql6("ApplicationAnalyticsUtils", null);
    public static final String e = "21.4.0";
    public final String a;
    public final Map b;
    public final Map c;

    public gjf(String str, Bundle bundle) {
        this.a = str;
        this.b = qif.a("com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_ERROR", bundle);
        this.c = qif.a("com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_CHANGE_REASON", bundle);
    }

    public final defpackage.bnf a(defpackage.pff r5, int r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gjf.a(pff, int):bnf");
    }

    public final zmf b(pff pffVar) {
        long j;
        zmf m = bnf.m();
        long j2 = pffVar.d;
        m.c();
        bnf.t((bnf) m.b, j2);
        int i = pffVar.e;
        pffVar.e = i + 1;
        m.c();
        bnf.o((bnf) m.b, i);
        String str = pffVar.c;
        if (str != null) {
            m.c();
            bnf.y((bnf) m.b, str);
        }
        String str2 = pffVar.h;
        if (str2 != null) {
            m.c();
            bnf.u((bnf) m.b, str2);
        }
        imf l = lmf.l();
        l.c();
        lmf.n((lmf) l.b, e);
        l.c();
        lmf.m((lmf) l.b, this.a);
        m.c();
        bnf.r((bnf) m.b, (lmf) l.a());
        nmf l2 = omf.l();
        if (pffVar.b != null) {
            hpf l3 = jpf.l();
            String str3 = pffVar.b;
            l3.c();
            jpf.m((jpf) l3.b, str3);
            l2.c();
            omf.o((omf) l2.b, (jpf) l3.a());
        }
        l2.c();
        boolean z = false;
        omf.p((omf) l2.b, false);
        String str4 = pffVar.f;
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
            omf.q((omf) l2.b, j);
        }
        int i2 = pffVar.g;
        l2.c();
        omf.t((omf) l2.b, i2);
        if (pffVar.a.c == 2) {
            z = true;
        }
        l2.c();
        omf.u((omf) l2.b, z);
        boolean z2 = pffVar.i;
        l2.c();
        omf.x((omf) l2.b, z2);
        m.c();
        bnf.p((bnf) m.b, (omf) l2.a());
        return m;
    }
}
