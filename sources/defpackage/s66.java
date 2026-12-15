package defpackage;

import org.telegram.ui.LaunchActivity;
public final class s66 implements zmc {
    public final byte a;
    public final qda b;

    public s66(qda qdaVar, byte b) {
        this.a = b;
        this.b = qdaVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        qda qdaVar = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                String str2 = LaunchActivity.D1;
                if (qdaVar != null && "paid".equals(str)) {
                    qdaVar.run();
                    return;
                }
                return;
            default:
                if (qdaVar != null && "paid".equals(str)) {
                    qdaVar.run();
                    return;
                }
                return;
        }
    }
}
