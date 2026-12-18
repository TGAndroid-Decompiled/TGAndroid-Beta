package defpackage;

import android.content.Context;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
public final class trf implements pqf {
    public final ee6 a;
    public final kqf b;

    public trf(Context context, kqf kqfVar) {
        this.b = kqfVar;
        t71 t71Var = t71.e;
        ioc.b(context);
        goc c = ioc.a().c(t71Var);
        if (t71.d.contains(new k94("json"))) {
            new ee6(new kof(c, (byte) 2));
        }
        this.a = new ee6(new kof(c, (byte) 3));
    }

    @Override
    public final void a(iga igaVar) {
        fyd fydVar;
        j58 j58Var;
        kqf kqfVar = this.b;
        kqfVar.getClass();
        hoc hocVar = (hoc) this.a.get();
        kqfVar.getClass();
        e4g e4gVar = e4g.n;
        r2e r2eVar = (r2e) igaVar.b;
        ((qif) igaVar.c).h = false;
        qif qifVar = (qif) igaVar.c;
        qifVar.f = Boolean.FALSE;
        r2eVar.b = new pmf(qifVar);
        try {
            jsf.g2();
            gcf gcfVar = new gcf(r2eVar);
            iga igaVar2 = new iga((byte) 19);
            e4gVar.a(igaVar2);
            HashMap hashMap = new HashMap((HashMap) igaVar2.b);
            HashMap hashMap2 = new HashMap((HashMap) igaVar2.c);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                fydVar = new fyd(byteArrayOutputStream, hashMap, hashMap2);
                j58Var = (j58) hashMap.get(gcf.class);
            } catch (IOException unused) {
            }
            if (j58Var != null) {
                j58Var.a(gcfVar, fydVar);
                hocVar.a(new jb0(null, byteArrayOutputStream.toByteArray(), i29.b, null), new nhc((byte) 7));
                return;
            }
            throw new RuntimeException("No encoder for ".concat(String.valueOf(gcf.class)));
        } catch (UnsupportedEncodingException e) {
            throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e);
        }
    }
}
