package defpackage;

import org.telegram.tgnet.TLRPC;
public final class s95 implements t95 {
    public final boolean[] a;
    public final v8d b;

    public s95(boolean[] zArr, v8d v8dVar) {
        this.a = zArr;
        this.b = v8dVar;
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
        v8d v8dVar = this.b;
        v8dVar.b.b(4, null, v8dVar.c);
    }

    public final void d(TLRPC.WidgetQueryType widgetQueryType) {
        boolean[] zArr = this.a;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        v8d v8dVar = this.b;
        z8d.x(v8dVar.a, v8dVar.b, v8dVar.c, widgetQueryType, v8dVar.d);
    }
}
