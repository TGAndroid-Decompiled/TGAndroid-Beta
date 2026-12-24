package defpackage;

import android.graphics.RectF;
import android.os.Bundle;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_users_getUsers;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.UserInfoActivity;
public final class fj6 implements Runnable {
    public final byte a;
    public final ProfileActivity b;

    public fj6(ProfileActivity profileActivity, byte b) {
        this.a = b;
        this.b = profileActivity;
    }

    @Override
    public final void run() {
        e99 e99Var;
        byte b = this.a;
        ProfileActivity profileActivity = this.b;
        switch (b) {
            case 0:
                f79 f79Var = profileActivity.R;
                if (f79Var != null) {
                    f79Var.l1(14);
                    profileActivity.H3(false);
                    return;
                }
                return;
            case 1:
                f79 f79Var2 = profileActivity.R;
                if (f79Var2 != null) {
                    f79Var2.l1(14);
                    profileActivity.H3(false);
                    return;
                }
                return;
            case 2:
                cn.h3(new fj6(profileActivity, (byte) 0), 200L);
                return;
            case 3:
                cn.h3(new fj6(profileActivity, (byte) 1), 200L);
                return;
            case 4:
                RectF rectF = ProfileActivity.o7;
                profileActivity.H3(true);
                return;
            case 5:
                RectF rectF2 = ProfileActivity.o7;
                TLRPC.UserFull userFull = profileActivity.z2;
                if (userFull != null) {
                    cn.g(fi7.i0(userFull.note, false));
                    d61.b0(profileActivity).i(xo6.M0(2131743640, null)).j();
                    return;
                }
                return;
            case 6:
                RectF rectF3 = ProfileActivity.o7;
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", profileActivity.h1);
                bundle.putBoolean("focus_notes", true);
                profileActivity.presentFragment(new bz2(bundle, profileActivity.D0));
                return;
            case 7:
                RectF rectF4 = ProfileActivity.o7;
                profileActivity.presentFragment(yx1.na(profileActivity.h1));
                return;
            case 8:
                RectF rectF5 = ProfileActivity.o7;
                profileActivity.A3(false);
                return;
            case 9:
                RectF rectF6 = ProfileActivity.o7;
                profileActivity.presentFragment(new UserInfoActivity());
                return;
            case 10:
                RectF rectF7 = ProfileActivity.o7;
                profileActivity.A3(true);
                return;
            case 11:
                RectF rectF8 = ProfileActivity.o7;
                profileActivity.presentFragment(new la8());
                return;
            case 12:
                RectF rectF9 = ProfileActivity.o7;
                profileActivity.presentFragment(new dq6());
                return;
            case 13:
                RectF rectF10 = ProfileActivity.o7;
                profileActivity.presentFragment(new ai1(null));
                return;
            case 14:
                RectF rectF11 = ProfileActivity.o7;
                profileActivity.presentFragment(new UserInfoActivity());
                return;
            case 15:
                RectF rectF12 = ProfileActivity.o7;
                profileActivity.presentFragment(new x8(3));
                return;
            case 16:
                RectF rectF13 = ProfileActivity.o7;
                ?? obj = new Object();
                obj.a = true;
                profileActivity.showAsSheet(new PrivacyControlActivity(11, false), obj);
                return;
            case 17:
                RectF rectF14 = ProfileActivity.o7;
                profileActivity.k3(true);
                if (profileActivity.n2.isRunning()) {
                    profileActivity.n2.cancel();
                }
                profileActivity.L3(1.0f);
                return;
            case 18:
                RectF rectF15 = ProfileActivity.o7;
                profileActivity.N5.setVisibility(8);
                return;
            case 19:
                RectF rectF16 = ProfileActivity.o7;
                profileActivity.w4(false, false);
                return;
            case 20:
                RectF rectF17 = ProfileActivity.o7;
                profileActivity.a2();
                return;
            case 21:
                RectF rectF18 = ProfileActivity.o7;
                f79 f79Var3 = profileActivity.R;
                if (f79Var3 != null) {
                    f79Var3.S1(true);
                    profileActivity.R.G1();
                    return;
                }
                return;
            case 22:
                RectF rectF19 = ProfileActivity.o7;
                if (!profileActivity.a.g0() && (e99Var = profileActivity.d) != null) {
                    e99Var.f();
                    return;
                }
                return;
            case 23:
                RectF rectF20 = ProfileActivity.o7;
                pq7 messagesController = profileActivity.getMessagesController();
                long a = profileActivity.a();
                messagesController.getClass();
                TLMethod_users_getUsers tLMethod_users_getUsers = new TLMethod_users_getUsers();
                tLMethod_users_getUsers.id.add(messagesController.r1(a));
                ConnectionsManager.getInstance(messagesController.currentAccount).sendRequest(tLMethod_users_getUsers, new zk7(messagesController, (byte) 3));
                return;
            case 24:
                RectF rectF21 = ProfileActivity.o7;
                profileActivity.M1();
                return;
            case 25:
                RectF rectF22 = ProfileActivity.o7;
                profileActivity.w4(false, false);
                return;
            case 26:
                RectF rectF23 = ProfileActivity.o7;
                profileActivity.c3();
                return;
            case 27:
                RectF rectF24 = ProfileActivity.o7;
                profileActivity.getSendMessagesHelper().q0(cqa.b("/start", profileActivity.h1, null, null, null, false, null, null, null, true, 0, 0, null, false));
                return;
            default:
                RectF rectF25 = ProfileActivity.o7;
                profileActivity.getClass();
                Bundle bundle2 = new Bundle();
                bundle2.putLong("chat_id", profileActivity.i1);
                bundle2.putLong("user_id", profileActivity.h1);
                profileActivity.presentFragment(new mh9(bundle2));
                return;
        }
    }
}
