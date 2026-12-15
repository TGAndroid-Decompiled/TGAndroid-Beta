package defpackage;

import android.os.Bundle;
import android.util.Log;
import java.math.BigInteger;
import java.util.Map;
public final class kff {
    public static final zk6 d = new zk6("ApplicationAnalyticsUtils", null);
    public static final String e = "21.4.0";
    public final String a;
    public final Map b;
    public final Map c;

    public kff(String str, Bundle bundle) {
        this.a = str;
        this.b = xef.a("com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_ERROR", bundle);
        this.c = xef.a("com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_CHANGE_REASON", bundle);
    }

    public final defpackage.fjf a(defpackage.tbf r5, int r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kff.a(tbf, int):fjf");
    }

    public final djf b(tbf tbfVar) {
        long j;
        djf m = fjf.m();
        long j2 = tbfVar.d;
        m.c();
        fjf.t((fjf) m.b, j2);
        int i = tbfVar.e;
        tbfVar.e = i + 1;
        m.c();
        fjf.o((fjf) m.b, i);
        String str = tbfVar.c;
        if (str != null) {
            m.c();
            fjf.y((fjf) m.b, str);
        }
        String str2 = tbfVar.h;
        if (str2 != null) {
            m.c();
            fjf.u((fjf) m.b, str2);
        }
        mif l = pif.l();
        l.c();
        pif.n((pif) l.b, e);
        l.c();
        pif.m((pif) l.b, this.a);
        m.c();
        fjf.r((fjf) m.b, (pif) l.a());
        rif l2 = sif.l();
        if (tbfVar.b != null) {
            llf l3 = nlf.l();
            String str3 = tbfVar.b;
            l3.c();
            nlf.m((nlf) l3.b, str3);
            l2.c();
            sif.o((sif) l2.b, (nlf) l3.a());
        }
        l2.c();
        boolean z = false;
        sif.p((sif) l2.b, false);
        String str4 = tbfVar.f;
        if (str4 != null) {
            try {
                String replace = str4.replace("-", "");
                j = new BigInteger(replace.substring(0, Math.min(16, replace.length())), 16).longValue();
            } catch (NumberFormatException e2) {
                Object[] objArr = {str4};
                zk6 zk6Var = d;
                Log.w(zk6Var.a, zk6Var.d("receiverSessionId %s is not valid for hash", objArr), e2);
                j = 0;
            }
            l2.c();
            sif.q((sif) l2.b, j);
        }
        int i2 = tbfVar.g;
        l2.c();
        sif.t((sif) l2.b, i2);
        if (tbfVar.a.c == 2) {
            z = true;
        }
        l2.c();
        sif.u((sif) l2.b, z);
        boolean z2 = tbfVar.i;
        l2.c();
        sif.x((sif) l2.b, z2);
        m.c();
        fjf.p((fjf) m.b, (sif) l2.a());
        return m;
    }
}
