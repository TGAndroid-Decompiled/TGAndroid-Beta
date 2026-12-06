package defpackage;

import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class kx8 extends ko {
    public final byte b;
    public final ProfileActivity c;

    public kx8(ProfileActivity profileActivity, byte b) {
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
    public final void b(Object obj, float f) {
        boolean z;
        boolean z2;
        boolean z3;
        t25 t25Var;
        int w0;
        int w02;
        a aVar;
        int w03;
        a aVar2;
        hta htaVar;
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
                t25Var = ((e) profileActivity).glassEngine;
                t25Var.g();
                if (z3) {
                    profileActivity.M1();
                }
                profileActivity.c4();
                profileActivity.d4();
                ix8 ix8Var = profileActivity.r;
                if (ix8Var != null && !profileActivity.q2) {
                    Object tag = ix8Var.getTag();
                    if (tag instanceof Integer) {
                        F1 = profileActivity.F1(svb.w0(((Integer) tag).intValue(), profileActivity.A0), Boolean.valueOf(profileActivity.K0[0]));
                    } else {
                        F1 = profileActivity.F1(svb.w0(svb.B8, profileActivity.A0), Boolean.TRUE);
                    }
                    ix8Var.setTextColor(qo2.f(f, F1, svb.w0(svb.Ej, profileActivity.A0)));
                }
                profileActivity.f4();
                jx8 jx8Var = profileActivity.v0;
                if (jx8Var != null) {
                    jx8Var.setActionBarActionMode(f);
                }
                h19 h19Var = profileActivity.w0;
                if (h19Var != null) {
                    h19Var.setActionBarActionMode(f);
                }
                profileActivity.d1.invalidate();
                int i2 = -1;
                if (profileActivity.F6 != null) {
                    w0 = -1;
                } else {
                    w0 = svb.w0(svb.ki, profileActivity.A0);
                }
                int i3 = svb.Dj;
                int w05 = svb.w0(i3, profileActivity.A0);
                int S0 = ul.S0(f, 1.0f, w0, w05);
                profileActivity.f.setTextColor(S0);
                Drawable drawable = profileActivity.x;
                if (drawable != null) {
                    if (profileActivity.F6 != null) {
                        S0 = -1;
                    }
                    drawable.setColorFilter(S0, PorterDuff.Mode.MULTIPLY);
                }
                if (profileActivity.L != null) {
                    profileActivity.L.b(ul.S0(f, 1.0f, svb.w0(svb.h8, profileActivity.A0), w05));
                }
                if (profileActivity.F6 != null) {
                    w02 = -1;
                } else {
                    w02 = svb.w0(svb.v8, profileActivity.A0);
                }
                int w06 = svb.w0(svb.y8, profileActivity.A0);
                aVar = ((e) profileActivity).actionBar;
                aVar.L(ul.S0(f, 1.0f, w02, w06), false);
                gh7 gh7Var = profileActivity.F6;
                if (gh7Var != null) {
                    w03 = 1090519039;
                } else if (gh7Var != null) {
                    w03 = 553648127;
                } else {
                    w03 = svb.w0(svb.f8, profileActivity.A0);
                }
                int w07 = svb.w0(svb.z8, profileActivity.A0);
                aVar2 = ((e) profileActivity).actionBar;
                aVar2.K(ul.S0(f, 1.0f, w03, w07), false);
                profileActivity.d1.invalidate();
                if (profileActivity.y != null) {
                    gh7 gh7Var2 = profileActivity.F6;
                    if (gh7Var2 != null) {
                        int g = gh7Var2.g();
                        boolean o = profileActivity.F6.o(svb.I.o());
                        gh7 gh7Var3 = profileActivity.F6;
                        if (o) {
                            i = gh7Var3.k();
                        } else {
                            i = gh7Var3.i();
                        }
                        int f3 = qo2.f(0.4f, g, i);
                        if (svb.I.o()) {
                            f2 = -0.1f;
                        } else {
                            f2 = -0.08f;
                        }
                        w04 = svb.a(0.1f, f2, f3);
                    } else {
                        w04 = svb.w0(svb.oi, profileActivity.A0);
                    }
                    profileActivity.y.setColorFilter(ul.S0(f, 1.0f, w04, svb.w0(i3, profileActivity.A0)), PorterDuff.Mode.MULTIPLY);
                }
                if (profileActivity.I != null) {
                    if (profileActivity.F6 == null) {
                        i2 = svb.w0(svb.pi, profileActivity.A0);
                    }
                    profileActivity.I.setColorFilter(ul.S0(f, 1.0f, i2, svb.w0(svb.d6, profileActivity.A0)), PorterDuff.Mode.MULTIPLY);
                }
                if (profileActivity.E != null) {
                    profileActivity.E.setColorFilter(ul.S0(f, 1.0f, svb.w0(svb.oi, profileActivity.A0), svb.w0(i3, profileActivity.A0)), PorterDuff.Mode.MULTIPLY);
                }
                profileActivity.W3();
                xy8 xy8Var = profileActivity.p0;
                int i4 = xy8.r;
                ProfileActivity profileActivity3 = xy8Var.n;
                if (profileActivity3.M0) {
                    htaVar = profileActivity3.Q0;
                } else if (profileActivity3.O0) {
                    htaVar = profileActivity3.S0;
                } else {
                    htaVar = profileActivity3.U0;
                    if (htaVar == null) {
                        htaVar = null;
                    }
                }
                if (htaVar != null) {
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
