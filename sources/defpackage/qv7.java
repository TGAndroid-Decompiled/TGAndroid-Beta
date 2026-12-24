package defpackage;

import j$.util.Objects;
public final class qv7 {
    public final nmc a;
    public final wmc b;
    public final vmc c;
    public final mrc d;
    public final boolean e;
    public final boolean f;
    public int g;
    public ix4 h;

    public qv7(nmc nmcVar, wmc wmcVar, vmc vmcVar) {
        boolean z;
        mrc mrcVar;
        this.a = nmcVar;
        this.b = wmcVar;
        this.c = vmcVar;
        int i = nmcVar.b;
        ix4 ix4Var = nmcVar.g;
        if (i == 2) {
            z = true;
        } else {
            z = false;
        }
        this.e = z;
        this.f = Objects.equals(ix4Var.t, "application/x-itut-t35");
        if ("audio/true-hd".equals(ix4Var.t)) {
            mrcVar = new mrc();
        } else {
            mrcVar = null;
        }
        this.d = mrcVar;
    }
}
