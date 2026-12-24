package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tlgen.TLMethod_account_updateBirthday;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PrivacyControlActivity;
public final class q49 implements kyc {
    public final byte a;
    public final r49 b;

    public q49(r49 r49Var, byte b) {
        this.a = b;
        this.b = r49Var;
    }

    @Override
    public final void a(Object obj) {
        TL_account.TL_birthday tL_birthday;
        int i;
        int i2;
        byte b = this.a;
        r49 r49Var = this.b;
        switch (b) {
            case 0:
                PrivacyControlActivity privacyControlActivity = r49Var.d;
                privacyControlActivity.Q = ((Integer) obj).intValue();
                cn.Y3(privacyControlActivity.o0, privacyControlActivity.c);
                privacyControlActivity.W0();
                return;
            default:
                TL_account.TL_birthday tL_birthday2 = (TL_account.TL_birthday) obj;
                TLMethod_account_updateBirthday tLMethod_account_updateBirthday = new TLMethod_account_updateBirthday();
                tLMethod_account_updateBirthday.birthday = tL_birthday2;
                PrivacyControlActivity privacyControlActivity2 = r49Var.d;
                TLRPC.UserFull b2 = privacyControlActivity2.getMessagesController().b2(privacyControlActivity2.getUserConfig().e());
                if (b2 != null) {
                    tL_birthday = b2.birthday;
                    b2.flags2 |= 32;
                    b2.birthday = tL_birthday2;
                    privacyControlActivity2.getMessagesStorage().p2(b2, false);
                } else {
                    tL_birthday = null;
                }
                privacyControlActivity2.getMessagesController().m2();
                privacyControlActivity2.getConnectionsManager().sendRequest(tLMethod_account_updateBirthday, new zi8(r49Var, b2, tL_birthday, (byte) 3), 1024);
                i = ((e) privacyControlActivity2).currentAccount;
                pq7.v1(i).A4(0L, "BIRTHDAY_SETUP");
                i2 = ((e) privacyControlActivity2).currentAccount;
                j38.f(i2).k(319, new Object[0]);
                privacyControlActivity2.Y0(true);
                return;
        }
    }
}
