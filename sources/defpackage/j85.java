package defpackage;

import org.telegram.tgnet.TLRPC;
public final class j85 implements k85 {
    public final boolean[] a;
    public final y5d b;

    public j85(boolean[] zArr, y5d y5dVar) {
        this.a = zArr;
        this.b = y5dVar;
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
        y5d y5dVar = this.b;
        y5dVar.b.b(4, null, y5dVar.c);
    }

    public final void d(TLRPC.WidgetQueryType widgetQueryType) {
        boolean[] zArr = this.a;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        y5d y5dVar = this.b;
        d6d.x(y5dVar.a, y5dVar.b, y5dVar.c, widgetQueryType, y5dVar.d);
    }
}
