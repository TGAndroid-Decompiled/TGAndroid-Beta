package defpackage;

import org.telegram.ui.LaunchActivity;
public final class j46 implements qic {
    public final byte a;
    public final caa b;

    public j46(caa caaVar, byte b) {
        this.a = b;
        this.b = caaVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        caa caaVar = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                String str2 = LaunchActivity.C1;
                if (caaVar != null && "paid".equals(str)) {
                    caaVar.run();
                    return;
                }
                return;
            default:
                if (caaVar != null && "paid".equals(str)) {
                    caaVar.run();
                    return;
                }
                return;
        }
    }
}
