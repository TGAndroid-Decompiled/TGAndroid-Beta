package defpackage;

import android.graphics.RectF;
import android.os.Bundle;
import android.view.View;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class rz8 implements View.OnClickListener {
    public final byte a;
    public final ProfileActivity b;

    public rz8(ProfileActivity profileActivity, byte b) {
        this.a = b;
        this.b = profileActivity;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        ProfileActivity profileActivity = this.b;
        switch (b) {
            case 0:
                RectF rectF = ProfileActivity.g7;
                if (profileActivity.s.getTag() == null) {
                    profileActivity.l3();
                    return;
                }
                return;
            case 1:
                RectF rectF2 = ProfileActivity.g7;
                profileActivity.finishPreviewFragment();
                return;
            case 2:
                RectF rectF3 = ProfileActivity.g7;
                profileActivity.S3();
                return;
            case 3:
                RectF rectF4 = ProfileActivity.g7;
                TLRPC.UserFull userFull = profileActivity.w2;
                if (userFull != null && userFull.wallet_card != null && profileActivity.getParentActivity() != null) {
                    profileActivity.showDialog(new u69(profileActivity, profileActivity.d0, profileActivity.getMessagesController().Z1(Long.valueOf(profileActivity.e1)), profileActivity.w2.wallet_card));
                    return;
                }
                return;
            case 4:
                RectF rectF5 = ProfileActivity.g7;
                profileActivity.G2();
                return;
            case 5:
                RectF rectF6 = ProfileActivity.g7;
                Bundle bundle = new Bundle();
                bundle.putLong("chat_id", profileActivity.f1);
                bundle.putLong("user_id", profileActivity.e1);
                profileActivity.presentFragment(new sa9(bundle));
                return;
            case 6:
                RectF rectF7 = ProfileActivity.g7;
                profileActivity.W2();
                return;
            case 7:
                RectF rectF8 = ProfileActivity.g7;
                profileActivity.R3();
                return;
            case 8:
                RectF rectF9 = ProfileActivity.g7;
                profileActivity.R3();
                return;
            case 9:
                RectF rectF10 = ProfileActivity.g7;
                if (profileActivity.getParentLayout() != null && profileActivity.getParentLayout().getFragmentStack() != null) {
                    int i = 0;
                    while (i < profileActivity.getParentLayout().getFragmentStack().size()) {
                        e eVar = (e) profileActivity.getParentLayout().getFragmentStack().get(i);
                        if (eVar instanceof om3) {
                            om3 om3Var = (om3) eVar;
                            fl3 fl3Var = om3Var.H3;
                            if (fl3Var != null) {
                                e fragment = fl3Var.getFragment();
                                if ((fragment instanceof scc) && (-((scc) fragment).a) == profileActivity.a()) {
                                    om3Var.H3.a();
                                }
                            }
                        } else if (eVar instanceof zv1) {
                            if (((zv1) eVar).a() == profileActivity.a()) {
                                ((ActionBarLayout) profileActivity.getParentLayout()).b0(eVar, false);
                                i--;
                            }
                        } else if (eVar instanceof scc) {
                            if ((-((scc) eVar).a) == profileActivity.a()) {
                                ((ActionBarLayout) profileActivity.getParentLayout()).b0(eVar, false);
                                i--;
                            }
                        } else if ((eVar instanceof ProfileActivity) && eVar != profileActivity) {
                            ProfileActivity profileActivity2 = (ProfileActivity) eVar;
                            if (profileActivity2.a() == profileActivity.a() && profileActivity2.q1) {
                                ((ActionBarLayout) profileActivity.getParentLayout()).b0(eVar, false);
                                i--;
                            }
                        }
                        i++;
                    }
                }
                profileActivity.J1 = (byte) 0;
                Bundle bundle2 = new Bundle();
                bundle2.putLong("chat_id", profileActivity.f1);
                HashSet hashSet = scc.s1;
                profileActivity.presentFragment(scc.G0(profileActivity.getMessagesController(), profileActivity.getMessagesStorage(), bundle2));
                return;
            case 10:
                RectF rectF11 = ProfileActivity.g7;
                profileActivity.N2();
                return;
            case 11:
                RectF rectF12 = ProfileActivity.g7;
                profileActivity.Q3();
                return;
            default:
                RectF rectF13 = ProfileActivity.g7;
                profileActivity.k3(view);
                return;
        }
    }
}
