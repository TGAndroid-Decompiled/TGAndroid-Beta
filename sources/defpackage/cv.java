package defpackage;

import org.telegram.ui.l;
public final class cv extends lsg {
    public final byte a;
    public final Object b;

    public cv(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a() {
        switch (this.a) {
            case 3:
                ((rma) this.b).S1 = true;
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
                l lVar = (l) obj;
                che cheVar = lVar.U0;
                if (cheVar == null || !cheVar.w()) {
                    return true;
                }
                lVar.U0.e(false);
                return false;
            case 1:
                z = ((pc5) obj).m;
                break;
            case 2:
                z = ((fd5) obj).d;
                break;
            default:
                return super.b();
        }
        return !z;
    }
}
