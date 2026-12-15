package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ub5 implements vb5 {
    public final boolean[] a;
    public final nbd b;

    public ub5(boolean[] zArr, nbd nbdVar) {
        this.a = zArr;
        this.b = nbdVar;
    }

    @Override
    public final void a() {
        boolean[] zArr = this.a;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        this.b.a();
    }

    @Override
    public final void b() {
        boolean[] zArr = this.a;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        this.b.b();
    }

    public final void c() {
        boolean[] zArr = this.a;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        nbd nbdVar = this.b;
        nbdVar.b.b(4, null, nbdVar.c);
    }

    public final void d(TLRPC.WidgetQueryType widgetQueryType) {
        boolean[] zArr = this.a;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        nbd nbdVar = this.b;
        rbd.x(nbdVar.a, nbdVar.b, nbdVar.c, widgetQueryType, nbdVar.d);
    }
}
