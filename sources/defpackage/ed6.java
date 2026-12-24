package defpackage;

import android.graphics.RectF;
import android.os.Bundle;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_users_getUsers;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.UserInfoActivity;
public final class ed6 implements Runnable {
    public final byte a;
    public final ProfileActivity b;

    public ed6(ProfileActivity profileActivity, byte b) {
        this.a = b;
        this.b = profileActivity;
    }

    @Override
    public final void run() {
        n29 n29Var;
        byte b = this.a;
        ProfileActivity profileActivity = this.b;
        switch (b) {
            case 0:
                o09 o09Var = profileActivity.O;
                if (o09Var != null) {
                    o09Var.l1(14);
                    profileActivity.x3(false);
                    return;
                }
                return;
            case 1:
                o09 o09Var2 = profileActivity.O;
                if (o09Var2 != null) {
                    o09Var2.l1(14);
                    profileActivity.x3(false);
                    return;
                }
                return;
            case 2:
                bm.h3(new ed6(profileActivity, (byte) 0), 200L);
                return;
            case 3:
                bm.h3(new ed6(profileActivity, (byte) 1), 200L);
                return;
            case 4:
                RectF rectF = ProfileActivity.g7;
                profileActivity.x3(true);
                return;
            case 5:
                RectF rectF2 = ProfileActivity.g7;
                TLRPC.UserFull userFull = profileActivity.w2;
                if (userFull != null) {
                    bm.g(fc7.i0(userFull.note, false));
                    j41.b0(profileActivity).i(wi6.M0(2131743671, null)).j();
                    return;
                }
                return;
            case 6:
                RectF rectF3 = ProfileActivity.g7;
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", profileActivity.e1);
                bundle.putBoolean("focus_notes", true);
                profileActivity.presentFragment(new qw2(bundle, profileActivity.A0));
                return;
            case 7:
                RectF rectF4 = ProfileActivity.g7;
                profileActivity.q3(false);
                return;
            case 8:
                RectF rectF5 = ProfileActivity.g7;
                profileActivity.presentFragment(new UserInfoActivity());
                return;
            case 9:
                RectF rectF6 = ProfileActivity.g7;
                profileActivity.q3(true);
                return;
            case 10:
                RectF rectF7 = ProfileActivity.g7;
                profileActivity.presentFragment(new y38());
                return;
            case 11:
                RectF rectF8 = ProfileActivity.g7;
                profileActivity.presentFragment(new bk6());
                return;
            case 12:
                RectF rectF9 = ProfileActivity.g7;
                profileActivity.presentFragment(new fg1(null));
                return;
            case 13:
                RectF rectF10 = ProfileActivity.g7;
                profileActivity.presentFragment(new UserInfoActivity());
                return;
            case 14:
                RectF rectF11 = ProfileActivity.g7;
                profileActivity.presentFragment(new x8(3));
                return;
            case 15:
                RectF rectF12 = ProfileActivity.g7;
                ?? obj = new Object();
                obj.a = true;
                profileActivity.showAsSheet(new PrivacyControlActivity(11, false), obj);
                return;
            case 16:
                RectF rectF13 = ProfileActivity.g7;
                profileActivity.b3(true);
                if (profileActivity.k2.isRunning()) {
                    profileActivity.k2.cancel();
                }
                profileActivity.B3(1.0f);
                return;
            case 17:
                RectF rectF14 = ProfileActivity.g7;
                profileActivity.F5.setVisibility(8);
                return;
            case 18:
                RectF rectF15 = ProfileActivity.g7;
                pk7 messagesController = profileActivity.getMessagesController();
                long a = profileActivity.a();
                messagesController.getClass();
                TLMethod_users_getUsers tLMethod_users_getUsers = new TLMethod_users_getUsers();
                tLMethod_users_getUsers.id.add(messagesController.q1(a));
                ConnectionsManager.getInstance(messagesController.currentAccount).sendRequest(tLMethod_users_getUsers, new ye7(messagesController, (byte) 3));
                return;
            case 19:
                RectF rectF16 = ProfileActivity.g7;
                profileActivity.m4(false, false);
                return;
            case 20:
                RectF rectF17 = ProfileActivity.g7;
                profileActivity.S1();
                return;
            case 21:
                RectF rectF18 = ProfileActivity.g7;
                o09 o09Var3 = profileActivity.O;
                if (o09Var3 != null) {
                    o09Var3.S1(true);
                    profileActivity.O.G1();
                    return;
                }
                return;
            case 22:
                RectF rectF19 = ProfileActivity.g7;
                if (!profileActivity.a.g0() && (n29Var = profileActivity.d) != null) {
                    n29Var.f();
                    return;
                }
                return;
            case 23:
                RectF rectF20 = ProfileActivity.g7;
                profileActivity.E1();
                return;
            case 24:
                RectF rectF21 = ProfileActivity.g7;
                profileActivity.m4(false, false);
                return;
            case 25:
                RectF rectF22 = ProfileActivity.g7;
                profileActivity.T2();
                return;
            case 26:
                RectF rectF23 = ProfileActivity.g7;
                profileActivity.getSendMessagesHelper().q0(nia.b("/start", profileActivity.e1, null, null, null, false, null, null, null, true, 0, 0, null, false));
                return;
            case 27:
                RectF rectF24 = ProfileActivity.g7;
                profileActivity.getClass();
                Bundle bundle2 = new Bundle();
                bundle2.putLong("chat_id", profileActivity.f1);
                bundle2.putLong("user_id", profileActivity.e1);
                profileActivity.presentFragment(new sa9(bundle2));
                return;
            case 28:
                RectF rectF25 = ProfileActivity.g7;
                profileActivity.getClass();
                profileActivity.presentFragment(new fg1(null));
                return;
            default:
                o09 o09Var4 = profileActivity.O;
                if (o09Var4 != null) {
                    o09Var4.l1(14);
                    profileActivity.x3(false);
                    return;
                }
                return;
        }
    }
}
