package defpackage;

import org.telegram.ui.LaunchActivity;
public final class hd6 implements qhe {
    public final byte a;
    public final wma b;

    public hd6(wma wmaVar, byte b) {
        this.a = b;
        this.b = wmaVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        wma wmaVar = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                String str2 = LaunchActivity.I1;
                if (wmaVar != null && "paid".equals(str)) {
                    wmaVar.run();
                    return;
                }
                return;
            default:
                if (wmaVar != null && "paid".equals(str)) {
                    wmaVar.run();
                    return;
                }
                return;
        }
    }
}
