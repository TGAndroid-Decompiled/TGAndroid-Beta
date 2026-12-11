package defpackage;

import org.telegram.ui.o;
public final class pu extends s2e {
    public final byte a;
    public final Object b;

    public pu(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a() {
        switch (this.a) {
            case 3:
                ((gma) this.b).P1 = true;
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
                lub lubVar = oVar.R0;
                if (lubVar == null || !lubVar.w()) {
                    return true;
                }
                oVar.R0.e(false);
                return false;
            case 1:
                z = ((ha5) obj).m;
                break;
            case 2:
                z = ((ya5) obj).d;
                break;
            default:
                return super.b();
        }
        return !z;
    }
}
