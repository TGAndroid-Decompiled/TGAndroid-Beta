package defpackage;

import android.net.Uri;
public final class df8 implements wn6 {
    public final long a;
    public final sc3 b;
    public final byte c;
    public final qlb d;
    public final cf8 e;
    public volatile Object f;

    public df8(omd omdVar) {
        this.d = new qlb((mc3) omdVar.b);
        this.b = (sc3) omdVar.c;
        this.c = (byte) 4;
        this.e = (cf8) omdVar.d;
        this.a = rn6.h.getAndIncrement();
    }

    @Override
    public final void a() {
        this.d.b = 0L;
        qc3 qc3Var = new qc3(this.d, this.b);
        try {
            qc3Var.a.open(qc3Var.b);
            qc3Var.d = true;
            Uri uri = this.d.a.getUri();
            uri.getClass();
            this.f = this.e.b1(uri, qc3Var);
        } finally {
            ayc.h(qc3Var);
        }
    }

    @Override
    public final void i() {
    }

    public df8(mc3 mc3Var, sc3 sc3Var, int i, cf8 cf8Var) {
        this.d = new qlb(mc3Var);
        this.b = sc3Var;
        this.c = i;
        this.e = cf8Var;
        this.a = rn6.h.getAndIncrement();
    }
}
