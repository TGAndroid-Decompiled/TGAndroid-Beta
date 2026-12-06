package defpackage;

import android.graphics.RectF;
import android.os.Bundle;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.UserInfoActivity;
public final class ma6 implements Runnable {
    public final byte a;
    public final ProfileActivity b;

    public ma6(ProfileActivity profileActivity, byte b) {
        this.a = b;
        this.b = profileActivity;
    }

    @Override
    public final void run() {
        vy8 vy8Var;
        byte b = this.a;
        ProfileActivity profileActivity = this.b;
        switch (b) {
            case 0:
                vw8 vw8Var = profileActivity.O;
                if (vw8Var != null) {
                    vw8Var.j1(14);
                    profileActivity.u3(false);
                    return;
                }
                return;
            case 1:
                vw8 vw8Var2 = profileActivity.O;
                if (vw8Var2 != null) {
                    vw8Var2.j1(14);
                    profileActivity.u3(false);
                    return;
                }
                return;
            case 2:
                ul.f3(new ma6(profileActivity, (byte) 0), 200L);
                return;
            case 3:
                ul.f3(new ma6(profileActivity, (byte) 1), 200L);
                return;
            case 4:
                RectF rectF = ProfileActivity.s7;
                profileActivity.u3(true);
                return;
            case 5:
                RectF rectF2 = ProfileActivity.s7;
                TLRPC.UserFull userFull = profileActivity.w2;
                if (userFull != null) {
                    ul.g(k97.h0(userFull.note, false));
                    h41.b0(profileActivity).i(fg6.M0(2131743789, null)).j();
                    return;
                }
                return;
            case 6:
                RectF rectF3 = ProfileActivity.s7;
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", profileActivity.e1);
                bundle.putBoolean("focus_notes", true);
                profileActivity.presentFragment(new dw2(bundle, profileActivity.A0));
                return;
            case 7:
                RectF rectF4 = ProfileActivity.s7;
                profileActivity.n3(false);
                return;
            case 8:
                RectF rectF5 = ProfileActivity.s7;
                profileActivity.presentFragment(new UserInfoActivity());
                return;
            case 9:
                RectF rectF6 = ProfileActivity.s7;
                profileActivity.n3(true);
                return;
            case 10:
                RectF rectF7 = ProfileActivity.s7;
                profileActivity.presentFragment(new i08());
                return;
            case 11:
                RectF rectF8 = ProfileActivity.s7;
                profileActivity.presentFragment(new kh6());
                return;
            case 12:
                RectF rectF9 = ProfileActivity.s7;
                profileActivity.presentFragment(new cg1(null));
                return;
            case 13:
                RectF rectF10 = ProfileActivity.s7;
                profileActivity.presentFragment(new UserInfoActivity());
                return;
            case 14:
                RectF rectF11 = ProfileActivity.s7;
                profileActivity.presentFragment(new w8(3));
                return;
            case 15:
                RectF rectF12 = ProfileActivity.s7;
                ?? obj = new Object();
                obj.a = true;
                profileActivity.showAsSheet(new PrivacyControlActivity(11, false), obj);
                return;
            case 16:
                RectF rectF13 = ProfileActivity.s7;
                profileActivity.Y2(true);
                if (profileActivity.k2.isRunning()) {
                    profileActivity.k2.cancel();
                }
                profileActivity.y3(1.0f);
                return;
            case 17:
                RectF rectF14 = ProfileActivity.s7;
                profileActivity.E5.setVisibility(8);
                return;
            case 18:
                RectF rectF15 = ProfileActivity.s7;
                qh7 messagesController = profileActivity.getMessagesController();
                long a = profileActivity.a();
                messagesController.getClass();
                TLRPC.TL_users_getUsers tL_users_getUsers = new TLRPC.TL_users_getUsers();
                tL_users_getUsers.id.add(messagesController.o1(a));
                ConnectionsManager.getInstance(messagesController.currentAccount).sendRequest(tL_users_getUsers, new dc7(messagesController, (byte) 3));
                return;
            case 19:
                RectF rectF16 = ProfileActivity.s7;
                profileActivity.j4(false, false);
                return;
            case 20:
                RectF rectF17 = ProfileActivity.s7;
                profileActivity.S1();
                return;
            case 21:
                RectF rectF18 = ProfileActivity.s7;
                vw8 vw8Var3 = profileActivity.O;
                if (vw8Var3 != null) {
                    vw8Var3.S1(true);
                    profileActivity.O.H1();
                    return;
                }
                return;
            case 22:
                RectF rectF19 = ProfileActivity.s7;
                if (!profileActivity.a.e0() && (vy8Var = profileActivity.d) != null) {
                    vy8Var.f();
                    return;
                }
                return;
            case 23:
                RectF rectF20 = ProfileActivity.s7;
                profileActivity.E1();
                return;
            case 24:
                RectF rectF21 = ProfileActivity.s7;
                profileActivity.j4(false, false);
                return;
            case 25:
                RectF rectF22 = ProfileActivity.s7;
                profileActivity.Q2();
                return;
            case 26:
                RectF rectF23 = ProfileActivity.s7;
                profileActivity.getClass();
                Bundle bundle2 = new Bundle();
                bundle2.putLong("chat_id", profileActivity.f1);
                bundle2.putLong("user_id", profileActivity.e1);
                profileActivity.presentFragment(new u69(bundle2));
                return;
            case 27:
                RectF rectF24 = ProfileActivity.s7;
                profileActivity.getClass();
                profileActivity.presentFragment(new cg1(null));
                return;
            case 28:
                RectF rectF25 = ProfileActivity.s7;
                profileActivity.getSendMessagesHelper().q0(tea.b("/start", profileActivity.e1, null, null, null, false, null, null, null, true, 0, 0, null, false));
                return;
            default:
                vw8 vw8Var4 = profileActivity.O;
                if (vw8Var4 != null) {
                    vw8Var4.j1(14);
                    profileActivity.u3(false);
                    return;
                }
                return;
        }
    }
}
