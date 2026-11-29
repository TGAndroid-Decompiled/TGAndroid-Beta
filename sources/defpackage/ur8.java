package defpackage;

import android.graphics.RectF;
import android.os.Bundle;
import android.view.View;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class ur8 implements View.OnClickListener {
    public final byte a;
    public final ProfileActivity b;

    public ur8(ProfileActivity profileActivity, byte b) {
        this.a = b;
        this.b = profileActivity;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        ProfileActivity profileActivity = this.b;
        switch (b) {
            case 0:
                RectF rectF = ProfileActivity.e7;
                profileActivity.finishPreviewFragment();
                return;
            case 1:
                RectF rectF2 = ProfileActivity.e7;
                profileActivity.I3();
                return;
            case 2:
                RectF rectF3 = ProfileActivity.e7;
                TLRPC.UserFull userFull = profileActivity.w2;
                if (userFull != null && userFull.wallet_card != null && profileActivity.getParentActivity() != null) {
                    profileActivity.showDialog(new hy8(profileActivity, profileActivity.d0, profileActivity.getMessagesController().Y1(Long.valueOf(profileActivity.e1)), profileActivity.w2.wallet_card));
                    return;
                }
                return;
            case 3:
                RectF rectF4 = ProfileActivity.e7;
                profileActivity.v2();
                return;
            case 4:
                RectF rectF5 = ProfileActivity.e7;
                Bundle bundle = new Bundle();
                bundle.putLong("chat_id", profileActivity.f1);
                bundle.putLong("user_id", profileActivity.e1);
                profileActivity.presentFragment(new i29(bundle));
                return;
            case 5:
                RectF rectF6 = ProfileActivity.e7;
                profileActivity.L2();
                return;
            case 6:
                RectF rectF7 = ProfileActivity.e7;
                profileActivity.H3();
                return;
            case 7:
                RectF rectF8 = ProfileActivity.e7;
                profileActivity.H3();
                return;
            case 8:
                RectF rectF9 = ProfileActivity.e7;
                if (profileActivity.getParentLayout() != null && profileActivity.getParentLayout().getFragmentStack() != null) {
                    int i = 0;
                    while (i < profileActivity.getParentLayout().getFragmentStack().size()) {
                        e eVar = (e) profileActivity.getParentLayout().getFragmentStack().get(i);
                        if (eVar instanceof bl3) {
                            bl3 bl3Var = (bl3) eVar;
                            sj3 sj3Var = bl3Var.H3;
                            if (sj3Var != null) {
                                e fragment = sj3Var.getFragment();
                                if ((fragment instanceof u2c) && (-((u2c) fragment).a) == profileActivity.a()) {
                                    bl3Var.H3.a();
                                }
                            }
                        } else if (eVar instanceof zv1) {
                            if (((zv1) eVar).a() == profileActivity.a()) {
                                ((ActionBarLayout) profileActivity.getParentLayout()).c0(eVar, false);
                                i--;
                            }
                        } else if (eVar instanceof u2c) {
                            if ((-((u2c) eVar).a) == profileActivity.a()) {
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
                HashSet hashSet = u2c.s1;
                profileActivity.presentFragment(u2c.F0(profileActivity.getMessagesController(), profileActivity.getMessagesStorage(), bundle2));
                return;
            case 9:
                RectF rectF10 = ProfileActivity.e7;
                profileActivity.C2();
                return;
            case 10:
                RectF rectF11 = ProfileActivity.e7;
                profileActivity.G3();
                return;
            case 11:
                RectF rectF12 = ProfileActivity.e7;
                if (profileActivity.s.getTag() == null) {
                    profileActivity.a3();
                    return;
                }
                return;
            default:
                RectF rectF13 = ProfileActivity.e7;
                profileActivity.Z2(view);
                return;
        }
    }
}
