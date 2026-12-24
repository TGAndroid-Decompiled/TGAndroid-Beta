package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ac5 implements bc5 {
    public final boolean[] a;
    public final ved b;

    public ac5(boolean[] zArr, ved vedVar) {
        this.a = zArr;
        this.b = vedVar;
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
        ved vedVar = this.b;
        vedVar.b.b(4, null, vedVar.c);
    }

    public final void d(TLRPC.WidgetQueryType widgetQueryType) {
        boolean[] zArr = this.a;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        ved vedVar = this.b;
        zed.x(vedVar.a, vedVar.b, vedVar.c, widgetQueryType, vedVar.d);
    }
}
