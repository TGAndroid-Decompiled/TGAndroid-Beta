package defpackage;

import j$.util.Objects;
public final class il7 {
    public final e8f a;
    public final n8f b;
    public final m8f c;
    public final hdf d;
    public final boolean e;
    public final boolean f;
    public int g;
    public qq4 h;

    public il7(e8f e8fVar, n8f n8fVar, m8f m8fVar) {
        boolean z;
        hdf hdfVar;
        this.a = e8fVar;
        this.b = n8fVar;
        this.c = m8fVar;
        int i = e8fVar.b;
        qq4 qq4Var = e8fVar.g;
        if (i == 2) {
            z = true;
        } else {
            z = false;
        }
        this.e = z;
        this.f = Objects.equals(qq4Var.t, "application/x-itut-t35");
        if ("audio/true-hd".equals(qq4Var.t)) {
            hdfVar = new hdf();
        } else {
            hdfVar = null;
        }
        this.d = hdfVar;
    }
}
