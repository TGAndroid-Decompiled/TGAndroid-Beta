package defpackage;

import android.content.Context;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
public final class vkf implements rjf {
    public final m96 a;
    public final mjf b;

    public vkf(Context context, mjf mjfVar) {
        this.b = mjfVar;
        z61 z61Var = z61.e;
        iic.b(context);
        fic c = iic.a().c(z61Var);
        if (z61.d.contains(new m64("json"))) {
            new m96(new lhf(c, (byte) 2));
        }
        this.a = new m96(new lhf(c, (byte) 3));
    }

    @Override
    public final void a(zob zobVar) {
        drd drdVar;
        m08 m08Var;
        mjf mjfVar = this.b;
        mjfVar.getClass();
        hic hicVar = (hic) this.a.get();
        mjfVar.getClass();
        klf klfVar = klf.n;
        b0e b0eVar = (b0e) zobVar.b;
        ((rbf) zobVar.c).h = false;
        rbf rbfVar = (rbf) zobVar.c;
        rbfVar.f = Boolean.FALSE;
        b0eVar.b = new rff(rbfVar);
        try {
            klf.M3();
            h5f h5fVar = new h5f(b0eVar);
            t79 t79Var = new t79();
            klfVar.f(t79Var);
            HashMap hashMap = new HashMap(t79Var.a);
            HashMap hashMap2 = new HashMap(t79Var.b);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                drdVar = new drd(byteArrayOutputStream, hashMap, hashMap2);
                m08Var = (m08) hashMap.get(h5f.class);
            } catch (IOException unused) {
            }
            if (m08Var != null) {
                m08Var.a(h5fVar, drdVar);
                hicVar.a(new ya0(null, byteArrayOutputStream.toByteArray(), fx8.b, null), new gic((byte) 0));
                return;
            }
            throw new RuntimeException("No encoder for ".concat(String.valueOf(h5f.class)));
        } catch (UnsupportedEncodingException e) {
            throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e);
        }
    }
}
