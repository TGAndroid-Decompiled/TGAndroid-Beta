package defpackage;

import org.telegram.ui.LaunchActivity;
public final class o36 implements phc {
    public final byte a;
    public final j9a b;

    public o36(j9a j9aVar, byte b) {
        this.a = b;
        this.b = j9aVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        j9a j9aVar = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                String str2 = LaunchActivity.C1;
                if (j9aVar != null && "paid".equals(str)) {
                    j9aVar.run();
                    return;
                }
                return;
            default:
                if (j9aVar != null && "paid".equals(str)) {
                    j9aVar.run();
                    return;
                }
                return;
        }
    }
}
