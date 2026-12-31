package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.RectF;
import android.util.SparseArray;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class dv8 extends tla {
    public boolean n2;
    public final ProfileActivity o2;

    public dv8(ProfileActivity profileActivity, Context context, long j, nla nlaVar, int i, ArrayList arrayList, lqb lqbVar, t8d t8dVar, int i2, int i3, ProfileActivity profileActivity2, ProfileActivity profileActivity3, wue wueVar, en0 en0Var) {
        super(context, j, nlaVar, i, arrayList, lqbVar, t8dVar, i2, i3, profileActivity2, profileActivity3, 1, wueVar, en0Var);
        this.o2 = profileActivity;
    }

    @Override
    public final void Q0(SparseArray sparseArray) {
        char c;
        ProfileActivity profileActivity = this.o2;
        if (profileActivity.v1) {
            int size = sparseArray.size();
            int selectedTab = getSelectedTab();
            if (!tla.A0(selectedTab) && selectedTab != 8) {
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
        dv8 dv8Var;
        ProfileActivity profileActivity = this.o2;
        if (profileActivity.v1 && (frameLayout = profileActivity.I5[0]) != null && (dv8Var = profileActivity.R) != null) {
            ProfileActivity.M3(frameLayout, 1.0f - dv8Var.getBottomButtonStoriesVisibility());
        }
    }

    @Override
    public final void T1(boolean z) {
        int i;
        int i2;
        super.T1(z);
        ProfileActivity profileActivity = this.o2;
        boolean z2 = profileActivity.w1;
        sja sjaVar = this.O;
        if (z2 && !profileActivity.z1 && this.z0.e(14)) {
            if (!this.n2 && (i2 = profileActivity.x1) > 0 && sjaVar != null) {
                this.n2 = true;
                sjaVar.U = i2;
                sjaVar.e();
            }
            profileActivity.z1 = true;
            m1(14);
        } else if (profileActivity.w1 && profileActivity.z1 && !this.n2 && (i = profileActivity.x1) > 0 && sjaVar != null) {
            this.n2 = true;
            sjaVar.U = i;
            sjaVar.e();
        }
    }

    @Override
    public final boolean V0(ksb ksbVar, boolean z, View view) {
        return this.o2.n(ksbVar, z, false, view);
    }

    @Override
    public final void X0() {
        RectF rectF = ProfileActivity.o7;
        ProfileActivity profileActivity = this.o2;
        boolean z = true;
        profileActivity.u4(true);
        dv8 dv8Var = profileActivity.R;
        if (dv8Var == null || !dv8Var.r0()) {
            z = false;
        }
        if (profileActivity.I6 != z) {
            profileActivity.I6 = z;
            if (z) {
                profileActivity.H3(false);
                pm.h3(new l96(profileActivity, (byte) 4));
            }
        }
    }

    @Override
    public final void Y0(boolean z) {
        int i;
        ProfileActivity profileActivity = this.o2;
        Activity parentActivity = profileActivity.getParentActivity();
        i = ((e) profileActivity).classGuid;
        pm.C2(parentActivity, i);
        profileActivity.a.I0();
        profileActivity.c0.setPivotY((profileActivity.b0.getMeasuredHeight() / 2.0f) + profileActivity.b0.getPivotY());
        o2a o2aVar = profileActivity.c0;
        o2aVar.setPivotX(o2aVar.getMeasuredWidth() / 2.0f);
        pm.Y3(profileActivity.c0, !z, 0.95f, true, true);
        profileActivity.F4(false);
    }

    @Override
    public final void Z0() {
        this.o2.g0();
    }

    @Override
    public final void a1(float f) {
        R0();
        ProfileActivity profileActivity = this.o2;
        dv8 dv8Var = profileActivity.R;
        if (dv8Var != null && profileActivity.v1) {
            if (profileActivity.I5[0] != null) {
                profileActivity.I5[0].setTranslationX(dv8Var.c0(8, true));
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
        pm.h3(new ke8(this, (byte) 28));
    }

    @Override
    public final void s1(boolean r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dv8.s1(boolean):void");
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
