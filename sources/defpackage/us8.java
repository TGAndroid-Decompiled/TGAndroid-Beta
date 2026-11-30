package defpackage;

import android.graphics.RectF;
import android.os.Bundle;
import android.view.View;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class us8 implements View.OnClickListener {
    public final byte a;
    public final ProfileActivity b;

    public us8(ProfileActivity profileActivity, byte b) {
        this.a = b;
        this.b = profileActivity;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        ProfileActivity profileActivity = this.b;
        switch (b) {
            case 0:
                RectF rectF = ProfileActivity.Z6;
                profileActivity.finishPreviewFragment();
                return;
            case 1:
                RectF rectF2 = ProfileActivity.Z6;
                profileActivity.E3();
                return;
            case 2:
                RectF rectF3 = ProfileActivity.Z6;
                TLRPC.UserFull userFull = profileActivity.w2;
                if (userFull != null && userFull.wallet_card != null && profileActivity.getParentActivity() != null) {
                    profileActivity.showDialog(new hz8(profileActivity, profileActivity.d0, profileActivity.getMessagesController().X1(Long.valueOf(profileActivity.e1)), profileActivity.w2.wallet_card));
                    return;
                }
                return;
            case 3:
                RectF rectF4 = ProfileActivity.Z6;
                profileActivity.s2();
                return;
            case 4:
                RectF rectF5 = ProfileActivity.Z6;
                Bundle bundle = new Bundle();
                bundle.putLong("chat_id", profileActivity.f1);
                bundle.putLong("user_id", profileActivity.e1);
                profileActivity.presentFragment(new h39(bundle));
                return;
            case 5:
                RectF rectF6 = ProfileActivity.Z6;
                profileActivity.I2();
                return;
            case 6:
                RectF rectF7 = ProfileActivity.Z6;
                profileActivity.D3();
                return;
            case 7:
                RectF rectF8 = ProfileActivity.Z6;
                profileActivity.D3();
                return;
            case 8:
                RectF rectF9 = ProfileActivity.Z6;
                if (profileActivity.getParentLayout() != null && profileActivity.getParentLayout().getFragmentStack() != null) {
                    int i = 0;
                    while (i < profileActivity.getParentLayout().getFragmentStack().size()) {
                        e eVar = (e) profileActivity.getParentLayout().getFragmentStack().get(i);
                        if (eVar instanceof gk3) {
                            gk3 gk3Var = (gk3) eVar;
                            xi3 xi3Var = gk3Var.H3;
                            if (xi3Var != null) {
                                e fragment = xi3Var.getFragment();
                                if ((fragment instanceof r3c) && (-((r3c) fragment).a) == profileActivity.a()) {
                                    gk3Var.H3.a();
                                }
                            }
                        } else if (eVar instanceof cv1) {
                            if (((cv1) eVar).a() == profileActivity.a()) {
                                ((ActionBarLayout) profileActivity.getParentLayout()).c0(eVar, false);
                                i--;
                            }
                        } else if (eVar instanceof r3c) {
                            if ((-((r3c) eVar).a) == profileActivity.a()) {
                                ((ActionBarLayout) profileActivity.getParentLayout()).c0(eVar, false);
                                i--;
                            }
                        } else if ((eVar instanceof ProfileActivity) && eVar != profileActivity) {
                            ProfileActivity profileActivity2 = (ProfileActivity) eVar;
                            if (profileActivity2.a() == profileActivity.a() && profileActivity2.q1) {
                                ((ActionBarLayout) profileActivity.getParentLayout()).c0(eVar, false);
                                i--;
                            }
                        }
                        i++;
                    }
                }
                profileActivity.J1 = (byte) 0;
                Bundle bundle2 = new Bundle();
                bundle2.putLong("chat_id", profileActivity.f1);
                HashSet hashSet = r3c.s1;
                profileActivity.presentFragment(r3c.E0(profileActivity.getMessagesController(), profileActivity.getMessagesStorage(), bundle2));
                return;
            case 9:
                RectF rectF10 = ProfileActivity.Z6;
                profileActivity.z2();
                return;
            case 10:
                RectF rectF11 = ProfileActivity.Z6;
                profileActivity.C3();
                return;
            case 11:
                RectF rectF12 = ProfileActivity.Z6;
                if (profileActivity.s.getTag() == null) {
                    profileActivity.X2();
                    return;
                }
                return;
            default:
                RectF rectF13 = ProfileActivity.Z6;
                profileActivity.W2(view);
                return;
        }
    }
}
