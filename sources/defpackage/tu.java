package defpackage;

import org.telegram.ui.o;
public final class tu extends wwd {
    public final byte a;
    public final Object b;

    public tu(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void w() {
        switch (this.a) {
            case 3:
                ((dha) this.b).T1 = true;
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
                cpb cpbVar = oVar.R0;
                if (cpbVar == null || !cpbVar.w()) {
                    return true;
                }
                oVar.R0.e(false);
                return false;
            case 1:
                z = ((o65) obj).m;
                break;
            case 2:
                z = ((f75) obj).d;
                break;
            default:
                return super.x();
        }
        return !z;
    }
}
