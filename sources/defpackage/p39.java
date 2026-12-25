package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tlgen.TLMethod_account_updateBirthday;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PrivacyControlActivity;
public final class p39 implements cxc {
    public final byte a;
    public final r39 b;

    public p39(r39 r39Var, byte b) {
        this.a = b;
        this.b = r39Var;
    }

    @Override
    public final void a(Object obj) {
        TL_account.TL_birthday tL_birthday;
        int i;
        int i2;
        byte b = this.a;
        r39 r39Var = this.b;
        switch (b) {
            case 0:
                PrivacyControlActivity privacyControlActivity = r39Var.d;
                privacyControlActivity.Q = ((Integer) obj).intValue();
                cn.Y3(privacyControlActivity.o0, privacyControlActivity.c);
                privacyControlActivity.W0();
                return;
            default:
                TL_account.TL_birthday tL_birthday2 = (TL_account.TL_birthday) obj;
                TLMethod_account_updateBirthday tLMethod_account_updateBirthday = new TLMethod_account_updateBirthday();
                tLMethod_account_updateBirthday.birthday = tL_birthday2;
                PrivacyControlActivity privacyControlActivity2 = r39Var.d;
                TLRPC.UserFull c2 = privacyControlActivity2.getMessagesController().c2(privacyControlActivity2.getUserConfig().e());
                if (c2 != null) {
                    tL_birthday = c2.birthday;
                    c2.flags2 |= 32;
                    c2.birthday = tL_birthday2;
                    privacyControlActivity2.getMessagesStorage().p2(c2, false);
                } else {
                    tL_birthday = null;
                }
                privacyControlActivity2.getMessagesController().n2();
                privacyControlActivity2.getConnectionsManager().sendRequest(tLMethod_account_updateBirthday, new q39(r39Var, c2, tL_birthday, (byte) 0), 1024);
                i = ((e) privacyControlActivity2).currentAccount;
                cq7.w1(i).B4(0L, "BIRTHDAY_SETUP");
                i2 = ((e) privacyControlActivity2).currentAccount;
                v28.f(i2).k(319, new Object[0]);
                privacyControlActivity2.Y0(true);
                return;
        }
    }
}
