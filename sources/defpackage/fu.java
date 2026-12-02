package defpackage;

import org.telegram.ui.o;
public final class fu extends m0e {
    public final byte a;
    public final Object b;

    public fu(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a() {
        switch (this.a) {
            case 3:
                ((zja) this.b).P1 = true;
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
                zrb zrbVar = oVar.R0;
                if (zrbVar == null || !zrbVar.w()) {
                    return true;
                }
                oVar.R0.e(false);
                return false;
            case 1:
                z = ((o85) obj).m;
                break;
            case 2:
                z = ((f95) obj).d;
                break;
            default:
                return super.b();
        }
        return !z;
    }
}
