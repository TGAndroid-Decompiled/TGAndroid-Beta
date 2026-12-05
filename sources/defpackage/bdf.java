package defpackage;

import android.os.Bundle;
import android.util.Log;
import java.math.BigInteger;
import java.util.Map;
public final class bdf {
    public static final ui6 d = new ui6("ApplicationAnalyticsUtils", null);
    public static final String e = "21.4.0";
    public final String a;
    public final Map b;
    public final Map c;

    public bdf(String str, Bundle bundle) {
        this.a = str;
        this.b = lcf.a("com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_ERROR", bundle);
        this.c = lcf.a("com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_CHANGE_REASON", bundle);
    }

    public final defpackage.wgf a(defpackage.k9f r5, int r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bdf.a(k9f, int):wgf");
    }

    public final ugf b(k9f k9fVar) {
        long j;
        ugf m = wgf.m();
        long j2 = k9fVar.d;
        m.c();
        wgf.t((wgf) m.b, j2);
        int i = k9fVar.e;
        k9fVar.e = i + 1;
        m.c();
        wgf.o((wgf) m.b, i);
        String str = k9fVar.c;
        if (str != null) {
            m.c();
            wgf.y((wgf) m.b, str);
        }
        String str2 = k9fVar.h;
        if (str2 != null) {
            m.c();
            wgf.u((wgf) m.b, str2);
        }
        dgf l = ggf.l();
        l.c();
        ggf.n((ggf) l.b, e);
        l.c();
        ggf.m((ggf) l.b, this.a);
        m.c();
        wgf.r((wgf) m.b, (ggf) l.a());
        igf l2 = jgf.l();
        if (k9fVar.b != null) {
            cjf l3 = ejf.l();
            String str3 = k9fVar.b;
            l3.c();
            ejf.m((ejf) l3.b, str3);
            l2.c();
            jgf.o((jgf) l2.b, (ejf) l3.a());
        }
        l2.c();
        boolean z = false;
        jgf.p((jgf) l2.b, false);
        String str4 = k9fVar.f;
        if (str4 != null) {
            try {
                String replace = str4.replace("-", "");
                j = new BigInteger(replace.substring(0, Math.min(16, replace.length())), 16).longValue();
            } catch (NumberFormatException e2) {
                Object[] objArr = {str4};
                ui6 ui6Var = d;
                Log.w(ui6Var.a, ui6Var.d("receiverSessionId %s is not valid for hash", objArr), e2);
                j = 0;
            }
            l2.c();
            jgf.q((jgf) l2.b, j);
        }
        int i2 = k9fVar.g;
        l2.c();
        jgf.t((jgf) l2.b, i2);
        if (k9fVar.a.c == 2) {
            z = true;
        }
        l2.c();
        jgf.u((jgf) l2.b, z);
        boolean z2 = k9fVar.i;
        l2.c();
        jgf.x((jgf) l2.b, z2);
        m.c();
        wgf.p((wgf) m.b, (jgf) l2.a());
        return m;
    }
}
