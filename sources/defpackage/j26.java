package defpackage;

import org.telegram.ui.LaunchActivity;
public final class j26 implements rfc {
    public final byte a;
    public final j7a b;

    public j26(j7a j7aVar, byte b) {
        this.a = b;
        this.b = j7aVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        j7a j7aVar = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                String str2 = LaunchActivity.C1;
                if (j7aVar != null && "paid".equals(str)) {
                    j7aVar.run();
                    return;
                }
                return;
            default:
                if (j7aVar != null && "paid".equals(str)) {
                    j7aVar.run();
                    return;
                }
                return;
        }
    }
}
