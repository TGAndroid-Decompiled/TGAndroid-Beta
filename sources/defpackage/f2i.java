package defpackage;

import android.os.Bundle;
import android.util.Log;
import java.math.BigInteger;
import java.util.Map;
public final class f2i {
    public static final el6 d = new el6("ApplicationAnalyticsUtils", null);
    public static final String e = "21.4.0";
    public final String a;
    public final Map b;
    public final Map c;

    public f2i(String str, Bundle bundle) {
        this.a = str;
        this.b = j3i.a("com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_ERROR", bundle);
        this.c = j3i.a("com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_CHANGE_REASON", bundle);
    }

    public final defpackage.b6i a(defpackage.oyh r5, int r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f2i.a(oyh, int):b6i");
    }

    public final z5i b(oyh oyhVar) {
        long j;
        z5i m = b6i.m();
        long j2 = oyhVar.d;
        m.c();
        b6i.t((b6i) m.b, j2);
        int i = oyhVar.e;
        oyhVar.e = i + 1;
        m.c();
        b6i.o((b6i) m.b, i);
        String str = oyhVar.c;
        if (str != null) {
            m.c();
            b6i.y((b6i) m.b, str);
        }
        String str2 = oyhVar.h;
        if (str2 != null) {
            m.c();
            b6i.u((b6i) m.b, str2);
        }
        i5i l = l5i.l();
        l.c();
        l5i.n((l5i) l.b, e);
        l.c();
        l5i.m((l5i) l.b, this.a);
        m.c();
        b6i.r((b6i) m.b, (l5i) l.a());
        n5i l2 = o5i.l();
        if (oyhVar.b != null) {
            h8i l3 = j8i.l();
            String str3 = oyhVar.b;
            l3.c();
            j8i.m((j8i) l3.b, str3);
            l2.c();
            o5i.o((o5i) l2.b, (j8i) l3.a());
        }
        l2.c();
        boolean z = false;
        o5i.p((o5i) l2.b, false);
        String str4 = oyhVar.f;
        if (str4 != null) {
            try {
                String replace = str4.replace("-", "");
                j = new BigInteger(replace.substring(0, Math.min(16, replace.length())), 16).longValue();
            } catch (NumberFormatException e2) {
                Object[] objArr = {str4};
                el6 el6Var = d;
                Log.w(el6Var.a, el6Var.d("receiverSessionId %s is not valid for hash", objArr), e2);
                j = 0;
            }
            l2.c();
            o5i.q((o5i) l2.b, j);
        }
        int i2 = oyhVar.g;
        l2.c();
        o5i.t((o5i) l2.b, i2);
        if (oyhVar.a.c == 2) {
            z = true;
        }
        l2.c();
        o5i.u((o5i) l2.b, z);
        boolean z2 = oyhVar.i;
        l2.c();
        o5i.x((o5i) l2.b, z2);
        m.c();
        b6i.p((b6i) m.b, (o5i) l2.a());
        return m;
    }
}
