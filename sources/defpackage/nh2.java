package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
public final class nh2 extends lc9 {
    public final Context c;
    public final rh2 d;

    public nh2(rh2 rh2Var, Context context) {
        this.d = rh2Var;
        this.c = context;
    }

    @Override
    public final void A(pd9 pd9Var) {
        View view = pd9Var.a;
        if (view instanceof ln6) {
            ((ln6) view).a();
        }
    }

    @Override
    public final boolean D(defpackage.pd9 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nh2.D(pd9):boolean");
    }

    public final TLObject E(int i) {
        rh2 rh2Var = this.d;
        int i2 = rh2Var.E0;
        if (i >= i2 && i < rh2Var.F0) {
            return (TLObject) rh2Var.F.get(i - i2);
        }
        int i3 = rh2Var.U0;
        if (i >= i3 && i < rh2Var.V0) {
            return (TLObject) rh2Var.H.get(i - i3);
        }
        int i4 = rh2Var.X0;
        if (i >= i4 && i < rh2Var.Y0) {
            return (TLObject) rh2Var.G.get(i - i4);
        }
        return null;
    }

    @Override
    public final int b() {
        return this.d.d1;
    }

    @Override
    public final int d(int i) {
        rh2 rh2Var = this.d;
        if (i != rh2Var.z0 && i != rh2Var.A0 && i != rh2Var.v0 && i != rh2Var.t0) {
            if (i < rh2Var.E0 || i >= rh2Var.F0) {
                if (i < rh2Var.X0 || i >= rh2Var.Y0) {
                    if (i < rh2Var.U0 || i >= rh2Var.V0) {
                        if (i != rh2Var.C0 && i != rh2Var.G0 && i != rh2Var.H0) {
                            if (i != rh2Var.D0 && i != rh2Var.S && i != rh2Var.N0 && i != rh2Var.s0 && i != rh2Var.p0) {
                                if (i != rh2Var.b1 && i != rh2Var.P0 && i != rh2Var.R0 && i != rh2Var.u0 && i != rh2Var.y0 && i != rh2Var.K0 && i != rh2Var.M0 && i != rh2Var.j1 && i != rh2Var.o0 && i != rh2Var.r0) {
                                    if (i == rh2Var.c1) {
                                        return 4;
                                    }
                                    if (i == rh2Var.B0) {
                                        return 6;
                                    }
                                    if (i != rh2Var.g0 && i != rh2Var.h0 && i != rh2Var.m0 && i != rh2Var.i0 && i != rh2Var.j0 && i != rh2Var.T && i != rh2Var.e0 && i != rh2Var.f0 && i != rh2Var.l0 && i != rh2Var.Q0) {
                                        if (i != rh2Var.Z0 && i != rh2Var.T0 && i != rh2Var.W0 && i != rh2Var.g1) {
                                            if (i == rh2Var.O0) {
                                                return 9;
                                            }
                                            if (i == rh2Var.a1) {
                                                return 10;
                                            }
                                            if (i == rh2Var.f1) {
                                                return 11;
                                            }
                                            if (i != rh2Var.x0 && i != rh2Var.J0 && i != rh2Var.L0) {
                                                if (rh2Var.q0(i)) {
                                                    return 13;
                                                }
                                                if (i == rh2Var.U) {
                                                    return 14;
                                                }
                                                if (i == rh2Var.S0) {
                                                    return 15;
                                                }
                                                if (i != rh2Var.h1 && i != rh2Var.i1 && i != rh2Var.n0) {
                                                    if (i == rh2Var.q0) {
                                                        return 17;
                                                    }
                                                    return 0;
                                                }
                                                return 16;
                                            }
                                            return 12;
                                        }
                                        return 8;
                                    }
                                    return 7;
                                }
                                return 1;
                            }
                            return 5;
                        }
                        return 3;
                    }
                    return 0;
                }
                return 0;
            }
            return 0;
        }
        return 2;
    }

