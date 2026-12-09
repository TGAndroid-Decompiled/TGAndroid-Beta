package defpackage;

import android.os.Bundle;
import android.util.Log;
import java.math.BigInteger;
import java.util.Map;
public final class aef {
    public static final ek6 d = new ek6("ApplicationAnalyticsUtils", null);
    public static final String e = "21.4.0";
    public final String a;
    public final Map b;
    public final Map c;

    public aef(String str, Bundle bundle) {
        this.a = str;
        this.b = ldf.a("com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_ERROR", bundle);
        this.c = ldf.a("com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_CHANGE_REASON", bundle);
    }

    public final defpackage.vhf a(defpackage.jaf r5, int r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.aef.a(jaf, int):vhf");
    }

    public final thf b(jaf jafVar) {
        long j;
        thf m = vhf.m();
        long j2 = jafVar.d;
        m.c();
        vhf.t((vhf) m.b, j2);
        int i = jafVar.e;
        jafVar.e = i + 1;
        m.c();
        vhf.o((vhf) m.b, i);
        String str = jafVar.c;
        if (str != null) {
            m.c();
            vhf.y((vhf) m.b, str);
        }
        String str2 = jafVar.h;
        if (str2 != null) {
            m.c();
            vhf.u((vhf) m.b, str2);
        }
        chf l = fhf.l();
        l.c();
        fhf.n((fhf) l.b, e);
        l.c();
        fhf.m((fhf) l.b, this.a);
        m.c();
        vhf.r((vhf) m.b, (fhf) l.a());
        hhf l2 = ihf.l();
        if (jafVar.b != null) {
            bkf l3 = dkf.l();
            String str3 = jafVar.b;
            l3.c();
            dkf.m((dkf) l3.b, str3);
            l2.c();
            ihf.o((ihf) l2.b, (dkf) l3.a());
        }
        l2.c();
        boolean z = false;
        ihf.p((ihf) l2.b, false);
        String str4 = jafVar.f;
        if (str4 != null) {
            try {
                String replace = str4.replace("-", "");
                j = new BigInteger(replace.substring(0, Math.min(16, replace.length())), 16).longValue();
            } catch (NumberFormatException e2) {
                Object[] objArr = {str4};
                ek6 ek6Var = d;
                Log.w(ek6Var.a, ek6Var.d("receiverSessionId %s is not valid for hash", objArr), e2);
                j = 0;
            }
            l2.c();
            ihf.q((ihf) l2.b, j);
        }
        int i2 = jafVar.g;
        l2.c();
        ihf.t((ihf) l2.b, i2);
        if (jafVar.a.c == 2) {
            z = true;
        }
        l2.c();
        ihf.u((ihf) l2.b, z);
        boolean z2 = jafVar.i;
        l2.c();
        ihf.x((ihf) l2.b, z2);
        m.c();
        vhf.p((vhf) m.b, (ihf) l2.a());
        return m;
    }
}
