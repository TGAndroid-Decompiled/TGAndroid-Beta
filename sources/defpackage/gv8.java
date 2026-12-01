package defpackage;

import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class gv8 extends qn {
    public final byte b;
    public final ProfileActivity c;

    public gv8(ProfileActivity profileActivity, byte b) {
        super("headerShadow", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = profileActivity;
                super("avatarAnimationProgress", (byte) 0);
                return;
            default:
                this.c = profileActivity;
                return;
        }
    }

    @Override
    public final void c(Object obj, float f) {
        boolean z;
        boolean z2;
        boolean z3;
        k15 k15Var;
        int v0;
        int v02;
        a aVar;
        int v03;
        a aVar2;
        rqa rqaVar;
        int v04;
        int i;
        float f2;
        int z1;
        byte b = this.b;
        ProfileActivity profileActivity = this.c;
        switch (b) {
            case 0:
                ProfileActivity profileActivity2 = (ProfileActivity) obj;
                profileActivity.b1 = f;
                return;
            default:
                a aVar3 = (a) obj;
                if (profileActivity.W5 > 0.0f) {
                    z = true;
                } else {
                    z = false;
                }
                if (f > 0.0f) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z != z2) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                profileActivity.W5 = f;
                k15Var = ((e) profileActivity).glassEngine;
                k15Var.g();
                if (z3) {
                    profileActivity.G1();
                }
                profileActivity.R3();
                profileActivity.S3();
                cv8 cv8Var = profileActivity.r;
                if (cv8Var != null && !profileActivity.q2) {
                    Object tag = cv8Var.getTag();
                    if (tag instanceof Integer) {
                        z1 = profileActivity.z1(ctb.v0(((Integer) tag).intValue(), profileActivity.A0), Boolean.valueOf(profileActivity.K0[0]));
                    } else {
                        z1 = profileActivity.z1(ctb.v0(ctb.B8, profileActivity.A0), Boolean.TRUE);
                    }
                    cv8Var.setTextColor(yn2.f(f, z1, ctb.v0(ctb.Gj, profileActivity.A0)));
                }
                profileActivity.U3();
                dv8 dv8Var = profileActivity.v0;
                if (dv8Var != null) {
                    dv8Var.setActionBarActionMode(f);
                }
                yy8 yy8Var = profileActivity.w0;
                if (yy8Var != null) {
                    yy8Var.setActionBarActionMode(f);
                }
                profileActivity.d1.invalidate();
                int i2 = -1;
                if (profileActivity.n6 != null) {
                    v0 = -1;
                } else {
                    v0 = ctb.v0(ctb.mi, profileActivity.A0);
                }
                int i3 = ctb.Fj;
                int v05 = ctb.v0(i3, profileActivity.A0);
                int S0 = gl.S0(f, 1.0f, v0, v05);
                profileActivity.f.setTextColor(S0);
                Drawable drawable = profileActivity.x;
                if (drawable != null) {
                    if (profileActivity.n6 != null) {
                        S0 = -1;
                    }
                    drawable.setColorFilter(S0, PorterDuff.Mode.MULTIPLY);
                }
                if (profileActivity.L != null) {
                    profileActivity.L.b(gl.S0(f, 1.0f, ctb.v0(ctb.h8, profileActivity.A0), v05));
                }
                if (profileActivity.n6 != null) {
                    v02 = -1;
                } else {
                    v02 = ctb.v0(ctb.v8, profileActivity.A0);
                }
                int v06 = ctb.v0(ctb.y8, profileActivity.A0);
                aVar = ((e) profileActivity).actionBar;
                aVar.L(gl.S0(f, 1.0f, v02, v06), false);
                vf7 vf7Var = profileActivity.n6;
                if (vf7Var != null) {
                    v03 = 1090519039;
                } else if (vf7Var != null) {
                    v03 = 553648127;
                } else {
                    v03 = ctb.v0(ctb.f8, profileActivity.A0);
                }
                int v07 = ctb.v0(ctb.z8, profileActivity.A0);
                aVar2 = ((e) profileActivity).actionBar;
                aVar2.K(gl.S0(f, 1.0f, v03, v07), false);
                profileActivity.d1.invalidate();
                if (profileActivity.y != null) {
                    vf7 vf7Var2 = profileActivity.n6;
                    if (vf7Var2 != null) {
                        int g = vf7Var2.g();
                        boolean o = profileActivity.n6.o(ctb.I.o());
                        vf7 vf7Var3 = profileActivity.n6;
                        if (o) {
                            i = vf7Var3.k();
                        } else {
                            i = vf7Var3.i();
                        }
                        int f3 = yn2.f(0.4f, g, i);
                        if (ctb.I.o()) {
                            f2 = -0.1f;
                        } else {
                            f2 = -0.08f;
                        }
                        v04 = ctb.a(0.1f, f2, f3);
                    } else {
                        v04 = ctb.v0(ctb.qi, profileActivity.A0);
                    }
                    profileActivity.y.setColorFilter(gl.S0(f, 1.0f, v04, ctb.v0(i3, profileActivity.A0)), PorterDuff.Mode.MULTIPLY);
                }
                if (profileActivity.I != null) {
                    if (profileActivity.n6 == null) {
                        i2 = ctb.v0(ctb.ri, profileActivity.A0);
                    }
                    profileActivity.I.setColorFilter(gl.S0(f, 1.0f, i2, ctb.v0(ctb.d6, profileActivity.A0)), PorterDuff.Mode.MULTIPLY);
                }
                if (profileActivity.E != null) {
                    profileActivity.E.setColorFilter(gl.S0(f, 1.0f, ctb.v0(ctb.qi, profileActivity.A0), ctb.v0(i3, profileActivity.A0)), PorterDuff.Mode.MULTIPLY);
                }
                profileActivity.L3();
                qw8 qw8Var = profileActivity.p0;
                int i4 = qw8.r;
                ProfileActivity profileActivity3 = qw8Var.n;
                if (profileActivity3.M0) {
                    rqaVar = profileActivity3.Q0;
                } else if (profileActivity3.O0) {
                    rqaVar = profileActivity3.S0;
                } else {
                    rqaVar = profileActivity3.U0;
                    if (rqaVar == null) {
                        rqaVar = null;
                    }
                }
                if (rqaVar != null) {
                    if (profileActivity.N0 || profileActivity.O0 || profileActivity.M0) {
                        profileActivity.O2(0, profileActivity.C1(), true);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final Object get(Object obj) {
        byte b = this.b;
        ProfileActivity profileActivity = this.c;
        switch (b) {
            case 0:
                ProfileActivity profileActivity2 = (ProfileActivity) obj;
                return Float.valueOf(profileActivity.b1);
            default:
                a aVar = (a) obj;
                return Float.valueOf(profileActivity.W5);
        }
    }
}
