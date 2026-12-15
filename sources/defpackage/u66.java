package defpackage;

import org.telegram.ui.LaunchActivity;
public final class u66 implements cnc {
    public final byte a;
    public final sda b;

    public u66(sda sdaVar, byte b) {
        this.a = b;
        this.b = sdaVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        sda sdaVar = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                String str2 = LaunchActivity.D1;
                if (sdaVar != null && "paid".equals(str)) {
                    sdaVar.run();
                    return;
                }
                return;
            default:
                if (sdaVar != null && "paid".equals(str)) {
                    sdaVar.run();
                    return;
                }
                return;
        }
    }
}
