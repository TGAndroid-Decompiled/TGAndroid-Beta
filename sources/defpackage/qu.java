package defpackage;

import org.telegram.ui.o;
public final class qu extends z2e {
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
                ((nma) this.b).P1 = true;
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
                pub pubVar = oVar.R0;
                if (pubVar == null || !pubVar.w()) {
                    return true;
                }
                oVar.R0.e(false);
                return false;
            case 1:
                z = ((ia5) obj).m;
                break;
            case 2:
                z = ((za5) obj).d;
                break;
            default:
                return super.b();
        }
        return !z;
    }
}
