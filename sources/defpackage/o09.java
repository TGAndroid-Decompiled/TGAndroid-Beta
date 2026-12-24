package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.RectF;
import android.util.SparseArray;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class o09 extends kua {
    public boolean k2;
    public final ProfileActivity l2;

    public o09(ProfileActivity profileActivity, Context context, long j, cua cuaVar, int i, ArrayList arrayList, TLRPC.ChatFull chatFull, TLRPC.UserFull userFull, int i2, int i3, ProfileActivity profileActivity2, ProfileActivity profileActivity3, k0c k0cVar, sm0 sm0Var) {
        super(context, j, cuaVar, i, arrayList, chatFull, userFull, i2, i3, profileActivity2, profileActivity3, 1, k0cVar, sm0Var);
        this.l2 = profileActivity;
    }

    @Override
    public final void P0(SparseArray sparseArray) {
        char c;
        ProfileActivity profileActivity = this.l2;
        if (profileActivity.s1) {
            int size = sparseArray.size();
            int selectedTab = getSelectedTab();
            if (!kua.z0(selectedTab) && selectedTab != 8) {
                if (selectedTab == 9) {
                    c = 1;
                } else {
                    c = 65535;
                }
            } else {
                c = 0;
            }
            if (c >= 0) {
                if (c == 0) {
                    profileActivity.P1(size);
                }
                profileActivity.D5[c].c(size, true);
            }
        }
    }

    @Override
    public final void Q0() {
        FrameLayout frameLayout;
        o09 o09Var;
        ProfileActivity profileActivity = this.l2;
        if (profileActivity.s1 && (frameLayout = profileActivity.A5[0]) != null && (o09Var = profileActivity.O) != null) {
            ProfileActivity.C3(frameLayout, 1.0f - o09Var.getBottomButtonStoriesVisibility());
        }
    }

    @Override
    public final void S1(boolean z) {
        int i;
        int i2;
        super.S1(z);
        ProfileActivity profileActivity = this.l2;
        boolean z2 = profileActivity.t1;
        mra mraVar = this.L;
        if (z2 && !profileActivity.w1 && this.w0.e(14)) {
            if (!this.k2 && (i2 = profileActivity.u1) > 0 && mraVar != null) {
                this.k2 = true;
                mraVar.R = i2;
                mraVar.e();
            }
            profileActivity.w1 = true;
            l1(14);
        } else if (profileActivity.t1 && profileActivity.w1 && !this.k2 && (i = profileActivity.u1) > 0 && mraVar != null) {
            this.k2 = true;
            mraVar.R = i;
            mraVar.e();
        }
    }

    @Override
    public final boolean U0(TLRPC.ChatParticipant chatParticipant, boolean z, View view) {
        return this.l2.g(chatParticipant, z, false, view);
    }

    @Override
    public final void W0() {
        RectF rectF = ProfileActivity.g7;
        ProfileActivity profileActivity = this.l2;
        boolean z = true;
        profileActivity.k4(true);
        o09 o09Var = profileActivity.O;
        if (o09Var == null || !o09Var.q0()) {
            z = false;
        }
        if (profileActivity.A6 != z) {
            profileActivity.A6 = z;
            if (z) {
                profileActivity.x3(false);
                bm.g3(new ed6(profileActivity, (byte) 4));
            }
        }
    }

    @Override
    public final void X0(boolean z) {
        int i;
        ProfileActivity profileActivity = this.l2;
        Activity parentActivity = profileActivity.getParentActivity();
        i = ((e) profileActivity).classGuid;
        bm.C2(parentActivity, i);
        profileActivity.a.I0();
        profileActivity.Z.setPivotY((profileActivity.Y.getMeasuredHeight() / 2.0f) + profileActivity.Y.getPivotY());
        k9a k9aVar = profileActivity.Z;
        k9aVar.setPivotX(k9aVar.getMeasuredWidth() / 2.0f);
        bm.X3(profileActivity.Z, !z, 0.95f, true, true);
        profileActivity.v4(false);
    }

    @Override
    public final void Y0() {
        this.l2.V();
    }

    @Override
    public final void Z0(float f) {
        Q0();
        ProfileActivity profileActivity = this.l2;
        o09 o09Var = profileActivity.O;
        if (o09Var != null && profileActivity.s1) {
            if (profileActivity.A5[0] != null) {
                profileActivity.A5[0].setTranslationX(o09Var.b0(8, true));
            }
            if (profileActivity.A5[1] != null) {
                profileActivity.A5[1].setTranslationX(profileActivity.O.b0(9, false));
            }
            profileActivity.P1(profileActivity.S6);
            profileActivity.W3();
        }
    }

    @Override
    public final int getInitialTab() {
        return 8;
    }

    @Override
    public final int i1(int i) {
        RectF rectF = ProfileActivity.g7;
        return i;
    }

    @Override
    public final boolean k0() {
        ProfileActivity profileActivity = this.l2;
        if (profileActivity.i1 == profileActivity.getUserConfig().e() && !profileActivity.h1) {
            return true;
        }
        return false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        bm.g3(new zm8(this, (byte) 19));
    }

    @Override
    public final void r1(boolean r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o09.r1(boolean):void");
    }

    @Override
    public final boolean x0() {
        return this.l2.s1;
    }

    @Override
    public final boolean y0() {
        return this.l2.s1;
    }
}
