package defpackage;

import android.os.Bundle;
import android.util.Log;
import java.math.BigInteger;
import java.util.Map;
public final class naf {
    public static final oh6 d = new oh6("ApplicationAnalyticsUtils", null);
    public static final String e = "21.4.0";
    public final String a;
    public final Map b;
    public final Map c;

    public naf(String str, Bundle bundle) {
        this.a = str;
        this.b = t9f.a("com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_ERROR", bundle);
        this.c = t9f.a("com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_CHANGE_REASON", bundle);
    }

    public final defpackage.hef a(defpackage.w6f r5, int r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.naf.a(w6f, int):hef");
    }

    public final fef b(w6f w6fVar) {
        long j;
        fef m = hef.m();
        long j2 = w6fVar.d;
        m.c();
        hef.t((hef) m.b, j2);
        int i = w6fVar.e;
        w6fVar.e = i + 1;
        m.c();
        hef.o((hef) m.b, i);
        String str = w6fVar.c;
        if (str != null) {
            m.c();
            hef.y((hef) m.b, str);
        }
        String str2 = w6fVar.h;
        if (str2 != null) {
            m.c();
            hef.u((hef) m.b, str2);
        }
        pdf l = sdf.l();
        l.c();
        sdf.n((sdf) l.b, e);
        l.c();
        sdf.m((sdf) l.b, this.a);
        m.c();
        hef.r((hef) m.b, (sdf) l.a());
        udf l2 = vdf.l();
        if (w6fVar.b != null) {
            ogf l3 = qgf.l();
            String str3 = w6fVar.b;
            l3.c();
            qgf.m((qgf) l3.b, str3);
            l2.c();
            vdf.o((vdf) l2.b, (qgf) l3.a());
        }
        l2.c();
        boolean z = false;
        vdf.p((vdf) l2.b, false);
        String str4 = w6fVar.f;
        if (str4 != null) {
            try {
                String replace = str4.replace("-", "");
                j = new BigInteger(replace.substring(0, Math.min(16, replace.length())), 16).longValue();
            } catch (NumberFormatException e2) {
                Object[] objArr = {str4};
                oh6 oh6Var = d;
                Log.w(oh6Var.a, oh6Var.d("receiverSessionId %s is not valid for hash", objArr), e2);
                j = 0;
            }
            l2.c();
            vdf.q((vdf) l2.b, j);
        }
        int i2 = w6fVar.g;
        l2.c();
        vdf.t((vdf) l2.b, i2);
        if (w6fVar.a.c == 2) {
            z = true;
        }
        l2.c();
        vdf.u((vdf) l2.b, z);
        boolean z2 = w6fVar.i;
        l2.c();
        vdf.x((vdf) l2.b, z2);
        m.c();
        hef.p((hef) m.b, (vdf) l2.a());
        return m;
    }
}
