package defpackage;

import android.os.Bundle;
import android.util.Log;
import java.math.BigInteger;
import java.util.Map;
public final class uff {
    public static final bl6 d = new bl6("ApplicationAnalyticsUtils", null);
    public static final String e = "21.4.0";
    public final String a;
    public final Map b;
    public final Map c;

    public uff(String str, Bundle bundle) {
        this.a = str;
        this.b = hff.a("com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_ERROR", bundle);
        this.c = hff.a("com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_CHANGE_REASON", bundle);
    }

    public final defpackage.pjf a(defpackage.dcf r5, int r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uff.a(dcf, int):pjf");
    }

    public final njf b(dcf dcfVar) {
        long j;
        njf m = pjf.m();
        long j2 = dcfVar.d;
        m.c();
        pjf.t((pjf) m.b, j2);
        int i = dcfVar.e;
        dcfVar.e = i + 1;
        m.c();
        pjf.o((pjf) m.b, i);
        String str = dcfVar.c;
        if (str != null) {
            m.c();
            pjf.y((pjf) m.b, str);
        }
        String str2 = dcfVar.h;
        if (str2 != null) {
            m.c();
            pjf.u((pjf) m.b, str2);
        }
        wif l = zif.l();
        l.c();
        zif.n((zif) l.b, e);
        l.c();
        zif.m((zif) l.b, this.a);
        m.c();
        pjf.r((pjf) m.b, (zif) l.a());
        bjf l2 = cjf.l();
        if (dcfVar.b != null) {
            vlf l3 = xlf.l();
            String str3 = dcfVar.b;
            l3.c();
            xlf.m((xlf) l3.b, str3);
            l2.c();
            cjf.o((cjf) l2.b, (xlf) l3.a());
        }
        l2.c();
        boolean z = false;
        cjf.p((cjf) l2.b, false);
        String str4 = dcfVar.f;
        if (str4 != null) {
            try {
                String replace = str4.replace("-", "");
                j = new BigInteger(replace.substring(0, Math.min(16, replace.length())), 16).longValue();
            } catch (NumberFormatException e2) {
                Object[] objArr = {str4};
                bl6 bl6Var = d;
                Log.w(bl6Var.a, bl6Var.d("receiverSessionId %s is not valid for hash", objArr), e2);
                j = 0;
            }
            l2.c();
            cjf.q((cjf) l2.b, j);
        }
        int i2 = dcfVar.g;
        l2.c();
        cjf.t((cjf) l2.b, i2);
        if (dcfVar.a.c == 2) {
            z = true;
        }
        l2.c();
        cjf.u((cjf) l2.b, z);
        boolean z2 = dcfVar.i;
        l2.c();
        cjf.x((cjf) l2.b, z2);
        m.c();
        pjf.p((pjf) m.b, (cjf) l2.a());
        return m;
    }
}
