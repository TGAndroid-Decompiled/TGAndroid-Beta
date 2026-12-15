package defpackage;

import android.graphics.RectF;
import android.os.Bundle;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.UserInfoActivity;
public final class nc6 implements Runnable {
    public final byte a;
    public final ProfileActivity b;

    public nc6(ProfileActivity profileActivity, byte b) {
        this.a = b;
        this.b = profileActivity;
    }

    @Override
    public final void run() {
        v09 v09Var;
        byte b = this.a;
        ProfileActivity profileActivity = this.b;
        switch (b) {
            case 0:
                sy8 sy8Var = profileActivity.O;
                if (sy8Var != null) {
                    sy8Var.j1(14);
                    profileActivity.v3(false);
                    return;
                }
                return;
            case 1:
                sy8 sy8Var2 = profileActivity.O;
                if (sy8Var2 != null) {
                    sy8Var2.j1(14);
                    profileActivity.v3(false);
                    return;
                }
                return;
            case 2:
                bm.g3(new nc6(profileActivity, (byte) 0), 200L);
                return;
            case 3:
                bm.g3(new nc6(profileActivity, (byte) 1), 200L);
                return;
            case 4:
                RectF rectF = ProfileActivity.s7;
                profileActivity.v3(true);
                return;
            case 5:
                RectF rectF2 = ProfileActivity.s7;
                TLRPC.UserFull userFull = profileActivity.w2;
                if (userFull != null) {
                    bm.g(xa7.h0(userFull.note, false));
                    m41.b0(profileActivity).i(fi6.M0(2131743750, null)).j();
                    return;
                }
                return;
            case 6:
                RectF rectF3 = ProfileActivity.s7;
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", profileActivity.e1);
                bundle.putBoolean("focus_notes", true);
                profileActivity.presentFragment(new tw2(bundle, profileActivity.A0));
                return;
            case 7:
                RectF rectF4 = ProfileActivity.s7;
                profileActivity.o3(false);
                return;
            case 8:
                RectF rectF5 = ProfileActivity.s7;
                profileActivity.presentFragment(new UserInfoActivity());
                return;
            case 9:
                RectF rectF6 = ProfileActivity.s7;
                profileActivity.o3(true);
                return;
            case 10:
                RectF rectF7 = ProfileActivity.s7;
                profileActivity.presentFragment(new e28());
                return;
            case 11:
                RectF rectF8 = ProfileActivity.s7;
                profileActivity.presentFragment(new kj6());
                return;
            case 12:
                RectF rectF9 = ProfileActivity.s7;
                profileActivity.presentFragment(new ig1(null));
                return;
            case 13:
                RectF rectF10 = ProfileActivity.s7;
                profileActivity.presentFragment(new UserInfoActivity());
                return;
            case 14:
                RectF rectF11 = ProfileActivity.s7;
                profileActivity.presentFragment(new x8(3));
                return;
            case 15:
                RectF rectF12 = ProfileActivity.s7;
                ?? obj = new Object();
                obj.a = true;
                profileActivity.showAsSheet(new PrivacyControlActivity(11, false), obj);
                return;
            case 16:
                RectF rectF13 = ProfileActivity.s7;
                profileActivity.Z2(true);
                if (profileActivity.k2.isRunning()) {
                    profileActivity.k2.cancel();
                }
                profileActivity.z3(1.0f);
                return;
            case 17:
                RectF rectF14 = ProfileActivity.s7;
                profileActivity.E5.setVisibility(8);
                return;
            case 18:
                RectF rectF15 = ProfileActivity.s7;
                ij7 messagesController = profileActivity.getMessagesController();
                long a = profileActivity.a();
                messagesController.getClass();
                TLRPC.TL_users_getUsers tL_users_getUsers = new TLRPC.TL_users_getUsers();
                tL_users_getUsers.id.add(messagesController.o1(a));
                ConnectionsManager.getInstance(messagesController.currentAccount).sendRequest(tL_users_getUsers, new td7(messagesController, (byte) 3));
                return;
            case 19:
                RectF rectF16 = ProfileActivity.s7;
                profileActivity.k4(false, false);
                return;
            case 20:
                RectF rectF17 = ProfileActivity.s7;
                profileActivity.T1();
                return;
            case 21:
                RectF rectF18 = ProfileActivity.s7;
                sy8 sy8Var3 = profileActivity.O;
                if (sy8Var3 != null) {
                    sy8Var3.S1(true);
                    profileActivity.O.H1();
                    return;
                }
                return;
            case 22:
                RectF rectF19 = ProfileActivity.s7;
                if (!profileActivity.a.f0() && (v09Var = profileActivity.d) != null) {
                    v09Var.f();
                    return;
                }
                return;
            case 23:
                RectF rectF20 = ProfileActivity.s7;
                profileActivity.F1();
                return;
            case 24:
                RectF rectF21 = ProfileActivity.s7;
                profileActivity.k4(false, false);
                return;
            case 25:
                RectF rectF22 = ProfileActivity.s7;
                profileActivity.R2();
                return;
            case 26:
                RectF rectF23 = ProfileActivity.s7;
                profileActivity.getClass();
                Bundle bundle2 = new Bundle();
                bundle2.putLong("chat_id", profileActivity.f1);
                bundle2.putLong("user_id", profileActivity.e1);
                profileActivity.presentFragment(new s89(bundle2));
                return;
            case 27:
                RectF rectF24 = ProfileActivity.s7;
                profileActivity.getClass();
                profileActivity.presentFragment(new ig1(null));
                return;
            case 28:
                RectF rectF25 = ProfileActivity.s7;
                profileActivity.getSendMessagesHelper().q0(lga.b("/start", profileActivity.e1, null, null, null, false, null, null, null, true, 0, 0, null, false));
                return;
            default:
                sy8 sy8Var4 = profileActivity.O;
                if (sy8Var4 != null) {
                    sy8Var4.j1(14);
                    profileActivity.v3(false);
                    return;
                }
                return;
        }
    }
}
