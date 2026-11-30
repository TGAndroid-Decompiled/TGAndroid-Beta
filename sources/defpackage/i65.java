package defpackage;

import org.telegram.tgnet.TLRPC;
public final class i65 implements j65 {
    public final boolean[] a;
    public final d3d b;

    public i65(boolean[] zArr, d3d d3dVar) {
        this.a = zArr;
        this.b = d3dVar;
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
        d3d d3dVar = this.b;
        d3dVar.b.b(4, null, d3dVar.c);
    }

    public final void d(TLRPC.WidgetQueryType widgetQueryType) {
        boolean[] zArr = this.a;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        d3d d3dVar = this.b;
        h3d.x(d3dVar.a, d3dVar.b, d3dVar.c, widgetQueryType, d3dVar.d);
    }
}
