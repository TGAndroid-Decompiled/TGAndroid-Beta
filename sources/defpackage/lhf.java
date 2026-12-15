package defpackage;

import android.content.Context;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
public final class lhf implements hgf {
    public final y86 a;
    public final cgf b;

    public lhf(Context context, cgf cgfVar) {
        this.b = cgfVar;
        c71 c71Var = c71.e;
        rfc.b(context);
        ofc c = rfc.a().c(c71Var);
        if (c71.d.contains(new o64("json"))) {
            new y86(new bef(c, (byte) 2));
        }
        this.a = new y86(new bef(c, (byte) 3));
    }

    @Override
    public final void a(sgc sgcVar) {
        tnd tndVar;
        gz7 gz7Var;
        cgf cgfVar = this.b;
        cgfVar.getClass();
        qfc qfcVar = (qfc) this.a.get();
        cgfVar.getClass();
        aif aifVar = aif.n;
        byd bydVar = (byd) sgcVar.b;
        ((h8f) sgcVar.c).h = false;
        h8f h8fVar = (h8f) sgcVar.c;
        h8fVar.f = Boolean.FALSE;
        bydVar.b = new hcf(h8fVar);
        try {
            aif.M3();
            x1f x1fVar = new x1f(bydVar);
            x59 x59Var = new x59();
            aifVar.f(x59Var);
            HashMap hashMap = new HashMap(x59Var.a);
            HashMap hashMap2 = new HashMap(x59Var.b);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                tndVar = new tnd(byteArrayOutputStream, hashMap, hashMap2);
                gz7Var = (gz7) hashMap.get(x1f.class);
            } catch (IOException unused) {
            }
            if (gz7Var != null) {
                gz7Var.a(x1fVar, tndVar);
                qfcVar.a(new ya0(null, byteArrayOutputStream.toByteArray(), nv8.b, null), new pfc((byte) 0));
                return;
            }
            throw new RuntimeException("No encoder for ".concat(String.valueOf(x1f.class)));
        } catch (UnsupportedEncodingException e) {
            throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e);
        }
    }
}
