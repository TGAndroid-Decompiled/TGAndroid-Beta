package defpackage;

import android.content.Context;
import android.text.TextUtils;
import org.telegram.ui.ActionBar.e;
public final class dt1 extends m6a {
    public final byte M;
    public final ax7 N;

    public dt1(ax7 ax7Var, Context context, e eVar, int i, long j, ule uleVar, byte b) {
        super(context, eVar, i, j, uleVar);
        this.M = b;
        this.N = ax7Var;
    }

    @Override
    public final void b(boolean z) {
        byte b = this.M;
        ax7 ax7Var = this.N;
        switch (b) {
            case 0:
                yv1 yv1Var = (yv1) ax7Var;
                yv1Var.M5();
                yv1Var.K5();
                kt1 kt1Var = yv1Var.fc;
                if (kt1Var != null) {
                    kt1Var.setTranslationY(yv1Var.ca + getCurrentHeight());
                }
                if (z) {
                    yv1Var.ma = true;
                    yv1Var.jd();
                    return;
                }
                return;
            default:
                sqa sqaVar = ((nsa) ax7Var).z0;
                sqaVar.setAlpha(1.0f - this.I);
                sqaVar.setPivotX(sqaVar.getWidth() / 2.0f);
                sqaVar.setScaleX(((1.0f - this.I) * 0.2f) + 0.8f);
                sqaVar.setPivotY(nm.M(48.0f));
                sqaVar.setScaleY(((1.0f - this.I) * 0.2f) + 0.8f);
                return;
        }
    }

    @Override
    public final boolean f(af9 af9Var) {
        boolean z;
        int i;
        boolean z2;
        boolean z3;
        zqa zqaVar;
        boolean z4;
        byte b = this.M;
        ax7 ax7Var = this.N;
        switch (b) {
            case 0:
                yv1 yv1Var = (yv1) ax7Var;
                yv1Var.J3 = af9Var;
                if (af9Var != null) {
                    z = true;
                } else {
                    z = false;
                }
                yv1Var.K3 = z;
                if (af9Var == null) {
                    zz6 mediaDataController = yv1Var.getMediaDataController();
                    mediaDataController.c1.clear();
                    mediaDataController.d1.clear();
                    mediaDataController.e1.clear();
                    yv1Var.Wb(false);
                    yv1Var.Id(0, 0, -1);
                }
                yv1Var.Ld();
                yv1Var.yd();
                yv1Var.M3 = yv1Var.o0.getSearchField().getText().toString();
                zz6 mediaDataController2 = yv1Var.getMediaDataController();
                String str = yv1Var.M3;
                long j = yv1Var.q6;
                long j2 = yv1Var.i7;
                i = ((e) yv1Var).classGuid;
                long j3 = yv1Var.w4;
                k2d k2dVar = yv1Var.H3;
                bxb bxbVar = yv1Var.I3;
                if (TextUtils.isEmpty(yv1Var.M3) && yv1Var.J3 == null) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                mediaDataController2.b2(str, j, j2, i, 0, j3, false, k2dVar, bxbVar, z2, yv1Var.J3);
                nm.x1(yv1Var.o0.getSearchField());
                return true;
            default:
                nsa nsaVar = (nsa) ax7Var;
                r7 r7Var = nsaVar.e0;
                if (r7Var == null) {
                    return false;
                }
                nsaVar.N0 = af9Var;
                String obj = r7Var.getSearchField().getText().toString();
                if (obj.length() == 0 && nsaVar.N0 == null) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                nsaVar.L0 = z3;
                nsaVar.E1(false);
                int i2 = nsaVar.b0[0].y;
                if (i2 == 11) {
                    asa asaVar = nsaVar.L;
                    if (asaVar != null) {
                        asaVar.E(nsaVar.N0, obj);
                    }
                    nm.x1(r7Var.getSearchField());
                } else if (i2 == 12 && (zqaVar = nsaVar.M) != null) {
                    wh1 wh1Var = zqaVar.a;
                    dt1 dt1Var = wh1Var.H1;
                    if (dt1Var != null) {
                        dt1Var.e(af9Var, true);
                    }
                    if (TextUtils.isEmpty(wh1Var.M3) && wh1Var.J3 == null) {
                        z4 = false;
                    } else {
                        z4 = true;
                    }
                    wh1Var.L3 = z4;
                    wh1Var.v0 = z4;
                    wh1Var.hd(false);
                    wh1Var.Ld();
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
        ax7 ax7Var = this.N;
        switch (b) {
            case 0:
                super.h(z);
                yv1 yv1Var = (yv1) ax7Var;
                r7 r7Var = yv1Var.o0;
                if (r7Var != null && r7Var.w() && a() && yv1Var.N3 == null) {
                    z2 = true;
                }
                g(z2);
                return;
            default:
                super.h(z);
                nsa nsaVar = (nsa) ax7Var;
                dt1 dt1Var = nsaVar.A0;
                if (nsaVar.M0 && ((nsaVar.getSelectedTab() == 11 || nsaVar.getSelectedTab() == 12) && dt1Var.a())) {
                    z2 = true;
                }
                g(z2);
                r7 r7Var2 = nsaVar.d0;
                if (r7Var2 != null) {
                    if (a() && nsaVar.k1.getUserConfig().p()) {
                        i2 = 2131232458;
                    } else {
                        i2 = 2131232517;
                    }
                    lc9 lc9Var = r7Var2.y;
                    if (lc9Var != null && r7Var2.H != i2) {
                        if (z) {
                            r7Var2.H = i2;
                            nm.Q3(lc9Var, i2);
                        } else {
                            r7Var2.H = i2;
                            lc9Var.setImageResource(i2);
                        }
                    }
                }
                r7 r7Var3 = nsaVar.e0;
                if (r7Var3 != null) {
                    if (dt1Var != null && dt1Var.a() && nsaVar.getSelectedTab() == 11) {
                        i = 2131745397;
                    } else {
                        i = 2131745365;
                    }
                    r7Var3.setSearchFieldHint(fj6.M0(i, null));
                    return;
                }
                return;
        }
    }
}
