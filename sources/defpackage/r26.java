package defpackage;

import org.telegram.ui.LaunchActivity;
public final class r26 implements ngc {
    public final byte a;
    public final j8a b;

    public r26(j8a j8aVar, byte b) {
        this.a = b;
        this.b = j8aVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        j8a j8aVar = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                String str2 = LaunchActivity.C1;
                if (j8aVar != null && "paid".equals(str)) {
                    j8aVar.run();
                    return;
                }
                return;
            default:
                if (j8aVar != null && "paid".equals(str)) {
                    j8aVar.run();
                    return;
                }
                return;
        }
    }
}
