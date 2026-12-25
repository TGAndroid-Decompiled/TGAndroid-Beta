package defpackage;

import org.telegram.tgnet.TLRPC;
public final class mh5 implements nh5 {
    public final boolean[] a;
    public final bnd b;

    public mh5(boolean[] zArr, bnd bndVar) {
        this.a = zArr;
        this.b = bndVar;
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
        bnd bndVar = this.b;
        bndVar.b.b(4, null, bndVar.c);
    }

    public final void d(TLRPC.WidgetQueryType widgetQueryType) {
        boolean[] zArr = this.a;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        bnd bndVar = this.b;
        gnd.x(bndVar.a, bndVar.b, bndVar.c, widgetQueryType, bndVar.d);
    }
}
