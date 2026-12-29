package defpackage;

import org.telegram.ui.LaunchActivity;
public final class e76 implements ubf {
    public final byte a;
    public final oea b;

    public e76(oea oeaVar, byte b) {
        this.a = b;
        this.b = oeaVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        oea oeaVar = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                String str2 = LaunchActivity.I1;
                if (oeaVar != null && "paid".equals(str)) {
                    oeaVar.run();
                    return;
                }
                return;
            default:
                if (oeaVar != null && "paid".equals(str)) {
                    oeaVar.run();
                    return;
                }
                return;
        }
    }
}
