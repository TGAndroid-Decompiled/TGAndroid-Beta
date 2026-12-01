package defpackage;

import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class hv8 extends qn {
    public final byte b;
    public final ProfileActivity c;

    public hv8(ProfileActivity profileActivity, byte b) {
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
        j15 j15Var;
        int v0;
        int v02;
        a aVar;
        int v03;
        a aVar2;
        sqa sqaVar;
        int v04;
        int i;
        float f2;
        int A1;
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
                j15Var = ((e) profileActivity).glassEngine;
                j15Var.g();
                if (z3) {
                    profileActivity.H1();
                }
                profileActivity.S3();
                profileActivity.T3();
                dv8 dv8Var = profileActivity.r;
                if (dv8Var != null && !profileActivity.q2) {
                    Object tag = dv8Var.getTag();
                    if (tag instanceof Integer) {
                        A1 = profileActivity.A1(etb.v0(((Integer) tag).intValue(), profileActivity.A0), Boolean.valueOf(profileActivity.K0[0]));
                    } else {
                        A1 = profileActivity.A1(etb.v0(etb.B8, profileActivity.A0), Boolean.TRUE);
                    }
                    dv8Var.setTextColor(yn2.f(f, A1, etb.v0(etb.Gj, profileActivity.A0)));
                }
                profileActivity.V3();
                ev8 ev8Var = profileActivity.v0;
                if (ev8Var != null) {
                    ev8Var.setActionBarActionMode(f);
                }
                zy8 zy8Var = profileActivity.w0;
                if (zy8Var != null) {
                    zy8Var.setActionBarActionMode(f);
                }
                profileActivity.d1.invalidate();
                int i2 = -1;
                if (profileActivity.n6 != null) {
                    v0 = -1;
                } else {
                    v0 = etb.v0(etb.mi, profileActivity.A0);
                }
                int i3 = etb.Fj;
                int v05 = etb.v0(i3, profileActivity.A0);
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
                    profileActivity.L.b(gl.S0(f, 1.0f, etb.v0(etb.h8, profileActivity.A0), v05));
                }
                if (profileActivity.n6 != null) {
                    v02 = -1;
                } else {
                    v02 = etb.v0(etb.v8, profileActivity.A0);
                }
                int v06 = etb.v0(etb.y8, profileActivity.A0);
                aVar = ((e) profileActivity).actionBar;
                aVar.L(gl.S0(f, 1.0f, v02, v06), false);
                vf7 vf7Var = profileActivity.n6;
                if (vf7Var != null) {
                    v03 = 1090519039;
                } else if (vf7Var != null) {
                    v03 = 553648127;
                } else {
                    v03 = etb.v0(etb.f8, profileActivity.A0);
                }
                int v07 = etb.v0(etb.z8, profileActivity.A0);
                aVar2 = ((e) profileActivity).actionBar;
                aVar2.K(gl.S0(f, 1.0f, v03, v07), false);
                profileActivity.d1.invalidate();
                if (profileActivity.y != null) {
                    vf7 vf7Var2 = profileActivity.n6;
                    if (vf7Var2 != null) {
                        int g = vf7Var2.g();
                        boolean o = profileActivity.n6.o(etb.I.o());
                        vf7 vf7Var3 = profileActivity.n6;
                        if (o) {
                            i = vf7Var3.k();
                        } else {
                            i = vf7Var3.i();
                        }
                        int f3 = yn2.f(0.4f, g, i);
                        if (etb.I.o()) {
                            f2 = -0.1f;
                        } else {
                            f2 = -0.08f;
                        }
                        v04 = etb.a(0.1f, f2, f3);
                    } else {
                        v04 = etb.v0(etb.qi, profileActivity.A0);
                    }
                    profileActivity.y.setColorFilter(gl.S0(f, 1.0f, v04, etb.v0(i3, profileActivity.A0)), PorterDuff.Mode.MULTIPLY);
                }
                if (profileActivity.I != null) {
                    if (profileActivity.n6 == null) {
                        i2 = etb.v0(etb.ri, profileActivity.A0);
                    }
                    profileActivity.I.setColorFilter(gl.S0(f, 1.0f, i2, etb.v0(etb.d6, profileActivity.A0)), PorterDuff.Mode.MULTIPLY);
                }
                if (profileActivity.E != null) {
                    profileActivity.E.setColorFilter(gl.S0(f, 1.0f, etb.v0(etb.qi, profileActivity.A0), etb.v0(i3, profileActivity.A0)), PorterDuff.Mode.MULTIPLY);
                }
                profileActivity.M3();
                rw8 rw8Var = profileActivity.p0;
                int i4 = rw8.r;
                ProfileActivity profileActivity3 = rw8Var.n;
                if (profileActivity3.M0) {
                    sqaVar = profileActivity3.Q0;
                } else if (profileActivity3.O0) {
                    sqaVar = profileActivity3.S0;
                } else {
                    sqaVar = profileActivity3.U0;
                    if (sqaVar == null) {
                        sqaVar = null;
                    }
                }
                if (sqaVar != null) {
                    if (profileActivity.N0 || profileActivity.O0 || profileActivity.M0) {
                        profileActivity.P2(0, profileActivity.D1(), true);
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
