package defpackage;

import org.telegram.ui.o;
public final class st extends lzd {
    public final byte a;
    public final Object b;

    public st(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a() {
        switch (this.a) {
            case 3:
                ((ija) this.b).P1 = true;
                return;
            default:
                return;
        }
    }

    @Override
    public final boolean b() {
        boolean z;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                o oVar = (o) obj;
                erb erbVar = oVar.R0;
                if (erbVar == null || !erbVar.w()) {
                    return true;
                }
                oVar.R0.e(false);
                return false;
            case 1:
                z = ((u75) obj).m;
                break;
            case 2:
                z = ((l85) obj).d;
                break;
            default:
                return super.b();
        }
        return !z;
    }
}
