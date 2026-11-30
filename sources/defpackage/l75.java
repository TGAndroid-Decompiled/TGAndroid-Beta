package defpackage;

import org.telegram.tgnet.TLRPC;
public final class l75 implements m75 {
    public final boolean[] a;
    public final v4d b;

    public l75(boolean[] zArr, v4d v4dVar) {
        this.a = zArr;
        this.b = v4dVar;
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
        v4d v4dVar = this.b;
        v4dVar.b.b(4, null, v4dVar.c);
    }

    public final void d(TLRPC.WidgetQueryType widgetQueryType) {
        boolean[] zArr = this.a;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        v4d v4dVar = this.b;
        z4d.x(v4dVar.a, v4dVar.b, v4dVar.c, widgetQueryType, v4dVar.d);
    }
}
