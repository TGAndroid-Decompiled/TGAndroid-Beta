package defpackage;

import android.view.TextureView;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class ty8 implements bm8, im0 {
    public final ProfileActivity a;

    public ty8(ProfileActivity profileActivity) {
        this.a = profileActivity;
    }

    @Override
    public final int C0() {
        xta xtaVar;
        xta xtaVar2;
        im0 a = a();
        if (a != null) {
            ProfileActivity profileActivity = this.a;
            xtaVar = ((e) profileActivity).simpleActionBar;
            if (xtaVar != null) {
                xtaVar2 = ((e) profileActivity).simpleActionBar;
                if (xtaVar2.A0) {
                    return a.C0();
                }
                return 0;
            }
            return 0;
        }
        return 0;
    }

    @Override
    public final int E1() {
        im0 a = a();
        if (a != null) {
            return a.E1();
        }
        return 0;
    }

    @Override
    public final float G0() {
        im0 a = a();
        if (a != null) {
            return a.G0();
        }
        return -1.0f;
    }

    @Override
    public final float I0() {
        im0 a = a();
        if (a != null) {
            return a.I0();
        }
        return -1.0f;
    }

    @Override
    public final int U() {
        xta xtaVar;
        xta xtaVar2;
        im0 a = a();
        if (a != null) {
            ProfileActivity profileActivity = this.a;
            xtaVar = ((e) profileActivity).simpleActionBar;
            if (xtaVar != null) {
                xtaVar2 = ((e) profileActivity).simpleActionBar;
                if (xtaVar2.A0) {
                    return a.U();
                }
                return 0;
            }
            return 0;
        }
        return 0;
    }

    @Override
    public final int Z1() {
        im0 a = a();
        if (a != null) {
            return a.Z1();
        }
        return nwb.w0(nwb.G8, this.a.A0);
    }

    public final im0 a() {
        xta xtaVar;
        xta xtaVar2;
        ProfileActivity profileActivity = this.a;
        xtaVar = ((e) profileActivity).simpleActionBar;
        if (xtaVar != null) {
            xtaVar2 = ((e) profileActivity).simpleActionBar;
            return xtaVar2.getMenuGlassColorProvider();
        }
        return null;
    }

    @Override
    public final void b(pa7 pa7Var) {
        ProfileActivity profileActivity = this.a;
        profileActivity.a.N0(true);
        by8 by8Var = profileActivity.O;
        if (by8Var != null && by8Var.getCurrentListView() != null) {
            profileActivity.O.getCurrentListView().N0(true);
        }
        profileActivity.d1.setBackgroundColor(vo2.f(0.1f, profileActivity.e2(profileActivity.Z4.f), nwb.w0(nwb.a7, profileActivity.A0)));
    }

    @Override
    public final TextureView j() {
        return null;
    }

    @Override
    public final void l(pa7 pa7Var) {
        g19 g19Var = this.a.n0;
        if (g19Var != null && g19Var.a) {
            g19Var.L.e(true, 0.0f);
            g19Var.invalidate();
        }
    }

    @Override
    public final int p0() {
        im0 a = a();
        if (a != null) {
            return a.p0();
        }
        return 0;
    }

    @Override
    public final float q1() {
        im0 a = a();
        if (a != null) {
            return a.q1();
        }
        return 0.0f;
    }

    @Override
    public final int r1() {
        im0 a = a();
        if (a != null) {
            return a.r1();
        }
        return 0;
    }
}
