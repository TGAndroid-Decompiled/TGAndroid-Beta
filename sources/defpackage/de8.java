package defpackage;

import android.net.Uri;
public final class de8 implements tn6 {
    public final long a;
    public final qc3 b;
    public final byte c;
    public final rkb d;
    public final ce8 e;
    public volatile Object f;

    public de8(fld fldVar) {
        this.d = new rkb((kc3) fldVar.b);
        this.b = (qc3) fldVar.c;
        this.c = (byte) 4;
        this.e = (ce8) fldVar.d;
        this.a = on6.h.getAndIncrement();
    }

    @Override
    public final void a() {
        this.d.b = 0L;
        oc3 oc3Var = new oc3(this.d, this.b);
        try {
            oc3Var.a.open(oc3Var.b);
            oc3Var.d = true;
            Uri uri = this.d.a.getUri();
            uri.getClass();
            this.f = this.e.a1(uri, oc3Var);
        } finally {
            swc.h(oc3Var);
        }
    }

    @Override
    public final void i() {
    }

    public de8(kc3 kc3Var, qc3 qc3Var, int i, ce8 ce8Var) {
        this.d = new rkb(kc3Var);
        this.b = qc3Var;
        this.c = i;
        this.e = ce8Var;
        this.a = on6.h.getAndIncrement();
    }
}
