package defpackage;

import org.telegram.ui.l;
public final class cv extends fwg {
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
                ((noa) this.b).S1 = true;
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
                yje yjeVar = lVar.U0;
                if (yjeVar == null || !yjeVar.w()) {
                    return true;
                }
                lVar.U0.e(false);
                return false;
            case 1:
                z = ((rc5) obj).m;
                break;
            case 2:
                z = ((hd5) obj).d;
                break;
            default:
                return super.b();
        }
        return !z;
    }
}
