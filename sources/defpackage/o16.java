package defpackage;

import org.telegram.ui.LaunchActivity;
public final class o16 implements gfc {
    public final byte a;
    public final c7a b;

    public o16(c7a c7aVar, byte b) {
        this.a = b;
        this.b = c7aVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        c7a c7aVar = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                String str2 = LaunchActivity.C1;
                if (c7aVar != null && "paid".equals(str)) {
                    c7aVar.run();
                    return;
                }
                return;
            default:
                if (c7aVar != null && "paid".equals(str)) {
                    c7aVar.run();
                    return;
                }
                return;
        }
    }
}