    @Override
    public final void t(defpackage.pd9 r25, int r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nh2.t(pd9, int):void");
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        int i2;
        boolean z;
        stb stbVar;
        ssa ssaVar;
        ssa ssaVar2;
        int i3 = 2;
        int i4 = 0;
        Context context = this.c;
        rh2 rh2Var = this.d;
        switch (i) {
            case 0:
                int i5 = rh2Var.O;
                if (i5 != 0 && i5 != 3) {
                    i2 = 6;
                } else {
                    i2 = 7;
                }
                if (i5 == 0 || i5 == 3) {
                    i3 = 6;
                }
                if (rh2Var.e1 == 0) {
                    z = true;
                } else {
                    z = false;
                }
                ln6 ln6Var = new ln6(this.c, i2, i3, z, null);
                ln6Var.setDelegate(new mh2(this, (byte) 0));
                ssaVar2 = ln6Var;
                ssaVar = ssaVar2;
                break;
            case 1:
                ssaVar = new grb(context);
                break;
            case 2:
                ssaVar = new in6(context);
                break;
            case 3:
                ssaVar = new fia(context, (dn9) null);
                break;
            case 4:
                grb grbVar = new grb(context);
                if (rh2Var.s) {
                    grbVar.setText(pf6.M0(2131747956, null));
                    ssaVar = grbVar;
                    break;
                } else if (rh2Var.w) {
                    grbVar.setText(pf6.M0(2131747955, null));
                    ssaVar = grbVar;
                    break;
                } else {
                    grbVar.setText(pf6.M0(2131747954, null));
                    ssaVar = grbVar;
                    break;
                }
            case 5:
                gj5 gj5Var = new gj5(this.c, xtb.L6, 21, 11, false, null);
                gj5Var.setHeight(43);
                ssaVar2 = gj5Var;
                ssaVar = ssaVar2;
                break;
            case 6:
                ssaVar = new osb(context);
                break;
            case 7:
            case 14:
                ssaVar = new tqb(context);
                break;
            case 8:
                stbVar = ((e) rh2Var).resourceProvider;
                View h95Var = new h95(26, stbVar, context);
                h95Var.setBackground(null);
                ssaVar = h95Var;
                break;
            case 9:
            default:
                ssa ssaVar3 = new ssa(context, null);
                ssaVar3.b(rh2Var.p1, null, pf6.M0(2131745020, "SlowmodeOff"), pf6.a0(null, null, 2131745019, 5), pf6.a0(null, null, 2131745019, 10), pf6.a0(null, null, 2131745019, 30), pf6.a0(null, null, 2131745021, 1), pf6.a0(null, null, 2131745021, 5), pf6.a0(null, null, 2131745021, 15), pf6.a0(null, null, 2131745024, 1));
                ssaVar3.setCallback(new mh2(this, (byte) 1));
                ssaVar = ssaVar3;
                break;
            case 10:
                ssaVar = new ue6(context, ol.M(40.0f), ol.M(120.0f));
                break;
            case 11:
                ln4 ln4Var = new ln4(context, null);
                ln4Var.setIsSingleCell(true);
                ln4Var.setViewType(6);
                ln4Var.x = false;
                ln4Var.setUseHeaderOffset(false);
                ln4Var.setPaddingLeft(ol.M(5.0f));
                bd9 bd9Var = new bd9(-1, -1);
                int M = ol.M(12.0f);
                ((ViewGroup.MarginLayoutParams) bd9Var).rightMargin = M;
                ((ViewGroup.MarginLayoutParams) bd9Var).leftMargin = M;
                ((ViewGroup.MarginLayoutParams) bd9Var).topMargin = ol.M(30.0f);
                ln4Var.setLayoutParams(bd9Var);
                ssaVar = ln4Var;
                break;
            case 12:
                qqb qqbVar = new qqb(23, rh2Var.getResourceProvider(), this.c, false, true);
                qqbVar.w = (byte) 50;
                ssaVar = qqbVar;
                break;
            case 13:
                ii2 ii2Var = new ii2(this.c, 4, 21, false, rh2Var.getResourceProvider());
                ii2Var.getCheckBoxRound().setDrawBackgroundAsArc(14);
                ii2Var.getCheckBoxRound().b(xtb.V6, xtb.g7, xtb.k7);
                ii2Var.setEnabled(true);
                ssaVar = ii2Var;
                break;
            case 15:
                ssa ssaVar4 = new ssa(context, null);
                Drawable[] drawableArr = {rh2Var.getParentActivity().getDrawable(2131231937), rh2Var.getParentActivity().getDrawable(2131231938), rh2Var.getParentActivity().getDrawable(2131231938), rh2Var.getParentActivity().getDrawable(2131231938), rh2Var.getParentActivity().getDrawable(2131231938)};
                int i6 = rh2Var.s1;
                if (i6 > 0) {
                    i4 = i6 - 1;
                }
                ssaVar4.b(i4, drawableArr, "1", "2", "3", "4", "5");
                ssaVar4.setCallback(new mh2(this, (byte) 2));
                ssaVar2 = ssaVar4;
                ssaVar = ssaVar2;
                break;
            case 16:
                ssaVar = new uqb(context, rh2Var.getResourceProvider());
                break;
            case 17:
                ssaVar = new usa(context, rh2Var.getResourceProvider());
                break;
        }
        return new pd9(ssaVar);
    }
}
