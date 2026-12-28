package defpackage;

import org.telegram.ui.LaunchActivity;
public final class b76 implements d8f {
    public final byte a;
    public final uca b;

    public b76(uca ucaVar, byte b) {
        this.a = b;
        this.b = ucaVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        uca ucaVar = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                String str2 = LaunchActivity.I1;
                if (ucaVar != null && "paid".equals(str)) {
                    ucaVar.run();
                    return;
                }
                return;
            default:
                if (ucaVar != null && "paid".equals(str)) {
                    ucaVar.run();
                    return;
                }
                return;
        }
    }
}
