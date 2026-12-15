package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PrivacyControlActivity;
public final class hw8 implements zmc {
    public final byte a;
    public final jw8 b;

    public hw8(jw8 jw8Var, byte b) {
        this.a = b;
        this.b = jw8Var;
    }

    @Override
    public final void a(Object obj) {
        TL_account.TL_birthday tL_birthday;
        int i;
        int i2;
        byte b = this.a;
        jw8 jw8Var = this.b;
        switch (b) {
            case 0:
                PrivacyControlActivity privacyControlActivity = jw8Var.d;
                privacyControlActivity.N = ((Integer) obj).intValue();
                bm.X3(privacyControlActivity.l0, privacyControlActivity.c);
                privacyControlActivity.P0();
                return;
            default:
                TL_account.TL_birthday tL_birthday2 = (TL_account.TL_birthday) obj;
                TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                updatebirthday.flags |= 1;
                updatebirthday.birthday = tL_birthday2;
                PrivacyControlActivity privacyControlActivity2 = jw8Var.d;
                TLRPC.UserFull Y1 = privacyControlActivity2.getMessagesController().Y1(privacyControlActivity2.getUserConfig().e());
                if (Y1 != null) {
                    tL_birthday = Y1.birthday;
                    Y1.flags2 |= 32;
                    Y1.birthday = tL_birthday2;
                    privacyControlActivity2.getMessagesStorage().p2(Y1, false);
                } else {
                    tL_birthday = null;
                }
                privacyControlActivity2.getMessagesController().j2();
                privacyControlActivity2.getConnectionsManager().sendRequest(updatebirthday, new iw8(jw8Var, Y1, tL_birthday, (byte) 0), 1024);
                i = ((e) privacyControlActivity2).currentAccount;
                mj7.s1(i).w4(0L, "BIRTHDAY_SETUP");
                i2 = ((e) privacyControlActivity2).currentAccount;
                sv7.f(i2).k(315, new Object[0]);
                privacyControlActivity2.R0(true);
                return;
        }
    }
}
