package defpackage;

import android.os.Bundle;
import android.util.Log;
import java.math.BigInteger;
import java.util.Map;
public final class nbf {
    public static final ji6 d = new ji6("ApplicationAnalyticsUtils", null);
    public static final String e = "21.4.0";
    public final String a;
    public final Map b;
    public final Map c;

    public nbf(String str, Bundle bundle) {
        this.a = str;
        this.b = taf.a("com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_ERROR", bundle);
        this.c = taf.a("com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_CHANGE_REASON", bundle);
    }

    public final defpackage.hff a(defpackage.v7f r5, int r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nbf.a(v7f, int):hff");
    }

    public final fff b(v7f v7fVar) {
        long j;
        fff m = hff.m();
        long j2 = v7fVar.d;
        m.c();
        hff.t((hff) m.b, j2);
        int i = v7fVar.e;
        v7fVar.e = i + 1;
        m.c();
        hff.o((hff) m.b, i);
        String str = v7fVar.c;
        if (str != null) {
            m.c();
            hff.y((hff) m.b, str);
        }
        String str2 = v7fVar.h;
        if (str2 != null) {
            m.c();
            hff.u((hff) m.b, str2);
        }
        pef l = sef.l();
        l.c();
        sef.n((sef) l.b, e);
        l.c();
        sef.m((sef) l.b, this.a);
        m.c();
        hff.r((hff) m.b, (sef) l.a());
        uef l2 = vef.l();
        if (v7fVar.b != null) {
            ohf l3 = qhf.l();
            String str3 = v7fVar.b;
            l3.c();
            qhf.m((qhf) l3.b, str3);
            l2.c();
            vef.o((vef) l2.b, (qhf) l3.a());
        }
        l2.c();
        boolean z = false;
        vef.p((vef) l2.b, false);
        String str4 = v7fVar.f;
        if (str4 != null) {
            try {
                String replace = str4.replace("-", "");
                j = new BigInteger(replace.substring(0, Math.min(16, replace.length())), 16).longValue();
            } catch (NumberFormatException e2) {
                Object[] objArr = {str4};
                ji6 ji6Var = d;
                Log.w(ji6Var.a, ji6Var.d("receiverSessionId %s is not valid for hash", objArr), e2);
                j = 0;
            }
            l2.c();
            vef.q((vef) l2.b, j);
        }
        int i2 = v7fVar.g;
        l2.c();
        vef.t((vef) l2.b, i2);
        if (v7fVar.a.c == 2) {
            z = true;
        }
        l2.c();
        vef.u((vef) l2.b, z);
        boolean z2 = v7fVar.i;
        l2.c();
        vef.x((vef) l2.b, z2);
        m.c();
        hff.p((hff) m.b, (vef) l2.a());
        return m;
    }
}
