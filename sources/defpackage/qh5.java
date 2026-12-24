package defpackage;

import org.telegram.tgnet.TLRPC;
public final class qh5 implements rh5 {
    public final boolean[] a;
    public final jod b;

    public qh5(boolean[] zArr, jod jodVar) {
        this.a = zArr;
        this.b = jodVar;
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
        jod jodVar = this.b;
        jodVar.b.b(4, null, jodVar.c);
    }

    public final void d(TLRPC.WidgetQueryType widgetQueryType) {
        boolean[] zArr = this.a;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        jod jodVar = this.b;
        ood.x(jodVar.a, jodVar.b, jodVar.c, widgetQueryType, jodVar.d);
    }
}
