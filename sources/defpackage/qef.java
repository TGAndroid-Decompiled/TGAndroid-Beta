package defpackage;

import android.content.Context;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
public final class qef implements mdf {
    public final p66 a;
    public final hdf b;

    public qef(Context context, hdf hdfVar) {
        this.b = hdfVar;
        p61 p61Var = p61.e;
        vcc.b(context);
        scc c = vcc.a().c(p61Var);
        if (p61.d.contains(new r54("json"))) {
            new p66(new gbf(c, (byte) 2));
        }
        this.a = new p66(new gbf(c, (byte) 3));
    }

    @Override
    public final void a(dkb dkbVar) {
        ykd ykdVar;
        gx7 gx7Var;
        hdf hdfVar = this.b;
        hdfVar.getClass();
        tcc tccVar = (tcc) this.a.get();
        hdfVar.getClass();
        fff fffVar = fff.n;
        c0e c0eVar = (c0e) dkbVar.b;
        ((n5f) dkbVar.c).h = false;
        n5f n5fVar = (n5f) dkbVar.c;
        n5fVar.f = Boolean.FALSE;
        c0eVar.b = new m9f(n5fVar);
        try {
            fff.O3();
            dze dzeVar = new dze(c0eVar);
            i39 i39Var = new i39();
            fffVar.j(i39Var);
            HashMap hashMap = new HashMap(i39Var.a);
            HashMap hashMap2 = new HashMap(i39Var.b);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                ykdVar = new ykd(byteArrayOutputStream, hashMap, hashMap2);
                gx7Var = (gx7) hashMap.get(dze.class);
            } catch (IOException unused) {
            }
            if (gx7Var != null) {
                gx7Var.a(dzeVar, ykdVar);
                tccVar.a(new na0(null, byteArrayOutputStream.toByteArray(), gt8.b, null), new xob((byte) 27));
                return;
            }
            throw new RuntimeException("No encoder for ".concat(String.valueOf(dze.class)));
        } catch (UnsupportedEncodingException e) {
            throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e);
        }
    }
}
