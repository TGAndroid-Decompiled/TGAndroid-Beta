package defpackage;

import android.os.Bundle;
import android.util.Log;
import java.math.BigInteger;
import java.util.Map;
public final class mbf {
    public static final ii6 d = new ii6("ApplicationAnalyticsUtils", null);
    public static final String e = "21.4.0";
    public final String a;
    public final Map b;
    public final Map c;

    public mbf(String str, Bundle bundle) {
        this.a = str;
        this.b = saf.a("com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_ERROR", bundle);
        this.c = saf.a("com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_CHANGE_REASON", bundle);
    }

    public final defpackage.gff a(defpackage.u7f r5, int r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mbf.a(u7f, int):gff");
    }

    public final eff b(u7f u7fVar) {
        long j;
        eff m = gff.m();
        long j2 = u7fVar.d;
        m.c();
        gff.t((gff) m.b, j2);
        int i = u7fVar.e;
        u7fVar.e = i + 1;
        m.c();
        gff.o((gff) m.b, i);
        String str = u7fVar.c;
        if (str != null) {
            m.c();
            gff.y((gff) m.b, str);
        }
        String str2 = u7fVar.h;
        if (str2 != null) {
            m.c();
            gff.u((gff) m.b, str2);
        }
        oef l = ref.l();
        l.c();
        ref.n((ref) l.b, e);
        l.c();
        ref.m((ref) l.b, this.a);
        m.c();
        gff.r((gff) m.b, (ref) l.a());
        tef l2 = uef.l();
        if (u7fVar.b != null) {
            nhf l3 = phf.l();
            String str3 = u7fVar.b;
            l3.c();
            phf.m((phf) l3.b, str3);
            l2.c();
            uef.o((uef) l2.b, (phf) l3.a());
        }
        l2.c();
        boolean z = false;
        uef.p((uef) l2.b, false);
        String str4 = u7fVar.f;
        if (str4 != null) {
            try {
                String replace = str4.replace("-", "");
                j = new BigInteger(replace.substring(0, Math.min(16, replace.length())), 16).longValue();
            } catch (NumberFormatException e2) {
                Object[] objArr = {str4};
                ii6 ii6Var = d;
                Log.w(ii6Var.a, ii6Var.d("receiverSessionId %s is not valid for hash", objArr), e2);
                j = 0;
            }
            l2.c();
            uef.q((uef) l2.b, j);
        }
        int i2 = u7fVar.g;
        l2.c();
        uef.t((uef) l2.b, i2);
        if (u7fVar.a.c == 2) {
            z = true;
        }
        l2.c();
        uef.u((uef) l2.b, z);
        boolean z2 = u7fVar.i;
        l2.c();
        uef.x((uef) l2.b, z2);
        m.c();
        gff.p((gff) m.b, (uef) l2.a());
        return m;
    }
}
