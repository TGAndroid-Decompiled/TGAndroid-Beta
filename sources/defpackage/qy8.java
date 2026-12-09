package defpackage;

import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class qy8 extends ro {
    public final byte b;
    public final ProfileActivity c;

    public qy8(ProfileActivity profileActivity, byte b) {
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
        y35 y35Var;
        int w0;
        int w02;
        a aVar;
        int w03;
        a aVar2;
        eua euaVar;
        int w04;
        int i;
        float f2;
        int F1;
        byte b = this.b;
        ProfileActivity profileActivity = this.c;
        switch (b) {
            case 0:
                ProfileActivity profileActivity2 = (ProfileActivity) obj;
                profileActivity.b1 = f;
                return;
            default:
                a aVar3 = (a) obj;
                if (profileActivity.n6 > 0.0f) {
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
                profileActivity.n6 = f;
                y35Var = ((e) profileActivity).glassEngine;
                y35Var.g();
                if (z3) {
                    profileActivity.M1();
                }
                profileActivity.c4();
                profileActivity.d4();
                oy8 oy8Var = profileActivity.r;
                if (oy8Var != null && !profileActivity.q2) {
                    Object tag = oy8Var.getTag();
                    if (tag instanceof Integer) {
                        F1 = profileActivity.F1(nwb.w0(((Integer) tag).intValue(), profileActivity.A0), Boolean.valueOf(profileActivity.K0[0]));
                    } else {
                        F1 = profileActivity.F1(nwb.w0(nwb.B8, profileActivity.A0), Boolean.TRUE);
                    }
                    oy8Var.setTextColor(vo2.f(f, F1, nwb.w0(nwb.Ej, profileActivity.A0)));
                }
                profileActivity.f4();
                py8 py8Var = profileActivity.v0;
                if (py8Var != null) {
                    py8Var.setActionBarActionMode(f);
                }
                q29 q29Var = profileActivity.w0;
                if (q29Var != null) {
                    q29Var.setActionBarActionMode(f);
                }
                profileActivity.d1.invalidate();
                int i2 = -1;
                if (profileActivity.F6 != null) {
                    w0 = -1;
                } else {
                    w0 = nwb.w0(nwb.ki, profileActivity.A0);
                }
                int i3 = nwb.Dj;
                int w05 = nwb.w0(i3, profileActivity.A0);
                int T0 = bm.T0(f, 1.0f, w0, w05);
                profileActivity.f.setTextColor(T0);
                Drawable drawable = profileActivity.x;
                if (drawable != null) {
                    if (profileActivity.F6 != null) {
                        T0 = -1;
                    }
                    drawable.setColorFilter(T0, PorterDuff.Mode.MULTIPLY);
                }
                if (profileActivity.L != null) {
                    profileActivity.L.b(bm.T0(f, 1.0f, nwb.w0(nwb.h8, profileActivity.A0), w05));
                }
                if (profileActivity.F6 != null) {
                    w02 = -1;
                } else {
                    w02 = nwb.w0(nwb.v8, profileActivity.A0);
                }
                int w06 = nwb.w0(nwb.y8, profileActivity.A0);
                aVar = ((e) profileActivity).actionBar;
                aVar.L(bm.T0(f, 1.0f, w02, w06), false);
                ni7 ni7Var = profileActivity.F6;
                if (ni7Var != null) {
                    w03 = 1090519039;
                } else if (ni7Var != null) {
                    w03 = 553648127;
                } else {
                    w03 = nwb.w0(nwb.f8, profileActivity.A0);
                }
                int w07 = nwb.w0(nwb.z8, profileActivity.A0);
                aVar2 = ((e) profileActivity).actionBar;
                aVar2.K(bm.T0(f, 1.0f, w03, w07), false);
                profileActivity.d1.invalidate();
                if (profileActivity.y != null) {
                    ni7 ni7Var2 = profileActivity.F6;
                    if (ni7Var2 != null) {
                        int g = ni7Var2.g();
                        boolean o = profileActivity.F6.o(nwb.I.o());
                        ni7 ni7Var3 = profileActivity.F6;
                        if (o) {
                            i = ni7Var3.k();
                        } else {
                            i = ni7Var3.i();
                        }
                        int f3 = vo2.f(0.4f, g, i);
                        if (nwb.I.o()) {
                            f2 = -0.1f;
                        } else {
                            f2 = -0.08f;
                        }
                        w04 = nwb.a(0.1f, f2, f3);
                    } else {
                        w04 = nwb.w0(nwb.oi, profileActivity.A0);
                    }
                    profileActivity.y.setColorFilter(bm.T0(f, 1.0f, w04, nwb.w0(i3, profileActivity.A0)), PorterDuff.Mode.MULTIPLY);
                }
                if (profileActivity.I != null) {
                    if (profileActivity.F6 == null) {
                        i2 = nwb.w0(nwb.pi, profileActivity.A0);
                    }
                    profileActivity.I.setColorFilter(bm.T0(f, 1.0f, i2, nwb.w0(nwb.d6, profileActivity.A0)), PorterDuff.Mode.MULTIPLY);
                }
                if (profileActivity.E != null) {
                    profileActivity.E.setColorFilter(bm.T0(f, 1.0f, nwb.w0(nwb.oi, profileActivity.A0), nwb.w0(i3, profileActivity.A0)), PorterDuff.Mode.MULTIPLY);
                }
                profileActivity.W3();
                g09 g09Var = profileActivity.p0;
                int i4 = g09.r;
                ProfileActivity profileActivity3 = g09Var.n;
                if (profileActivity3.M0) {
                    euaVar = profileActivity3.Q0;
                } else if (profileActivity3.O0) {
                    euaVar = profileActivity3.S0;
                } else {
                    euaVar = profileActivity3.U0;
                    if (euaVar == null) {
                        euaVar = null;
                    }
                }
                if (euaVar != null) {
                    if (profileActivity.N0 || profileActivity.O0 || profileActivity.M0) {
                        profileActivity.Z2(0, profileActivity.I1(), true);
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
                return Float.valueOf(profileActivity.n6);
        }
    }
}
