package defpackage;

import android.graphics.RectF;
import android.os.Bundle;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.UserInfoActivity;
public final class c96 implements Runnable {
    public final byte a;
    public final ProfileActivity b;

    public c96(ProfileActivity profileActivity, byte b) {
        this.a = b;
        this.b = profileActivity;
    }

    @Override
    public final void run() {
        ow8 ow8Var;
        byte b = this.a;
        ProfileActivity profileActivity = this.b;
        switch (b) {
            case 0:
                yv8 yv8Var = profileActivity.O;
                if (yv8Var != null) {
                    yv8Var.f1(14);
                    profileActivity.j3(false);
                    return;
                }
                return;
            case 1:
                yv8 yv8Var2 = profileActivity.O;
                if (yv8Var2 != null) {
                    yv8Var2.f1(14);
                    profileActivity.j3(false);
                    return;
                }
                return;
            case 2:
                gl.e3(new c96(profileActivity, (byte) 0), 200L);
                return;
            case 3:
                gl.e3(new c96(profileActivity, (byte) 1), 200L);
                return;
            case 4:
                RectF rectF = ProfileActivity.Z6;
                TLRPC.UserFull userFull = profileActivity.w2;
                if (userFull != null) {
                    gl.g(a87.h0(userFull.note, false));
                    p31.b0(profileActivity).i(ve6.M0(2131743839, null)).j();
                    return;
                }
                return;
            case 5:
                RectF rectF2 = ProfileActivity.Z6;
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", profileActivity.e1);
                bundle.putBoolean("focus_notes", true);
                profileActivity.presentFragment(new fv2(bundle, profileActivity.A0));
                return;
            case 6:
                RectF rectF3 = ProfileActivity.Z6;
                profileActivity.c3(false);
                return;
            case 7:
                RectF rectF4 = ProfileActivity.Z6;
                profileActivity.presentFragment(new UserInfoActivity());
                return;
            case 8:
                RectF rectF5 = ProfileActivity.Z6;
                profileActivity.c3(true);
                return;
            case 9:
                RectF rectF6 = ProfileActivity.Z6;
                profileActivity.presentFragment(new cy7());
                return;
            case 10:
                RectF rectF7 = ProfileActivity.Z6;
                profileActivity.presentFragment(new ag6());
                return;
            case 11:
                RectF rectF8 = ProfileActivity.Z6;
                profileActivity.presentFragment(new jf1(null));
                return;
            case 12:
                RectF rectF9 = ProfileActivity.Z6;
                profileActivity.presentFragment(new UserInfoActivity());
                return;
            case 13:
                RectF rectF10 = ProfileActivity.Z6;
                profileActivity.presentFragment(new u8(3));
                return;
            case 14:
                RectF rectF11 = ProfileActivity.Z6;
                ?? obj = new Object();
                obj.a = true;
                profileActivity.showAsSheet(new PrivacyControlActivity(11, false), obj);
                return;
            case 15:
                RectF rectF12 = ProfileActivity.Z6;
                profileActivity.N2(true);
                if (profileActivity.k2.isRunning()) {
                    profileActivity.k2.cancel();
                }
                profileActivity.n3(1.0f);
                return;
            case 16:
                RectF rectF13 = ProfileActivity.Z6;
                profileActivity.E5.setVisibility(8);
                return;
            case 17:
                RectF rectF14 = ProfileActivity.Z6;
                profileActivity.Y3(false, false);
                return;
            case 18:
                RectF rectF15 = ProfileActivity.Z6;
                profileActivity.M1();
                return;
            case 19:
                RectF rectF16 = ProfileActivity.Z6;
                yv8 yv8Var3 = profileActivity.O;
                if (yv8Var3 != null) {
                    yv8Var3.N1(true);
                    profileActivity.O.C1();
                    return;
                }
                return;
            case 20:
                RectF rectF17 = ProfileActivity.Z6;
                if (!profileActivity.a.e0() && (ow8Var = profileActivity.d) != null) {
                    ow8Var.f();
                    return;
                }
                return;
            case 21:
                RectF rectF18 = ProfileActivity.Z6;
                profileActivity.y1();
                return;
            case 22:
                RectF rectF19 = ProfileActivity.Z6;
                profileActivity.Y3(false, false);
                return;
            case 23:
                RectF rectF20 = ProfileActivity.Z6;
                fg7 messagesController = profileActivity.getMessagesController();
                long a = profileActivity.a();
                messagesController.getClass();
                TLRPC.TL_users_getUsers tL_users_getUsers = new TLRPC.TL_users_getUsers();
                tL_users_getUsers.id.add(messagesController.o1(a));
                ConnectionsManager.getInstance(messagesController.currentAccount).sendRequest(tL_users_getUsers, new ra7(messagesController, (byte) 3));
                return;
            case 24:
                RectF rectF21 = ProfileActivity.Z6;
                profileActivity.F2();
                return;
            case 25:
                RectF rectF22 = ProfileActivity.Z6;
                profileActivity.getSendMessagesHelper().q0(lca.b("/start", profileActivity.e1, null, null, null, false, null, null, null, true, 0, 0, null, false));
                return;
            case 26:
                RectF rectF23 = ProfileActivity.Z6;
                profileActivity.getClass();
                Bundle bundle2 = new Bundle();
                bundle2.putLong("chat_id", profileActivity.f1);
                bundle2.putLong("user_id", profileActivity.e1);
                profileActivity.presentFragment(new j49(bundle2));
                return;
            case 27:
                RectF rectF24 = ProfileActivity.Z6;
                profileActivity.getClass();
                profileActivity.presentFragment(new jf1(null));
                return;
            case 28:
                profileActivity.j3(true);
                return;
            default:
                profileActivity.j3(true);
                return;
        }
    }
}
