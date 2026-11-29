package defpackage;

import org.telegram.tgnet.TLRPC;
public final class d75 implements e75 {
    public final boolean[] a;
    public final n3d b;

    public d75(boolean[] zArr, n3d n3dVar) {
        this.a = zArr;
        this.b = n3dVar;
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
        n3d n3dVar = this.b;
        n3dVar.b.b(4, null, n3dVar.c);
    }

    public final void d(TLRPC.WidgetQueryType widgetQueryType) {
        boolean[] zArr = this.a;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        n3d n3dVar = this.b;
        r3d.x(n3dVar.a, n3dVar.b, n3dVar.c, widgetQueryType, n3dVar.d);
    }
}
