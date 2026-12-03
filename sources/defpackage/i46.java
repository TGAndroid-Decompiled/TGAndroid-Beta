package defpackage;

import org.telegram.ui.LaunchActivity;
public final class i46 implements pic {
    public final byte a;
    public final baa b;

    public i46(baa baaVar, byte b) {
        this.a = b;
        this.b = baaVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        baa baaVar = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                String str2 = LaunchActivity.C1;
                if (baaVar != null && "paid".equals(str)) {
                    baaVar.run();
                    return;
                }
                return;
            default:
                if (baaVar != null && "paid".equals(str)) {
                    baaVar.run();
                    return;
                }
                return;
        }
    }
}
