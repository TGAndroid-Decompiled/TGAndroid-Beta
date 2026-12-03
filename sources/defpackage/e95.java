package defpackage;

import org.telegram.tgnet.TLRPC;
public final class e95 implements f95 {
    public final boolean[] a;
    public final x6d b;

    public e95(boolean[] zArr, x6d x6dVar) {
        this.a = zArr;
        this.b = x6dVar;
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
        x6d x6dVar = this.b;
        x6dVar.b.b(4, null, x6dVar.c);
    }

    public final void d(TLRPC.WidgetQueryType widgetQueryType) {
        boolean[] zArr = this.a;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        x6d x6dVar = this.b;
        c7d.x(x6dVar.a, x6dVar.b, x6dVar.c, widgetQueryType, x6dVar.d);
    }
}
