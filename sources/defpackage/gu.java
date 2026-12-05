package defpackage;

import org.telegram.ui.o;
public final class gu extends b2e {
    public final byte a;
    public final Object b;

    public gu(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a() {
        switch (this.a) {
            case 3:
                ((fla) this.b).P1 = true;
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
                mtb mtbVar = oVar.R0;
                if (mtbVar == null || !mtbVar.w()) {
                    return true;
                }
                oVar.R0.e(false);
                return false;
            case 1:
                z = ((x85) obj).m;
                break;
            case 2:
                z = ((o95) obj).d;
                break;
            default:
                return super.b();
        }
        return !z;
    }
}
