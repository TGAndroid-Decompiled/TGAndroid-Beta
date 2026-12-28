package defpackage;

import android.content.Context;
import android.text.TextUtils;
import org.telegram.ui.ActionBar.e;
public final class bt1 extends r4a {
    public final byte M;
    public final uv7 N;

    public bt1(uv7 uv7Var, Context context, e eVar, int i, long j, wie wieVar, byte b) {
        super(context, eVar, i, j, wieVar);
        this.M = b;
        this.N = uv7Var;
    }

    @Override
    public final void b(boolean z) {
        byte b = this.M;
        uv7 uv7Var = this.N;
        switch (b) {
            case 0:
                yv1 yv1Var = (yv1) uv7Var;
                yv1Var.M5();
                yv1Var.K5();
                it1 it1Var = yv1Var.fc;
                if (it1Var != null) {
                    it1Var.setTranslationY(yv1Var.ca + getCurrentHeight());
                }
                if (z) {
                    yv1Var.ma = true;
                    yv1Var.hd();
                    return;
                }
                return;
            default:
                zoa zoaVar = ((uqa) uv7Var).z0;
                zoaVar.setAlpha(1.0f - this.I);
                zoaVar.setPivotX(zoaVar.getWidth() / 2.0f);
                zoaVar.setScaleX(((1.0f - this.I) * 0.2f) + 0.8f);
                zoaVar.setPivotY(nm.M(48.0f));
                zoaVar.setScaleY(((1.0f - this.I) * 0.2f) + 0.8f);
                return;
        }
    }

    @Override
    public final boolean f(id9 id9Var) {
        boolean z;
        int i;
        boolean z2;
        boolean z3;
        gpa gpaVar;
        boolean z4;
        byte b = this.M;
        uv7 uv7Var = this.N;
        switch (b) {
            case 0:
                yv1 yv1Var = (yv1) uv7Var;
                yv1Var.J3 = id9Var;
                if (id9Var != null) {
                    z = true;
                } else {
                    z = false;
                }
                yv1Var.K3 = z;
                if (id9Var == null) {
                    sy6 mediaDataController = yv1Var.getMediaDataController();
                    mediaDataController.c1.clear();
                    mediaDataController.d1.clear();
                    mediaDataController.e1.clear();
                    yv1Var.Wb(false);
                    yv1Var.Gd(0, 0, -1);
                }
                yv1Var.Jd();
                yv1Var.wd();
                yv1Var.M3 = yv1Var.o0.getSearchField().getText().toString();
                sy6 mediaDataController2 = yv1Var.getMediaDataController();
                String str = yv1Var.M3;
                long j = yv1Var.q6;
                long j2 = yv1Var.i7;
                i = ((e) yv1Var).classGuid;
                long j3 = yv1Var.w4;
                qzc qzcVar = yv1Var.H3;
                tub tubVar = yv1Var.I3;
                if (TextUtils.isEmpty(yv1Var.M3) && yv1Var.J3 == null) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                mediaDataController2.b2(str, j, j2, i, 0, j3, false, qzcVar, tubVar, z2, yv1Var.J3);
                nm.x1(yv1Var.o0.getSearchField());
                return true;
            default:
                uqa uqaVar = (uqa) uv7Var;
                r7 r7Var = uqaVar.e0;
                if (r7Var == null) {
                    return false;
                }
                uqaVar.N0 = id9Var;
                String obj = r7Var.getSearchField().getText().toString();
                if (obj.length() == 0 && uqaVar.N0 == null) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                uqaVar.L0 = z3;
                uqaVar.E1(false);
                int i2 = uqaVar.b0[0].y;
                if (i2 == 11) {
                    hqa hqaVar = uqaVar.L;
                    if (hqaVar != null) {
                        hqaVar.E(uqaVar.N0, obj);
                    }
                    nm.x1(r7Var.getSearchField());
                } else if (i2 == 12 && (gpaVar = uqaVar.M) != null) {
                    vh1 vh1Var = gpaVar.a;
                    bt1 bt1Var = vh1Var.H1;
                    if (bt1Var != null) {
                        bt1Var.e(id9Var, true);
                    }
                    if (TextUtils.isEmpty(vh1Var.M3) && vh1Var.J3 == null) {
                        z4 = false;
                    } else {
                        z4 = true;
                    }
                    vh1Var.L3 = z4;
                    vh1Var.v0 = z4;
                    vh1Var.fd(false);
                    vh1Var.Jd();
                }
                return true;
        }
    }

    @Override
    public final void h(boolean z) {
        int i;
        int i2;
        byte b = this.M;
        boolean z2 = false;
        uv7 uv7Var = this.N;
        switch (b) {
            case 0:
                super.h(z);
                yv1 yv1Var = (yv1) uv7Var;
                r7 r7Var = yv1Var.o0;
                if (r7Var != null && r7Var.w() && a() && yv1Var.N3 == null) {
                    z2 = true;
                }
                g(z2);
                return;
            default:
                super.h(z);
                uqa uqaVar = (uqa) uv7Var;
                bt1 bt1Var = uqaVar.A0;
                if (uqaVar.M0 && ((uqaVar.getSelectedTab() == 11 || uqaVar.getSelectedTab() == 12) && bt1Var.a())) {
                    z2 = true;
                }
                g(z2);
                r7 r7Var2 = uqaVar.d0;
                if (r7Var2 != null) {
                    if (a() && uqaVar.k1.getUserConfig().p()) {
                        i2 = 2131232458;
                    } else {
                        i2 = 2131232517;
                    }
                    sa9 sa9Var = r7Var2.y;
                    if (sa9Var != null && r7Var2.H != i2) {
                        if (z) {
                            r7Var2.H = i2;
                            nm.Q3(sa9Var, i2);
                        } else {
                            r7Var2.H = i2;
                            sa9Var.setImageResource(i2);
                        }
                    }
                }
                r7 r7Var3 = uqaVar.e0;
                if (r7Var3 != null) {
                    if (bt1Var != null && bt1Var.a() && uqaVar.getSelectedTab() == 11) {
                        i = 2131745430;
                    } else {
                        i = 2131745398;
                    }
                    r7Var3.setSearchFieldHint(ki6.M0(i, null));
                    return;
                }
                return;
        }
    }
}
