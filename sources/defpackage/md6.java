package defpackage;

import org.telegram.ui.LaunchActivity;
public final class md6 implements cxc {
    public final byte a;
    public final ema b;

    public md6(ema emaVar, byte b) {
        this.a = b;
        this.b = emaVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        ema emaVar = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                String str2 = LaunchActivity.I1;
                if (emaVar != null && "paid".equals(str)) {
                    emaVar.run();
                    return;
                }
                return;
            default:
                if (emaVar != null && "paid".equals(str)) {
                    emaVar.run();
                    return;
                }
                return;
        }
    }
}
