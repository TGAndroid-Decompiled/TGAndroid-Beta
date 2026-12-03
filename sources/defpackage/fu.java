package defpackage;

import org.telegram.ui.o;
public final class fu extends l0e {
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
                ((yja) this.b).P1 = true;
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
                yrb yrbVar = oVar.R0;
                if (yrbVar == null || !yrbVar.w()) {
                    return true;
                }
                oVar.R0.e(false);
                return false;
            case 1:
                z = ((n85) obj).m;
                break;
            case 2:
                z = ((e95) obj).d;
                break;
            default:
                return super.b();
        }
        return !z;
    }
}
