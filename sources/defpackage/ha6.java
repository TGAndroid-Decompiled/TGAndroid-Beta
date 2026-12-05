package defpackage;

import android.graphics.RectF;
import android.os.Bundle;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.UserInfoActivity;
public final class ha6 implements Runnable {
    public final byte a;
    public final ProfileActivity b;

    public ha6(ProfileActivity profileActivity, byte b) {
        this.a = b;
        this.b = profileActivity;
    }

    @Override
    public final void run() {
        my8 my8Var;
        byte b = this.a;
        ProfileActivity profileActivity = this.b;
        switch (b) {
            case 0:
                wx8 wx8Var = profileActivity.O;
                if (wx8Var != null) {
                    wx8Var.j1(14);
                    profileActivity.k3(false);
                    return;
                }
                return;
            case 1:
                wx8 wx8Var2 = profileActivity.O;
                if (wx8Var2 != null) {
                    wx8Var2.j1(14);
                    profileActivity.k3(false);
                    return;
                }
                return;
            case 2:
                pl.f3(new ha6(profileActivity, (byte) 0), 200L);
                return;
            case 3:
                pl.f3(new ha6(profileActivity, (byte) 1), 200L);
                return;
            case 4:
                RectF rectF = ProfileActivity.a7;
                profileActivity.k3(true);
                return;
            case 5:
                RectF rectF2 = ProfileActivity.a7;
                TLRPC.UserFull userFull = profileActivity.w2;
                if (userFull != null) {
                    pl.g(e97.h0(userFull.note, false));
                    c41.b0(profileActivity).i(ag6.M0(2131743788, null)).j();
                    return;
                }
                return;
            case 6:
                RectF rectF3 = ProfileActivity.a7;
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", profileActivity.e1);
                bundle.putBoolean("focus_notes", true);
                profileActivity.presentFragment(new yv2(bundle, profileActivity.A0));
                return;
            case 7:
                RectF rectF4 = ProfileActivity.a7;
                profileActivity.d3(false);
                return;
            case 8:
                RectF rectF5 = ProfileActivity.a7;
                profileActivity.presentFragment(new UserInfoActivity());
                return;
            case 9:
                RectF rectF6 = ProfileActivity.a7;
                profileActivity.d3(true);
                return;
            case 10:
                RectF rectF7 = ProfileActivity.a7;
                profileActivity.presentFragment(new b08());
                return;
            case 11:
                RectF rectF8 = ProfileActivity.a7;
                profileActivity.presentFragment(new fh6());
                return;
            case 12:
                RectF rectF9 = ProfileActivity.a7;
                profileActivity.presentFragment(new wf1(null));
                return;
            case 13:
                RectF rectF10 = ProfileActivity.a7;
                profileActivity.presentFragment(new UserInfoActivity());
                return;
            case 14:
                RectF rectF11 = ProfileActivity.a7;
                profileActivity.presentFragment(new v8(3));
                return;
            case 15:
                RectF rectF12 = ProfileActivity.a7;
                ?? obj = new Object();
                obj.a = true;
                profileActivity.showAsSheet(new PrivacyControlActivity(11, false), obj);
                return;
            case 16:
                RectF rectF13 = ProfileActivity.a7;
                profileActivity.O2(true);
                if (profileActivity.k2.isRunning()) {
                    profileActivity.k2.cancel();
                }
                profileActivity.o3(1.0f);
                return;
            case 17:
                RectF rectF14 = ProfileActivity.a7;
                profileActivity.E5.setVisibility(8);
                return;
            case 18:
                RectF rectF15 = ProfileActivity.a7;
                profileActivity.Z3(false, false);
                return;
            case 19:
                RectF rectF16 = ProfileActivity.a7;
                profileActivity.N1();
                return;
            case 20:
                RectF rectF17 = ProfileActivity.a7;
                wx8 wx8Var3 = profileActivity.O;
                if (wx8Var3 != null) {
                    wx8Var3.S1(true);
                    profileActivity.O.H1();
                    return;
                }
                return;
            case 21:
                RectF rectF18 = ProfileActivity.a7;
                if (!profileActivity.a.e0() && (my8Var = profileActivity.d) != null) {
                    my8Var.f();
                    return;
                }
                return;
            case 22:
                RectF rectF19 = ProfileActivity.a7;
                profileActivity.z1();
                return;
            case 23:
                RectF rectF20 = ProfileActivity.a7;
                profileActivity.Z3(false, false);
                return;
            case 24:
                RectF rectF21 = ProfileActivity.a7;
                kh7 messagesController = profileActivity.getMessagesController();
                long a = profileActivity.a();
                messagesController.getClass();
                TLRPC.TL_users_getUsers tL_users_getUsers = new TLRPC.TL_users_getUsers();
                tL_users_getUsers.id.add(messagesController.o1(a));
                ConnectionsManager.getInstance(messagesController.currentAccount).sendRequest(tL_users_getUsers, new vb7(messagesController, (byte) 3));
                return;
            case 25:
                RectF rectF22 = ProfileActivity.a7;
                profileActivity.G2();
                return;
            case 26:
                RectF rectF23 = ProfileActivity.a7;
                profileActivity.getSendMessagesHelper().q0(iea.b("/start", profileActivity.e1, null, null, null, false, null, null, null, true, 0, 0, null, false));
                return;
            case 27:
                RectF rectF24 = ProfileActivity.a7;
                profileActivity.getClass();
                Bundle bundle2 = new Bundle();
                bundle2.putLong("chat_id", profileActivity.f1);
                bundle2.putLong("user_id", profileActivity.e1);
                profileActivity.presentFragment(new l69(bundle2));
                return;
            case 28:
                RectF rectF25 = ProfileActivity.a7;
                profileActivity.getClass();
                profileActivity.presentFragment(new wf1(null));
                return;
            default:
                wx8 wx8Var4 = profileActivity.O;
                if (wx8Var4 != null) {
                    wx8Var4.j1(14);
                    profileActivity.k3(false);
                    return;
                }
                return;
        }
    }
}
