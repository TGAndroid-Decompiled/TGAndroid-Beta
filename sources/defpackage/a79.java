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
public final class a79 extends s1b {
    public boolean n2;
    public final ProfileActivity o2;

    public a79(ProfileActivity profileActivity, Context context, long j, k1b k1bVar, int i, ArrayList arrayList, TLRPC.ChatFull chatFull, TLRPC.UserFull userFull, int i2, int i3, ProfileActivity profileActivity2, ProfileActivity profileActivity3, krd krdVar, go0 go0Var) {
        super(context, j, k1bVar, i, arrayList, chatFull, userFull, i2, i3, profileActivity2, profileActivity3, 1, krdVar, go0Var);
        this.o2 = profileActivity;
    }

    @Override
    public final void P0(SparseArray sparseArray) {
        char c;
        ProfileActivity profileActivity = this.o2;
        if (profileActivity.v1) {
            int size = sparseArray.size();
            int selectedTab = getSelectedTab();
            if (!s1b.z0(selectedTab) && selectedTab != 8) {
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
    public final void Q0() {
        FrameLayout frameLayout;
        a79 a79Var;
        ProfileActivity profileActivity = this.o2;
        if (profileActivity.v1 && (frameLayout = profileActivity.I5[0]) != null && (a79Var = profileActivity.R) != null) {
            ProfileActivity.M3(frameLayout, 1.0f - a79Var.getBottomButtonStoriesVisibility());
        }
    }

    @Override
    public final void S1(boolean z) {
        int i;
        int i2;
        super.S1(z);
        ProfileActivity profileActivity = this.o2;
        boolean z2 = profileActivity.w1;
        uya uyaVar = this.O;
        if (z2 && !profileActivity.z1 && this.z0.e(14)) {
            if (!this.n2 && (i2 = profileActivity.x1) > 0 && uyaVar != null) {
                this.n2 = true;
                uyaVar.U = i2;
                uyaVar.e();
            }
            profileActivity.z1 = true;
            l1(14);
        } else if (profileActivity.w1 && profileActivity.z1 && !this.n2 && (i = profileActivity.x1) > 0 && uyaVar != null) {
            this.n2 = true;
            uyaVar.U = i;
            uyaVar.e();
        }
    }

    @Override
    public final boolean U0(TLRPC.ChatParticipant chatParticipant, boolean z, View view) {
        return this.o2.h(chatParticipant, z, false, view);
    }

    @Override
    public final void W0() {
        RectF rectF = ProfileActivity.o7;
        ProfileActivity profileActivity = this.o2;
        boolean z = true;
        profileActivity.u4(true);
        a79 a79Var = profileActivity.R;
        if (a79Var == null || !a79Var.q0()) {
            z = false;
        }
        if (profileActivity.I6 != z) {
            profileActivity.I6 = z;
            if (z) {
                profileActivity.H3(false);
                an.h3(new zi6(profileActivity, (byte) 4));
            }
        }
    }

    @Override
    public final void X0(boolean z) {
        int i;
        ProfileActivity profileActivity = this.o2;
        Activity parentActivity = profileActivity.getParentActivity();
        i = ((e) profileActivity).classGuid;
        an.C2(parentActivity, i);
        profileActivity.a.I0();
        profileActivity.c0.setPivotY((profileActivity.b0.getMeasuredHeight() / 2.0f) + profileActivity.b0.getPivotY());
        pga pgaVar = profileActivity.c0;
        pgaVar.setPivotX(pgaVar.getMeasuredWidth() / 2.0f);
        an.Y3(profileActivity.c0, !z, 0.95f, true, true);
        profileActivity.F4(false);
    }

    @Override
    public final void Y0() {
        this.o2.c0();
    }

    @Override
    public final void Z0(float f) {
        Q0();
        ProfileActivity profileActivity = this.o2;
        a79 a79Var = profileActivity.R;
        if (a79Var != null && profileActivity.v1) {
            if (profileActivity.I5[0] != null) {
                profileActivity.I5[0].setTranslationX(a79Var.b0(8, true));
            }
            if (profileActivity.I5[1] != null) {
                profileActivity.I5[1].setTranslationX(profileActivity.R.b0(9, false));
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
    public final int i1(int i) {
        RectF rectF = ProfileActivity.o7;
        return i;
    }

    @Override
    public final boolean k0() {
        ProfileActivity profileActivity = this.o2;
        if (profileActivity.l1 == profileActivity.getUserConfig().e() && !profileActivity.k1) {
            return true;
        }
        return false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        an.h3(new vp8(this, (byte) 26));
    }

    @Override
    public final void r1(boolean r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a79.r1(boolean):void");
    }

    @Override
    public final boolean x0() {
        return this.o2.v1;
    }

    @Override
    public final boolean y0() {
        return this.o2.v1;
    }
}
