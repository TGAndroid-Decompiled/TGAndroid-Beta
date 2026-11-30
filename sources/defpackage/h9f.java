package defpackage;

import android.content.Context;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
public final class h9f implements c8f {
    public final k36 a;
    public final y7f b;

    public h9f(Context context, y7f y7fVar) {
        this.b = y7fVar;
        r51 r51Var = r51.e;
        y7c.b(context);
        w7c c = y7c.a().c(r51Var);
        if (r51.d.contains(new w34("json"))) {
            new k36(new x5f(c, (byte) 2));
        }
        this.a = new k36(new x5f(c, (byte) 3));
    }

    @Override
    public final void a(qkc qkcVar) {
        ofd ofdVar;
        us7 us7Var;
        y7f y7fVar = this.b;
        y7fVar.getClass();
        x7c x7cVar = (x7c) this.a.get();
        y7fVar.getClass();
        w9f w9fVar = w9f.n;
        ewd ewdVar = (ewd) qkcVar.b;
        ((d0f) qkcVar.c).h = false;
        d0f d0fVar = (d0f) qkcVar.c;
        d0fVar.f = Boolean.FALSE;
        ewdVar.b = new d4f(d0fVar);
        try {
            w9f.O3();
            tte tteVar = new tte(ewdVar);
            qkc qkcVar2 = new qkc((byte) 9);
            w9fVar.j(qkcVar2);
            HashMap hashMap = new HashMap((HashMap) qkcVar2.b);
            HashMap hashMap2 = new HashMap((HashMap) qkcVar2.c);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                ofdVar = new ofd(byteArrayOutputStream, hashMap, hashMap2);
                us7Var = (us7) hashMap.get(tte.class);
            } catch (IOException unused) {
            }
            if (us7Var != null) {
                us7Var.a(tteVar, ofdVar);
                x7cVar.a(new p90(null, byteArrayOutputStream.toByteArray(), uo8.b, null), new wtb((byte) 10));
                return;
            }
            throw new RuntimeException("No encoder for ".concat(String.valueOf(tte.class)));
        } catch (UnsupportedEncodingException e) {
            throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e);
        }
    }
}
