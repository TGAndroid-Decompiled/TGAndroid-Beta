package defpackage;

import android.content.Context;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
public final class ccf implements xaf {
    public final k56 a;
    public final taf b;

    public ccf(Context context, taf tafVar) {
        this.b = tafVar;
        c61 c61Var = c61.e;
        nac.b(context);
        lac c = nac.a().c(c61Var);
        if (c61.d.contains(new v44("json"))) {
            new k56(new s8f(c, (byte) 2));
        }
        this.a = new k56(new s8f(c, (byte) 3));
    }

    @Override
    public final void a(qob qobVar) {
        kid kidVar;
        hv7 hv7Var;
        taf tafVar = this.b;
        tafVar.getClass();
        mac macVar = (mac) this.a.get();
        tafVar.getClass();
        rcf rcfVar = rcf.n;
        nxd nxdVar = (nxd) qobVar.b;
        ((z2f) qobVar.c).h = false;
        z2f z2fVar = (z2f) qobVar.c;
        z2fVar.f = Boolean.FALSE;
        nxdVar.b = new y6f(z2fVar);
        try {
            rcf.O3();
            pwe pweVar = new pwe(nxdVar);
            qob qobVar2 = new qob((byte) 11);
            rcfVar.j(qobVar2);
            HashMap hashMap = new HashMap((HashMap) qobVar2.b);
            HashMap hashMap2 = new HashMap((HashMap) qobVar2.c);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                kidVar = new kid(byteArrayOutputStream, hashMap, hashMap2);
                hv7Var = (hv7) hashMap.get(pwe.class);
            } catch (IOException unused) {
            }
            if (hv7Var != null) {
                hv7Var.a(pweVar, kidVar);
                macVar.a(new z90(null, byteArrayOutputStream.toByteArray(), hr8.b, null), new rmb((byte) 21));
                return;
            }
            throw new RuntimeException("No encoder for ".concat(String.valueOf(pwe.class)));
        } catch (UnsupportedEncodingException e) {
            throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e);
        }
    }
}
