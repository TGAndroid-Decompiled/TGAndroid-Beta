package defpackage;

import org.telegram.tgnet.TLRPC;
public final class rb5 implements sb5 {
    public final boolean[] a;
    public final lbd b;

    public rb5(boolean[] zArr, lbd lbdVar) {
        this.a = zArr;
        this.b = lbdVar;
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
        lbd lbdVar = this.b;
        lbdVar.b.b(4, null, lbdVar.c);
    }

    public final void d(TLRPC.WidgetQueryType widgetQueryType) {
        boolean[] zArr = this.a;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        lbd lbdVar = this.b;
        pbd.x(lbdVar.a, lbdVar.b, lbdVar.c, widgetQueryType, lbdVar.d);
    }
}
