package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ob5 implements pb5 {
    public final boolean[] a;
    public final abd b;

    public ob5(boolean[] zArr, abd abdVar) {
        this.a = zArr;
        this.b = abdVar;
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
        abd abdVar = this.b;
        abdVar.b.b(4, null, abdVar.c);
    }

    public final void d(TLRPC.WidgetQueryType widgetQueryType) {
        boolean[] zArr = this.a;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        abd abdVar = this.b;
        ebd.x(abdVar.a, abdVar.b, abdVar.c, widgetQueryType, abdVar.d);
    }
}
