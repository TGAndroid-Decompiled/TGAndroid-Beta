package defpackage;

import org.telegram.ui.o;
public final class tt extends fyd {
    public final byte a;
    public final Object b;

    public tt(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void w() {
        switch (this.a) {
            case 3:
                ((dia) this.b).T1 = true;
                return;
            default:
                return;
        }
    }

    @Override
    public final boolean x() {
        boolean z;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                o oVar = (o) obj;
                ypb ypbVar = oVar.R0;
                if (ypbVar == null || !ypbVar.w()) {
                    return true;
                }
                oVar.R0.e(false);
                return false;
            case 1:
                z = ((w65) obj).m;
                break;
            case 2:
                z = ((n75) obj).d;
                break;
            default:
                return super.x();
        }
        return !z;
    }
}
