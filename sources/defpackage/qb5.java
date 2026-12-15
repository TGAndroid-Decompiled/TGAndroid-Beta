package defpackage;

import org.telegram.tgnet.TLRPC;
public final class qb5 implements rb5 {
    public final boolean[] a;
    public final jbd b;

    public qb5(boolean[] zArr, jbd jbdVar) {
        this.a = zArr;
        this.b = jbdVar;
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
        jbd jbdVar = this.b;
        jbdVar.b.b(4, null, jbdVar.c);
    }

    public final void d(TLRPC.WidgetQueryType widgetQueryType) {
        boolean[] zArr = this.a;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        jbd jbdVar = this.b;
        nbd.x(jbdVar.a, jbdVar.b, jbdVar.c, widgetQueryType, jbdVar.d);
    }
}
