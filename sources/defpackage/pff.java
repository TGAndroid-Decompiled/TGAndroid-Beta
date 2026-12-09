package defpackage;

import android.content.Context;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
public final class pff implements lef {
    public final b86 a;
    public final gef b;

    public pff(Context context, gef gefVar) {
        this.b = gefVar;
        z61 z61Var = z61.e;
        udc.b(context);
        sdc c = udc.a().c(z61Var);
        if (z61.d.contains(new z54("json"))) {
            new b86(new fcf(c, (byte) 2));
        }
        this.a = new b86(new fcf(c, (byte) 3));
    }

    @Override
    public final void a(vec vecVar) {
        wld wldVar;
        sy7 sy7Var;
        gef gefVar = this.b;
        gefVar.getClass();
        tdc tdcVar = (tdc) this.a.get();
        gefVar.getClass();
        egf egfVar = egf.n;
        z0e z0eVar = (z0e) vecVar.b;
        ((l6f) vecVar.c).h = false;
        l6f l6fVar = (l6f) vecVar.c;
        l6fVar.f = Boolean.FALSE;
        z0eVar.b = new laf(l6fVar);
        try {
            egf.L3();
            b0f b0fVar = new b0f(z0eVar);
            c59 c59Var = new c59();
            egfVar.j(c59Var);
            HashMap hashMap = new HashMap(c59Var.a);
            HashMap hashMap2 = new HashMap(c59Var.b);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                wldVar = new wld(byteArrayOutputStream, hashMap, hashMap2);
                sy7Var = (sy7) hashMap.get(b0f.class);
            } catch (IOException unused) {
            }
            if (sy7Var != null) {
                sy7Var.a(b0fVar, wldVar);
                tdcVar.a(new xa0(null, byteArrayOutputStream.toByteArray(), su8.b, null), new bqb((byte) 26));
                return;
            }
            throw new RuntimeException("No encoder for ".concat(String.valueOf(b0f.class)));
        } catch (UnsupportedEncodingException e) {
            throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e);
        }
    }
}
