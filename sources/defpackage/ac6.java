package defpackage;

import org.telegram.ui.LaunchActivity;
public final class ac6 implements yvc {
    public final byte a;
    public final nla b;

    public ac6(nla nlaVar, byte b) {
        this.a = b;
        this.b = nlaVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        nla nlaVar = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                String str2 = LaunchActivity.G1;
                if (nlaVar != null && "paid".equals(str)) {
                    nlaVar.run();
                    return;
                }
                return;
            default:
                if (nlaVar != null && "paid".equals(str)) {
                    nlaVar.run();
                    return;
                }
                return;
        }
    }
}
