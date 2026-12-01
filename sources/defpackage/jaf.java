package defpackage;

import android.os.Bundle;
import android.util.Log;
import java.math.BigInteger;
import java.util.Map;
public final class jaf {
    public static final oh6 d = new oh6("ApplicationAnalyticsUtils", null);
    public static final String e = "21.4.0";
    public final String a;
    public final Map b;
    public final Map c;

    public jaf(String str, Bundle bundle) {
        this.a = str;
        this.b = p9f.a("com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_ERROR", bundle);
        this.c = p9f.a("com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_CHANGE_REASON", bundle);
    }

    public final defpackage.def a(defpackage.s6f r5, int r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jaf.a(s6f, int):def");
    }

    public final bef b(s6f s6fVar) {
        long j;
        bef m = def.m();
        long j2 = s6fVar.d;
        m.c();
        def.t((def) m.b, j2);
        int i = s6fVar.e;
        s6fVar.e = i + 1;
        m.c();
        def.o((def) m.b, i);
        String str = s6fVar.c;
        if (str != null) {
            m.c();
            def.y((def) m.b, str);
        }
        String str2 = s6fVar.h;
        if (str2 != null) {
            m.c();
            def.u((def) m.b, str2);
        }
        ldf l = odf.l();
        l.c();
        odf.n((odf) l.b, e);
        l.c();
        odf.m((odf) l.b, this.a);
        m.c();
        def.r((def) m.b, (odf) l.a());
        qdf l2 = rdf.l();
        if (s6fVar.b != null) {
            kgf l3 = mgf.l();
            String str3 = s6fVar.b;
            l3.c();
            mgf.m((mgf) l3.b, str3);
            l2.c();
            rdf.o((rdf) l2.b, (mgf) l3.a());
        }
        l2.c();
        boolean z = false;
        rdf.p((rdf) l2.b, false);
        String str4 = s6fVar.f;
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
            rdf.q((rdf) l2.b, j);
        }
        int i2 = s6fVar.g;
        l2.c();
        rdf.t((rdf) l2.b, i2);
        if (s6fVar.a.c == 2) {
            z = true;
        }
        l2.c();
        rdf.u((rdf) l2.b, z);
        boolean z2 = s6fVar.i;
        l2.c();
        rdf.x((rdf) l2.b, z2);
        m.c();
        def.p((def) m.b, (rdf) l2.a());
        return m;
    }
}
