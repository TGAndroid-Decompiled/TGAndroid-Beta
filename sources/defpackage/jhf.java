package defpackage;

import android.content.Context;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
public final class jhf implements fgf {
    public final x86 a;
    public final agf b;

    public jhf(Context context, agf agfVar) {
        this.b = agfVar;
        c71 c71Var = c71.e;
        pfc.b(context);
        mfc c = pfc.a().c(c71Var);
        if (c71.d.contains(new n64("json"))) {
            new x86(new zdf(c, (byte) 2));
        }
        this.a = new x86(new zdf(c, (byte) 3));
    }

    @Override
    public final void a(qgc qgcVar) {
        rnd rndVar;
        fz7 fz7Var;
        agf agfVar = this.b;
        agfVar.getClass();
        ofc ofcVar = (ofc) this.a.get();
        agfVar.getClass();
        yhf yhfVar = yhf.n;
        zxd zxdVar = (zxd) qgcVar.b;
        ((f8f) qgcVar.c).h = false;
        f8f f8fVar = (f8f) qgcVar.c;
        f8fVar.f = Boolean.FALSE;
        zxdVar.b = new fcf(f8fVar);
        try {
            yhf.M3();
            v1f v1fVar = new v1f(zxdVar);
            w59 w59Var = new w59();
            yhfVar.f(w59Var);
            HashMap hashMap = new HashMap(w59Var.a);
            HashMap hashMap2 = new HashMap(w59Var.b);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                rndVar = new rnd(byteArrayOutputStream, hashMap, hashMap2);
                fz7Var = (fz7) hashMap.get(v1f.class);
            } catch (IOException unused) {
            }
            if (fz7Var != null) {
                fz7Var.a(v1fVar, rndVar);
                ofcVar.a(new ya0(null, byteArrayOutputStream.toByteArray(), mv8.b, null), new nfc((byte) 0));
                return;
            }
            throw new RuntimeException("No encoder for ".concat(String.valueOf(v1f.class)));
        } catch (UnsupportedEncodingException e) {
            throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e);
        }
    }
}
