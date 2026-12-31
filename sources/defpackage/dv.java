package defpackage;

import org.telegram.ui.l;
public final class dv extends e4h {
    public final byte a;
    public final Object b;

    public dv(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a() {
        switch (this.a) {
            case 3:
                ((bia) this.b).S1 = true;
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
                ate ateVar = lVar.U0;
                if (ateVar == null || !ateVar.w()) {
                    return true;
                }
                lVar.U0.e(false);
                return false;
            case 1:
                z = ((x95) obj).m;
                break;
            case 2:
                z = ((na5) obj).d;
                break;
            default:
                return super.b();
        }
        return !z;
    }
}
