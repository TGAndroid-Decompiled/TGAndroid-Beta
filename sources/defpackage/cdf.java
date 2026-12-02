package defpackage;

import android.content.Context;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
public final class cdf implements xbf {
    public final f66 a;
    public final tbf b;

    public cdf(Context context, tbf tbfVar) {
        this.b = tbfVar;
        o61 o61Var = o61.e;
        gbc.b(context);
        ebc c = gbc.a().c(o61Var);
        if (o61.d.contains(new q54("json"))) {
            new f66(new s9f(c, (byte) 2));
        }
        this.a = new f66(new s9f(c, (byte) 3));
    }

    @Override
    public final void a(qib qibVar) {
        jjd jjdVar;
        xv7 xv7Var;
        tbf tbfVar = this.b;
        tbfVar.getClass();
        fbc fbcVar = (fbc) this.a.get();
        tbfVar.getClass();
        rdf rdfVar = rdf.n;
        nyd nydVar = (nyd) qibVar.b;
        ((x3f) qibVar.c).h = false;
        x3f x3fVar = (x3f) qibVar.c;
        x3fVar.f = Boolean.FALSE;
        nydVar.b = new x7f(x3fVar);
        try {
            rdf.O3();
            nxe nxeVar = new nxe(nydVar);
            b29 b29Var = new b29();
            rdfVar.m(b29Var);
            HashMap hashMap = new HashMap(b29Var.a);
            HashMap hashMap2 = new HashMap(b29Var.b);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                jjdVar = new jjd(byteArrayOutputStream, hashMap, hashMap2);
                xv7Var = (xv7) hashMap.get(nxe.class);
            } catch (IOException unused) {
            }
            if (xv7Var != null) {
                xv7Var.a(nxeVar, jjdVar);
                fbcVar.a(new ma0(null, byteArrayOutputStream.toByteArray(), wr8.b, null), new knb((byte) 20));
                return;
            }
            throw new RuntimeException("No encoder for ".concat(String.valueOf(nxe.class)));
        } catch (UnsupportedEncodingException e) {
            throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e);
        }
    }
}
