package defpackage;

import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PrivacyControlActivity;
public final class l49 implements qhe {
    public final byte a;
    public final m49 b;

    public l49(m49 m49Var, byte b) {
        this.a = b;
        this.b = m49Var;
    }

    @Override
    public final void a(Object obj) {
        TL_account.TL_birthday tL_birthday;
        int i;
        int i2;
        byte b = this.a;
        m49 m49Var = this.b;
        switch (b) {
            case 0:
                PrivacyControlActivity privacyControlActivity = m49Var.d;
                privacyControlActivity.Q = ((Integer) obj).intValue();
                an.Z3(privacyControlActivity.o0, privacyControlActivity.c);
                privacyControlActivity.W0();
                return;
            default:
                TL_account.TL_birthday tL_birthday2 = (TL_account.TL_birthday) obj;
                ?? tLMethod = new TLMethod();
                tLMethod.birthday = tL_birthday2;
                PrivacyControlActivity privacyControlActivity2 = m49Var.d;
                TLRPC.UserFull c2 = privacyControlActivity2.getMessagesController().c2(privacyControlActivity2.getUserConfig().e());
                if (c2 != null) {
                    tL_birthday = c2.birthday;
                    c2.flags2 |= 32;
                    c2.birthday = tL_birthday2;
                    privacyControlActivity2.getMessagesStorage().q2(c2, false);
                } else {
                    tL_birthday = null;
                }
                privacyControlActivity2.getMessagesController().n2();
                privacyControlActivity2.getConnectionsManager().sendRequest(tLMethod, new ui8(m49Var, c2, tL_birthday, (byte) 3), 1024);
                i = ((e) privacyControlActivity2).currentAccount;
                kq7.w1(i).C4(0L, "BIRTHDAY_SETUP");
                i2 = ((e) privacyControlActivity2).currentAccount;
                e38.f(i2).k(319, new Object[0]);
                privacyControlActivity2.Y0(true);
                return;
        }
    }
}
