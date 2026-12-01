package defpackage;

import org.telegram.ui.LaunchActivity;
public final class o36 implements vhc {
    public final byte a;
    public final n9a b;

    public o36(n9a n9aVar, byte b) {
        this.a = b;
        this.b = n9aVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        n9a n9aVar = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                String str2 = LaunchActivity.C1;
                if (n9aVar != null && "paid".equals(str)) {
                    n9aVar.run();
                    return;
                }
                return;
            default:
                if (n9aVar != null && "paid".equals(str)) {
                    n9aVar.run();
                    return;
                }
                return;
        }
    }
}
