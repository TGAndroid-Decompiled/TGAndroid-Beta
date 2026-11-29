package defpackage;

import android.os.Bundle;
import android.util.Log;
import java.math.BigInteger;
import java.util.Map;
public final class e8f {
    public static final hg6 d = new hg6("ApplicationAnalyticsUtils", null);
    public static final String e = "21.4.0";
    public final String a;
    public final Map b;
    public final Map c;

    public e8f(String str, Bundle bundle) {
        this.a = str;
        this.b = f7f.a("com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_ERROR", bundle);
        this.c = f7f.a("com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_CHANGE_REASON", bundle);
    }

    public final defpackage.ybf a(defpackage.n4f r5, int r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e8f.a(n4f, int):ybf");
    }

    public final wbf b(n4f n4fVar) {
        long j;
        wbf m = ybf.m();
        long j2 = n4fVar.d;
        m.c();
        ybf.t((ybf) m.b, j2);
        int i = n4fVar.e;
        n4fVar.e = i + 1;
        m.c();
        ybf.o((ybf) m.b, i);
        String str = n4fVar.c;
        if (str != null) {
            m.c();
            ybf.y((ybf) m.b, str);
        }
        String str2 = n4fVar.h;
        if (str2 != null) {
            m.c();
            ybf.u((ybf) m.b, str2);
        }
        gbf l = jbf.l();
        l.c();
        jbf.n((jbf) l.b, e);
        l.c();
        jbf.m((jbf) l.b, this.a);
        m.c();
        ybf.r((ybf) m.b, (jbf) l.a());
        kbf l2 = lbf.l();
        if (n4fVar.b != null) {
            fef l3 = hef.l();
            String str3 = n4fVar.b;
            l3.c();
            hef.m((hef) l3.b, str3);
            l2.c();
            lbf.o((lbf) l2.b, (hef) l3.a());
        }
        l2.c();
        boolean z = false;
        lbf.p((lbf) l2.b, false);
        String str4 = n4fVar.f;
        if (str4 != null) {
            try {
                String replace = str4.replace("-", "");
                j = new BigInteger(replace.substring(0, Math.min(16, replace.length())), 16).longValue();
            } catch (NumberFormatException e2) {
                Object[] objArr = {str4};
                hg6 hg6Var = d;
                Log.w(hg6Var.a, hg6Var.d("receiverSessionId %s is not valid for hash", objArr), e2);
                j = 0;
            }
            l2.c();
            lbf.q((lbf) l2.b, j);
        }
        int i2 = n4fVar.g;
        l2.c();
        lbf.t((lbf) l2.b, i2);
        if (n4fVar.a.c == 2) {
            z = true;
        }
        l2.c();
        lbf.u((lbf) l2.b, z);
        boolean z2 = n4fVar.i;
        l2.c();
        lbf.x((lbf) l2.b, z2);
        m.c();
        ybf.p((ybf) m.b, (lbf) l2.a());
        return m;
    }
}
