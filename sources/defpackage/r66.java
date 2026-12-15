package defpackage;

import org.telegram.ui.LaunchActivity;
public final class r66 implements xmc {
    public final byte a;
    public final pda b;

    public r66(pda pdaVar, byte b) {
        this.a = b;
        this.b = pdaVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        pda pdaVar = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                String str2 = LaunchActivity.D1;
                if (pdaVar != null && "paid".equals(str)) {
                    pdaVar.run();
                    return;
                }
                return;
            default:
                if (pdaVar != null && "paid".equals(str)) {
                    pdaVar.run();
                    return;
                }
                return;
        }
    }
}
