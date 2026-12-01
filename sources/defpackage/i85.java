package defpackage;

import org.telegram.tgnet.TLRPC;
public final class i85 implements j85 {
    public final boolean[] a;
    public final v5d b;

    public i85(boolean[] zArr, v5d v5dVar) {
        this.a = zArr;
        this.b = v5dVar;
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
        v5d v5dVar = this.b;
        v5dVar.b.b(4, null, v5dVar.c);
    }

    public final void d(TLRPC.WidgetQueryType widgetQueryType) {
        boolean[] zArr = this.a;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        v5d v5dVar = this.b;
        a6d.x(v5dVar.a, v5dVar.b, v5dVar.c, widgetQueryType, v5dVar.d);
    }
}
