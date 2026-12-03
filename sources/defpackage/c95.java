package defpackage;

import org.telegram.tgnet.TLRPC;
public final class c95 implements d95 {
    public final boolean[] a;
    public final w6d b;

    public c95(boolean[] zArr, w6d w6dVar) {
        this.a = zArr;
        this.b = w6dVar;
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
        w6d w6dVar = this.b;
        w6dVar.b.b(4, null, w6dVar.c);
    }

    public final void d(TLRPC.WidgetQueryType widgetQueryType) {
        boolean[] zArr = this.a;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        w6d w6dVar = this.b;
        b7d.x(w6dVar.a, w6dVar.b, w6dVar.c, widgetQueryType, w6dVar.d);
    }
}
