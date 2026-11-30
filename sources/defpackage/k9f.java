package defpackage;

import android.os.Bundle;
import android.util.Log;
import java.math.BigInteger;
import java.util.Map;
public final class k9f {
    public static final rg6 d = new rg6("ApplicationAnalyticsUtils", null);
    public static final String e = "21.4.0";
    public final String a;
    public final Map b;
    public final Map c;

    public k9f(String str, Bundle bundle) {
        this.a = str;
        this.b = m8f.a("com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_ERROR", bundle);
        this.c = m8f.a("com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_CHANGE_REASON", bundle);
    }

    public final defpackage.edf a(defpackage.t5f r5, int r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k9f.a(t5f, int):edf");
    }

    public final cdf b(t5f t5fVar) {
        long j;
        cdf m = edf.m();
        long j2 = t5fVar.d;
        m.c();
        edf.t((edf) m.b, j2);
        int i = t5fVar.e;
        t5fVar.e = i + 1;
        m.c();
        edf.o((edf) m.b, i);
        String str = t5fVar.c;
        if (str != null) {
            m.c();
            edf.y((edf) m.b, str);
        }
        String str2 = t5fVar.h;
        if (str2 != null) {
            m.c();
            edf.u((edf) m.b, str2);
        }
        mcf l = pcf.l();
        l.c();
        pcf.n((pcf) l.b, e);
        l.c();
        pcf.m((pcf) l.b, this.a);
        m.c();
        edf.r((edf) m.b, (pcf) l.a());
        rcf l2 = scf.l();
        if (t5fVar.b != null) {
            lff l3 = nff.l();
            String str3 = t5fVar.b;
            l3.c();
            nff.m((nff) l3.b, str3);
            l2.c();
            scf.o((scf) l2.b, (nff) l3.a());
        }
        l2.c();
        boolean z = false;
        scf.p((scf) l2.b, false);
        String str4 = t5fVar.f;
        if (str4 != null) {
            try {
                String replace = str4.replace("-", "");
                j = new BigInteger(replace.substring(0, Math.min(16, replace.length())), 16).longValue();
            } catch (NumberFormatException e2) {
                Object[] objArr = {str4};
                rg6 rg6Var = d;
                Log.w(rg6Var.a, rg6Var.d("receiverSessionId %s is not valid for hash", objArr), e2);
                j = 0;
            }
            l2.c();
            scf.q((scf) l2.b, j);
        }
        int i2 = t5fVar.g;
        l2.c();
        scf.t((scf) l2.b, i2);
        if (t5fVar.a.c == 2) {
            z = true;
        }
        l2.c();
        scf.u((scf) l2.b, z);
        boolean z2 = t5fVar.i;
        l2.c();
        scf.x((scf) l2.b, z2);
        m.c();
        edf.p((edf) m.b, (scf) l2.a());
        return m;
    }
}
