package defpackage;

import org.telegram.ui.o;
public final class sv extends lie {
    public final byte a;
    public final Object b;

    public sv(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a() {
        switch (this.a) {
            case 3:
                ((jxa) this.b).S1 = true;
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
                m6c m6cVar = oVar.U0;
                if (m6cVar == null || !m6cVar.w()) {
                    return true;
                }
                oVar.U0.e(false);
                return false;
            case 1:
                z = ((bh5) obj).m;
                break;
            case 2:
                z = ((sh5) obj).d;
                break;
            default:
                return super.b();
        }
        return !z;
    }
}
