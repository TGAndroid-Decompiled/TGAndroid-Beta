package defpackage;

import org.telegram.ui.LaunchActivity;
public final class c76 implements cqc {
    public final byte a;
    public final ofa b;

    public c76(ofa ofaVar, byte b) {
        this.a = b;
        this.b = ofaVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        ofa ofaVar = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                String str2 = LaunchActivity.G1;
                if (ofaVar != null && "paid".equals(str)) {
                    ofaVar.run();
                    return;
                }
                return;
            default:
                if (ofaVar != null && "paid".equals(str)) {
                    ofaVar.run();
                    return;
                }
                return;
        }
    }
}
