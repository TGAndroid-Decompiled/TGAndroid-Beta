package defpackage;

import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class hy8 extends ro {
    public final byte b;
    public final ProfileActivity c;

    public hy8(ProfileActivity profileActivity, byte b) {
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
        xta xtaVar;
        int w04;
        int i;
        float f2;
        int G1;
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
                    profileActivity.N1();
                }
                profileActivity.d4();
                profileActivity.e4();
                fy8 fy8Var = profileActivity.r;
                if (fy8Var != null && !profileActivity.q2) {
                    Object tag = fy8Var.getTag();
                    if (tag instanceof Integer) {
                        G1 = profileActivity.G1(jwb.w0(((Integer) tag).intValue(), profileActivity.A0), Boolean.valueOf(profileActivity.K0[0]));
                    } else {
                        G1 = profileActivity.G1(jwb.w0(jwb.B8, profileActivity.A0), Boolean.TRUE);
                    }
                    fy8Var.setTextColor(vo2.f(f, G1, jwb.w0(jwb.Ej, profileActivity.A0)));
                }
                profileActivity.g4();
                gy8 gy8Var = profileActivity.v0;
                if (gy8Var != null) {
                    gy8Var.setActionBarActionMode(f);
                }
                f29 f29Var = profileActivity.w0;
                if (f29Var != null) {
                    f29Var.setActionBarActionMode(f);
                }
                profileActivity.d1.invalidate();
                int i2 = -1;
                if (profileActivity.F6 != null) {
                    w0 = -1;
                } else {
                    w0 = jwb.w0(jwb.ki, profileActivity.A0);
                }
                int i3 = jwb.Dj;
                int w05 = jwb.w0(i3, profileActivity.A0);
                int T0 = am.T0(f, 1.0f, w0, w05);
                profileActivity.f.setTextColor(T0);
                Drawable drawable = profileActivity.x;
                if (drawable != null) {
                    if (profileActivity.F6 != null) {
                        T0 = -1;
                    }
                    drawable.setColorFilter(T0, PorterDuff.Mode.MULTIPLY);
                }
                if (profileActivity.L != null) {
                    profileActivity.L.b(am.T0(f, 1.0f, jwb.w0(jwb.h8, profileActivity.A0), w05));
                }
                if (profileActivity.F6 != null) {
                    w02 = -1;
                } else {
                    w02 = jwb.w0(jwb.v8, profileActivity.A0);
                }
                int w06 = jwb.w0(jwb.y8, profileActivity.A0);
                aVar = ((e) profileActivity).actionBar;
                aVar.L(am.T0(f, 1.0f, w02, w06), false);
                ai7 ai7Var = profileActivity.F6;
                if (ai7Var != null) {
                    w03 = 1090519039;
                } else if (ai7Var != null) {
                    w03 = 553648127;
                } else {
                    w03 = jwb.w0(jwb.f8, profileActivity.A0);
                }
                int w07 = jwb.w0(jwb.z8, profileActivity.A0);
                aVar2 = ((e) profileActivity).actionBar;
                aVar2.K(am.T0(f, 1.0f, w03, w07), false);
                profileActivity.d1.invalidate();
                if (profileActivity.y != null) {
                    ai7 ai7Var2 = profileActivity.F6;
                    if (ai7Var2 != null) {
                        int g = ai7Var2.g();
                        boolean o = profileActivity.F6.o(jwb.I.o());
                        ai7 ai7Var3 = profileActivity.F6;
                        if (o) {
                            i = ai7Var3.k();
                        } else {
                            i = ai7Var3.i();
                        }
                        int f3 = vo2.f(0.4f, g, i);
                        if (jwb.I.o()) {
                            f2 = -0.1f;
                        } else {
                            f2 = -0.08f;
                        }
                        w04 = jwb.a(0.1f, f2, f3);
                    } else {
                        w04 = jwb.w0(jwb.oi, profileActivity.A0);
                    }
                    profileActivity.y.setColorFilter(am.T0(f, 1.0f, w04, jwb.w0(i3, profileActivity.A0)), PorterDuff.Mode.MULTIPLY);
                }
                if (profileActivity.I != null) {
                    if (profileActivity.F6 == null) {
                        i2 = jwb.w0(jwb.pi, profileActivity.A0);
                    }
                    profileActivity.I.setColorFilter(am.T0(f, 1.0f, i2, jwb.w0(jwb.d6, profileActivity.A0)), PorterDuff.Mode.MULTIPLY);
                }
                if (profileActivity.E != null) {
                    profileActivity.E.setColorFilter(am.T0(f, 1.0f, jwb.w0(jwb.oi, profileActivity.A0), jwb.w0(i3, profileActivity.A0)), PorterDuff.Mode.MULTIPLY);
                }
                profileActivity.X3();
                wz8 wz8Var = profileActivity.p0;
                int i4 = wz8.r;
                ProfileActivity profileActivity3 = wz8Var.n;
                if (profileActivity3.M0) {
                    xtaVar = profileActivity3.Q0;
                } else if (profileActivity3.O0) {
                    xtaVar = profileActivity3.S0;
                } else {
                    xtaVar = profileActivity3.U0;
                    if (xtaVar == null) {
                        xtaVar = null;
                    }
                }
                if (xtaVar != null) {
                    if (profileActivity.N0 || profileActivity.O0 || profileActivity.M0) {
                        profileActivity.a3(0, profileActivity.J1(), true);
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
