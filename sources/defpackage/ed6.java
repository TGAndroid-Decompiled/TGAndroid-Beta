package defpackage;

import org.telegram.ui.LaunchActivity;
public final class ed6 implements kyc {
    public final byte a;
    public final ena b;

    public ed6(ena enaVar, byte b) {
        this.a = b;
        this.b = enaVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        ena enaVar = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                String str2 = LaunchActivity.J1;
                if (enaVar != null && "paid".equals(str)) {
                    enaVar.run();
                    return;
                }
                return;
            default:
                if (enaVar != null && "paid".equals(str)) {
                    enaVar.run();
                    return;
                }
                return;
        }
    }
}
