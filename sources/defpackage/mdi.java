package defpackage;

import android.os.Bundle;
import android.util.Log;
import java.math.BigInteger;
import java.util.Map;
public final class mdi {
    public static final ii6 d = new ii6("ApplicationAnalyticsUtils", null);
    public static final String e = "21.4.0";
    public final String a;
    public final Map b;
    public final Map c;

    public mdi(String str, Bundle bundle) {
        this.a = str;
        this.b = ofi.a("com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_ERROR", bundle);
        this.c = ofi.a("com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_CHANGE_REASON", bundle);
    }

    public final defpackage.ghi a(defpackage.w9i r5, int r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mdi.a(w9i, int):ghi");
    }

    public final ehi b(w9i w9iVar) {
        long j;
        ehi m = ghi.m();
        long j2 = w9iVar.d;
        m.c();
        ghi.t((ghi) m.b, j2);
        int i = w9iVar.e;
        w9iVar.e = i + 1;
        m.c();
        ghi.o((ghi) m.b, i);
        String str = w9iVar.c;
        if (str != null) {
            m.c();
            ghi.y((ghi) m.b, str);
        }
        String str2 = w9iVar.h;
        if (str2 != null) {
            m.c();
            ghi.u((ghi) m.b, str2);
        }
        ogi l = qgi.l();
        l.c();
        qgi.n((qgi) l.b, e);
        l.c();
        qgi.m((qgi) l.b, this.a);
        m.c();
        ghi.r((ghi) m.b, (qgi) l.a());
        sgi l2 = tgi.l();
        if (w9iVar.b != null) {
            nji l3 = pji.l();
            String str3 = w9iVar.b;
            l3.c();
            pji.m((pji) l3.b, str3);
            l2.c();
            tgi.o((tgi) l2.b, (pji) l3.a());
        }
        l2.c();
        boolean z = false;
        tgi.p((tgi) l2.b, false);
        String str4 = w9iVar.f;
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
            tgi.q((tgi) l2.b, j);
        }
        int i2 = w9iVar.g;
        l2.c();
        tgi.t((tgi) l2.b, i2);
        if (w9iVar.a.c == 2) {
            z = true;
        }
        l2.c();
        tgi.u((tgi) l2.b, z);
        boolean z2 = w9iVar.i;
        l2.c();
        tgi.x((tgi) l2.b, z2);
        m.c();
        ghi.p((ghi) m.b, (tgi) l2.a());
        return m;
    }
}
