package defpackage;

import android.content.Context;
import android.text.TextUtils;
import org.telegram.ui.ActionBar.e;
public final class gs1 extends n0a {
    public final byte M;
    public final ss7 N;

    public gs1(ss7 ss7Var, Context context, e eVar, int i, long j, wue wueVar, byte b) {
        super(context, eVar, i, j, wueVar);
        this.M = b;
        this.N = ss7Var;
    }

    @Override
    public final void b(boolean z) {
        byte b = this.M;
        ss7 ss7Var = this.N;
        switch (b) {
            case 0:
                wu1 wu1Var = (wu1) ss7Var;
                wu1Var.M5();
                wu1Var.K5();
                ms1 ms1Var = wu1Var.fc;
                if (ms1Var != null) {
                    ms1Var.setTranslationY(wu1Var.ca + getCurrentHeight());
                }
                if (z) {
                    wu1Var.ma = true;
                    wu1Var.jd();
                    return;
                }
                return;
            default:
                eka ekaVar = ((tla) ss7Var).z0;
                ekaVar.setAlpha(1.0f - this.I);
                ekaVar.setPivotX(ekaVar.getWidth() / 2.0f);
                ekaVar.setScaleX(((1.0f - this.I) * 0.2f) + 0.8f);
                ekaVar.setPivotY(pm.M(48.0f));
                ekaVar.setScaleY(((1.0f - this.I) * 0.2f) + 0.8f);
                return;
        }
    }

    @Override
    public final boolean f(p99 p99Var) {
        boolean z;
        int i;
        boolean z2;
        boolean z3;
        kka kkaVar;
        boolean z4;
        byte b = this.M;
        ss7 ss7Var = this.N;
        switch (b) {
            case 0:
                wu1 wu1Var = (wu1) ss7Var;
                wu1Var.J3 = p99Var;
                if (p99Var != null) {
                    z = true;
                } else {
                    z = false;
                }
                wu1Var.K3 = z;
                if (p99Var == null) {
                    cw6 mediaDataController = wu1Var.getMediaDataController();
                    mediaDataController.c1.clear();
                    mediaDataController.d1.clear();
                    mediaDataController.e1.clear();
                    wu1Var.Wb(false);
                    wu1Var.Id(0, 0, -1);
                }
                wu1Var.Ld();
                wu1Var.yd();
                wu1Var.M3 = wu1Var.o0.getSearchField().getText().toString();
                cw6 mediaDataController2 = wu1Var.getMediaDataController();
                String str = wu1Var.M3;
                long j = wu1Var.q6;
                long j2 = wu1Var.i7;
                i = ((e) wu1Var).classGuid;
                long j3 = wu1Var.w4;
                s8d s8dVar = wu1Var.H3;
                iqb iqbVar = wu1Var.I3;
                if (TextUtils.isEmpty(wu1Var.M3) && wu1Var.J3 == null) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                mediaDataController2.b2(str, j, j2, i, 0, j3, false, s8dVar, iqbVar, z2, wu1Var.J3);
                pm.x1(wu1Var.o0.getSearchField());
                return true;
            default:
                tla tlaVar = (tla) ss7Var;
                t7 t7Var = tlaVar.e0;
                if (t7Var == null) {
                    return false;
                }
                tlaVar.N0 = p99Var;
                String obj = t7Var.getSearchField().getText().toString();
                if (obj.length() == 0 && tlaVar.N0 == null) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                tlaVar.L0 = z3;
                tlaVar.E1(false);
                int i2 = tlaVar.b0[0].y;
                if (i2 == 11) {
                    hla hlaVar = tlaVar.L;
                    if (hlaVar != null) {
                        hlaVar.E(tlaVar.N0, obj);
                    }
                    pm.x1(t7Var.getSearchField());
                } else if (i2 == 12 && (kkaVar = tlaVar.M) != null) {
                    hh1 hh1Var = kkaVar.a;
                    gs1 gs1Var = hh1Var.H1;
                    if (gs1Var != null) {
                        gs1Var.e(p99Var, true);
                    }
                    if (TextUtils.isEmpty(hh1Var.M3) && hh1Var.J3 == null) {
                        z4 = false;
                    } else {
                        z4 = true;
                    }
                    hh1Var.L3 = z4;
                    hh1Var.v0 = z4;
                    hh1Var.hd(false);
                    hh1Var.Ld();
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
        ss7 ss7Var = this.N;
        switch (b) {
            case 0:
                super.h(z);
                wu1 wu1Var = (wu1) ss7Var;
                t7 t7Var = wu1Var.o0;
                if (t7Var != null && t7Var.w() && a() && wu1Var.N3 == null) {
                    z2 = true;
                }
                g(z2);
                return;
            default:
                super.h(z);
                tla tlaVar = (tla) ss7Var;
                gs1 gs1Var = tlaVar.A0;
                if (tlaVar.M0 && ((tlaVar.getSelectedTab() == 11 || tlaVar.getSelectedTab() == 12) && gs1Var.a())) {
                    z2 = true;
                }
                g(z2);
                t7 t7Var2 = tlaVar.d0;
                if (t7Var2 != null) {
                    if (a() && tlaVar.k1.getUserConfig().p()) {
                        i2 = 2131232458;
                    } else {
                        i2 = 2131232517;
                    }
                    d79 d79Var = t7Var2.y;
                    if (d79Var != null && t7Var2.H != i2) {
                        if (z) {
                            t7Var2.H = i2;
                            pm.Q3(d79Var, i2);
                        } else {
                            t7Var2.H = i2;
                            d79Var.setImageResource(i2);
                        }
                    }
                }
                t7 t7Var3 = tlaVar.e0;
                if (t7Var3 != null) {
                    if (gs1Var != null && gs1Var.a() && tlaVar.getSelectedTab() == 11) {
                        i = 2131745397;
                    } else {
                        i = 2131745365;
                    }
                    t7Var3.setSearchFieldHint(rf6.M0(i, null));
                    return;
                }
                return;
        }
    }
}
