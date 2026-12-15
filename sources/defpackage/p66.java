package defpackage;

import org.telegram.ui.LaunchActivity;
public final class p66 implements qmc {
    public final byte a;
    public final mda b;

    public p66(mda mdaVar, byte b) {
        this.a = b;
        this.b = mdaVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        mda mdaVar = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                String str2 = LaunchActivity.D1;
                if (mdaVar != null && "paid".equals(str)) {
                    mdaVar.run();
                    return;
                }
                return;
            default:
                if (mdaVar != null && "paid".equals(str)) {
                    mdaVar.run();
                    return;
                }
                return;
        }
    }
}
