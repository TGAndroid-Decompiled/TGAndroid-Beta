package defpackage;

import org.telegram.tgnet.TLRPC;
public final class jg5 implements kg5 {
    public final boolean[] a;
    public final vld b;

    public jg5(boolean[] zArr, vld vldVar) {
        this.a = zArr;
        this.b = vldVar;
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
        vld vldVar = this.b;
        vldVar.b.b(4, null, vldVar.c);
    }

    public final void d(TLRPC.WidgetQueryType widgetQueryType) {
        boolean[] zArr = this.a;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        vld vldVar = this.b;
        amd.x(vldVar.a, vldVar.b, vldVar.c, widgetQueryType, vldVar.d);
    }
}
