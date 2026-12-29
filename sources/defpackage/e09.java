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
public final class e09 extends nsa {
    public boolean n2;
    public final ProfileActivity o2;

    public e09(ProfileActivity profileActivity, Context context, long j, gsa gsaVar, int i, ArrayList arrayList, dxb dxbVar, l2d l2dVar, int i2, int i3, ProfileActivity profileActivity2, ProfileActivity profileActivity3, ule uleVar, kn0 kn0Var) {
        super(context, j, gsaVar, i, arrayList, dxbVar, l2dVar, i2, i3, profileActivity2, profileActivity3, 1, uleVar, kn0Var);
        this.o2 = profileActivity;
    }

    @Override
    public final void Q0(SparseArray sparseArray) {
        char c;
        ProfileActivity profileActivity = this.o2;
        if (profileActivity.v1) {
            int size = sparseArray.size();
            int selectedTab = getSelectedTab();
            if (!nsa.A0(selectedTab) && selectedTab != 8) {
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
                    profileActivity.X1(size);
                }
                profileActivity.L5[c].c(size, true);
            }
        }
    }

    @Override
    public final void R0() {
        FrameLayout frameLayout;
        e09 e09Var;
        ProfileActivity profileActivity = this.o2;
        if (profileActivity.v1 && (frameLayout = profileActivity.I5[0]) != null && (e09Var = profileActivity.R) != null) {
            ProfileActivity.M3(frameLayout, 1.0f - e09Var.getBottomButtonStoriesVisibility());
        }
    }

    @Override
    public final void T1(boolean z) {
        int i;
        int i2;
        super.T1(z);
        ProfileActivity profileActivity = this.o2;
        boolean z2 = profileActivity.w1;
        eqa eqaVar = this.O;
        if (z2 && !profileActivity.z1 && this.z0.e(14)) {
            if (!this.n2 && (i2 = profileActivity.x1) > 0 && eqaVar != null) {
                this.n2 = true;
                eqaVar.U = i2;
                eqaVar.e();
            }
            profileActivity.z1 = true;
            m1(14);
        } else if (profileActivity.w1 && profileActivity.z1 && !this.n2 && (i = profileActivity.x1) > 0 && eqaVar != null) {
            this.n2 = true;
            eqaVar.U = i;
            eqaVar.e();
        }
    }

    @Override
    public final boolean V0(TLRPC.ChatParticipant chatParticipant, boolean z, View view) {
        return this.o2.h(chatParticipant, z, false, view);
    }

    @Override
    public final void X0() {
        RectF rectF = ProfileActivity.o7;
        ProfileActivity profileActivity = this.o2;
        boolean z = true;
        profileActivity.u4(true);
        e09 e09Var = profileActivity.R;
        if (e09Var == null || !e09Var.r0()) {
            z = false;
        }
        if (profileActivity.I6 != z) {
            profileActivity.I6 = z;
            if (z) {
                profileActivity.H3(false);
                nm.h3(new zc6(profileActivity, (byte) 4));
            }
        }
    }

    @Override
    public final void Y0(boolean z) {
        int i;
        ProfileActivity profileActivity = this.o2;
        Activity parentActivity = profileActivity.getParentActivity();
        i = ((e) profileActivity).classGuid;
        nm.C2(parentActivity, i);
        profileActivity.a.I0();
        profileActivity.c0.setPivotY((profileActivity.b0.getMeasuredHeight() / 2.0f) + profileActivity.b0.getPivotY());
        p8a p8aVar = profileActivity.c0;
        p8aVar.setPivotX(p8aVar.getMeasuredWidth() / 2.0f);
        nm.Y3(profileActivity.c0, !z, 0.95f, true, true);
        profileActivity.F4(false);
    }

    @Override
    public final void Z0() {
        this.o2.d0();
    }

    @Override
    public final void a1(float f) {
        R0();
        ProfileActivity profileActivity = this.o2;
        e09 e09Var = profileActivity.R;
        if (e09Var != null && profileActivity.v1) {
            if (profileActivity.I5[0] != null) {
                profileActivity.I5[0].setTranslationX(e09Var.c0(8, true));
            }
            if (profileActivity.I5[1] != null) {
                profileActivity.I5[1].setTranslationX(profileActivity.R.c0(9, false));
            }
            profileActivity.X1(profileActivity.a7);
            profileActivity.g4();
        }
    }

    @Override
    public final int getInitialTab() {
        return 8;
    }

    @Override
    public final int j1(int i) {
        RectF rectF = ProfileActivity.o7;
        return i;
    }

    @Override
    public final boolean l0() {
        ProfileActivity profileActivity = this.o2;
        if (profileActivity.l1 == profileActivity.getUserConfig().e() && !profileActivity.k1) {
            return true;
        }
        return false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        nm.h3(new gz8(this, (byte) 1));
    }

    @Override
    public final void s1(boolean r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e09.s1(boolean):void");
    }

    @Override
    public final boolean y0() {
        return this.o2.v1;
    }

    @Override
    public final boolean z0() {
        return this.o2.v1;
    }
}
