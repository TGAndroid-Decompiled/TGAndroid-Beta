package defpackage;

import android.os.Bundle;
import android.util.Log;
import java.math.BigInteger;
import java.util.Map;
public final class hdf {
    public static final zi6 d = new zi6("ApplicationAnalyticsUtils", null);
    public static final String e = "21.4.0";
    public final String a;
    public final Map b;
    public final Map c;

    public hdf(String str, Bundle bundle) {
        this.a = str;
        this.b = rcf.a("com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_ERROR", bundle);
        this.c = rcf.a("com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_CHANGE_REASON", bundle);
    }

    public final defpackage.chf a(defpackage.p9f r5, int r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hdf.a(p9f, int):chf");
    }

    public final ahf b(p9f p9fVar) {
        long j;
        ahf m = chf.m();
        long j2 = p9fVar.d;
        m.c();
        chf.t((chf) m.b, j2);
        int i = p9fVar.e;
        p9fVar.e = i + 1;
        m.c();
        chf.o((chf) m.b, i);
        String str = p9fVar.c;
        if (str != null) {
            m.c();
            chf.y((chf) m.b, str);
        }
        String str2 = p9fVar.h;
        if (str2 != null) {
            m.c();
            chf.u((chf) m.b, str2);
        }
        jgf l = mgf.l();
        l.c();
        mgf.n((mgf) l.b, e);
        l.c();
        mgf.m((mgf) l.b, this.a);
        m.c();
        chf.r((chf) m.b, (mgf) l.a());
        ogf l2 = pgf.l();
        if (p9fVar.b != null) {
            ijf l3 = kjf.l();
            String str3 = p9fVar.b;
            l3.c();
            kjf.m((kjf) l3.b, str3);
            l2.c();
            pgf.o((pgf) l2.b, (kjf) l3.a());
        }
        l2.c();
        boolean z = false;
        pgf.p((pgf) l2.b, false);
        String str4 = p9fVar.f;
        if (str4 != null) {
            try {
                String replace = str4.replace("-", "");
                j = new BigInteger(replace.substring(0, Math.min(16, replace.length())), 16).longValue();
            } catch (NumberFormatException e2) {
                Object[] objArr = {str4};
                zi6 zi6Var = d;
                Log.w(zi6Var.a, zi6Var.d("receiverSessionId %s is not valid for hash", objArr), e2);
                j = 0;
            }
            l2.c();
            pgf.q((pgf) l2.b, j);
        }
        int i2 = p9fVar.g;
        l2.c();
        pgf.t((pgf) l2.b, i2);
        if (p9fVar.a.c == 2) {
            z = true;
        }
        l2.c();
        pgf.u((pgf) l2.b, z);
        boolean z2 = p9fVar.i;
        l2.c();
        pgf.x((pgf) l2.b, z2);
        m.c();
        chf.p((chf) m.b, (pgf) l2.a());
        return m;
    }
}
