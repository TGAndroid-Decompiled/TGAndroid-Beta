package defpackage;

import org.telegram.ui.LaunchActivity;
public final class t46 implements fkc {
    public final byte a;
    public final kba b;

    public t46(kba kbaVar, byte b) {
        this.a = b;
        this.b = kbaVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        kba kbaVar = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                String str2 = LaunchActivity.C1;
                if (kbaVar != null && "paid".equals(str)) {
                    kbaVar.run();
                    return;
                }
                return;
            default:
                if (kbaVar != null && "paid".equals(str)) {
                    kbaVar.run();
                    return;
                }
                return;
        }
    }
}
