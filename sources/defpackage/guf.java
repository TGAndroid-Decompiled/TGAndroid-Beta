package defpackage;

import android.content.Context;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
public final class guf implements ctf {
    public final nf6 a;
    public final xsf b;

    public guf(Context context, xsf xsfVar) {
        this.b = xsfVar;
        t81 t81Var = t81.e;
        oqc.b(context);
        mqc c = oqc.a().c(t81Var);
        if (t81.d.contains(new ra4("json"))) {
            new nf6(new xqf(c, (byte) 2));
        }
        this.a = new nf6(new xqf(c, (byte) 3));
    }

    @Override
    public final void a(s8b s8bVar) {
        t0e t0eVar;
        y68 y68Var;
        xsf xsfVar = this.b;
        xsfVar.getClass();
        nqc nqcVar = (nqc) this.a.get();
        xsfVar.getClass();
        q6g q6gVar = q6g.n;
        g5e g5eVar = (g5e) s8bVar.b;
        ((dlf) s8bVar.c).h = false;
        dlf dlfVar = (dlf) s8bVar.c;
        dlfVar.f = Boolean.FALSE;
        g5eVar.b = new cpf(dlfVar);
        try {
            wuf.N1();
            tef tefVar = new tef(g5eVar);
            s8b s8bVar2 = new s8b((byte) 16);
            q6gVar.a(s8bVar2);
            HashMap hashMap = new HashMap((HashMap) s8bVar2.b);
            HashMap hashMap2 = new HashMap((HashMap) s8bVar2.c);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                t0eVar = new t0e(byteArrayOutputStream, hashMap, hashMap2);
                y68Var = (y68) hashMap.get(tef.class);
            } catch (IOException unused) {
            }
            if (y68Var != null) {
                y68Var.a(tefVar, t0eVar);
                nqcVar.a(new jc0(null, byteArrayOutputStream.toByteArray(), v39.b, null), new w5c((byte) 12));
                return;
            }
            throw new RuntimeException("No encoder for ".concat(String.valueOf(tef.class)));
        } catch (UnsupportedEncodingException e) {
            throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e);
        }
    }
}
