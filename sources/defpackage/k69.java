package defpackage;

import android.graphics.RectF;
import android.os.Bundle;
import android.view.View;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class k69 implements View.OnClickListener {
    public final byte a;
    public final ProfileActivity b;

    public k69(ProfileActivity profileActivity, byte b) {
        this.a = b;
        this.b = profileActivity;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        ProfileActivity profileActivity = this.b;
        switch (b) {
            case 0:
                RectF rectF = ProfileActivity.o7;
                if (profileActivity.s.getTag() == null) {
                    profileActivity.u3();
                    return;
                }
                return;
            case 1:
                RectF rectF2 = ProfileActivity.o7;
                profileActivity.finishPreviewFragment();
                return;
            case 2:
                RectF rectF3 = ProfileActivity.o7;
                profileActivity.c4();
                return;
            case 3:
                RectF rectF4 = ProfileActivity.o7;
                TLRPC.UserFull userFull = profileActivity.z2;
                if (userFull != null && userFull.wallet_card != null && profileActivity.getParentActivity() != null) {
                    profileActivity.showDialog(new kd9(profileActivity, profileActivity.g0, profileActivity.getMessagesController().a2(Long.valueOf(profileActivity.h1)), profileActivity.z2.wallet_card));
                    return;
                }
                return;
            case 4:
                RectF rectF5 = ProfileActivity.o7;
                profileActivity.P2();
                return;
            case 5:
                RectF rectF6 = ProfileActivity.o7;
                Bundle bundle = new Bundle();
                bundle.putLong("chat_id", profileActivity.i1);
                bundle.putLong("user_id", profileActivity.h1);
                profileActivity.presentFragment(new mh9(bundle));
                return;
            case 6:
                RectF rectF7 = ProfileActivity.o7;
                profileActivity.f3();
                return;
            case 7:
                RectF rectF8 = ProfileActivity.o7;
                profileActivity.b4();
                return;
            case 8:
                RectF rectF9 = ProfileActivity.o7;
                profileActivity.b4();
                return;
            case 9:
                RectF rectF10 = ProfileActivity.o7;
                if (profileActivity.getParentLayout() != null && profileActivity.getParentLayout().getFragmentStack() != null) {
                    int i = 0;
                    while (i < profileActivity.getParentLayout().getFragmentStack().size()) {
                        e eVar = (e) profileActivity.getParentLayout().getFragmentStack().get(i);
                        if (eVar instanceof gq3) {
                            gq3 gq3Var = (gq3) eVar;
                            yo3 yo3Var = gq3Var.K3;
                            if (yo3Var != null) {
                                e fragment = yo3Var.getFragment();
                                if ((fragment instanceof qkc) && (-((qkc) fragment).a) == profileActivity.a()) {
                                    gq3Var.K3.a();
                                }
                            }
                        } else if (eVar instanceof yx1) {
                            if (((yx1) eVar).a() == profileActivity.a()) {
                                ((ActionBarLayout) profileActivity.getParentLayout()).c0(eVar, false);
                                i--;
                            }
                        } else if (eVar instanceof qkc) {
                            if ((-((qkc) eVar).a) == profileActivity.a()) {
                                ((ActionBarLayout) profileActivity.getParentLayout()).c0(eVar, false);
                                i--;
                            }
                        } else if ((eVar instanceof ProfileActivity) && eVar != profileActivity) {
                            ProfileActivity profileActivity2 = (ProfileActivity) eVar;
                            if (profileActivity2.a() == profileActivity.a() && profileActivity2.t1) {
                                ((ActionBarLayout) profileActivity.getParentLayout()).c0(eVar, false);
                                i--;
                            }
                        }
                        i++;
                    }
                }
                profileActivity.M1 = (byte) 0;
                Bundle bundle2 = new Bundle();
                bundle2.putLong("chat_id", profileActivity.i1);
                HashSet hashSet = qkc.v1;
                profileActivity.presentFragment(qkc.N0(profileActivity.getMessagesController(), profileActivity.getMessagesStorage(), bundle2));
                return;
            case 10:
                RectF rectF11 = ProfileActivity.o7;
                profileActivity.W2();
                return;
            case 11:
                RectF rectF12 = ProfileActivity.o7;
                profileActivity.a4();
                return;
            default:
                RectF rectF13 = ProfileActivity.o7;
                profileActivity.t3(view);
                return;
        }
    }
}
