package defpackage;

import org.telegram.ui.LaunchActivity;
public final class t56 implements xkc {
    public final byte a;
    public final ica b;

    public t56(ica icaVar, byte b) {
        this.a = b;
        this.b = icaVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        ica icaVar = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                String str2 = LaunchActivity.D1;
                if (icaVar != null && "paid".equals(str)) {
                    icaVar.run();
                    return;
                }
                return;
            default:
                if (icaVar != null && "paid".equals(str)) {
                    icaVar.run();
                    return;
                }
                return;
        }
    }
}
