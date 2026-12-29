package defpackage;

import org.telegram.tgnet.TLMethod;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PrivacyControlActivity;
public final class rx8 implements ubf {
    public final byte a;
    public final sx8 b;

    public rx8(sx8 sx8Var, byte b) {
        this.a = b;
        this.b = sx8Var;
    }

    @Override
    public final void a(Object obj) {
        osb osbVar;
        int i;
        int i2;
        byte b = this.a;
        sx8 sx8Var = this.b;
        switch (b) {
            case 0:
                PrivacyControlActivity privacyControlActivity = sx8Var.d;
                privacyControlActivity.Q = ((Integer) obj).intValue();
                nm.Z3(privacyControlActivity.o0, privacyControlActivity.c);
                privacyControlActivity.W0();
                return;
            default:
                osb osbVar2 = (osb) obj;
                ?? tLMethod = new TLMethod();
                tLMethod.birthday = osbVar2;
                PrivacyControlActivity privacyControlActivity2 = sx8Var.d;
                l2d c2 = privacyControlActivity2.getMessagesController().c2(privacyControlActivity2.getUserConfig().e());
                if (c2 != null) {
                    osbVar = c2.birthday;
                    c2.flags2 |= 32;
                    c2.birthday = osbVar2;
                    privacyControlActivity2.getMessagesStorage().r2(c2, false);
                } else {
                    osbVar = null;
                }
                privacyControlActivity2.getMessagesController().n2();
                privacyControlActivity2.getConnectionsManager().sendRequest(tLMethod, new pc8(sx8Var, c2, osbVar, (byte) 3), 1024);
                i = ((e) privacyControlActivity2).currentAccount;
                mk7.w1(i).A4(0L, "BIRTHDAY_SETUP");
                i2 = ((e) privacyControlActivity2).currentAccount;
                ex7.f(i2).k(319, new Object[0]);
                privacyControlActivity2.Y0(true);
                return;
        }
    }
}
