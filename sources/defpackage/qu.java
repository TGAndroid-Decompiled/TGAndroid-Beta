package defpackage;

import org.telegram.ui.o;
public final class qu extends z7e {
    public final byte a;
    public final Object b;

    public qu(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a() {
        switch (this.a) {
            case 3:
                ((tpa) this.b).P1 = true;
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
                qyb qybVar = oVar.R0;
                if (qybVar == null || !qybVar.w()) {
                    return true;
                }
                oVar.R0.e(false);
                return false;
            case 1:
                z = ((lb5) obj).m;
                break;
            case 2:
                z = ((cc5) obj).d;
                break;
            default:
                return super.b();
        }
        return !z;
    }
}
