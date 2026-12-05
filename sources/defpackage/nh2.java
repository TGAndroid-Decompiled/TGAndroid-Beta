package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
public final class nh2 extends sd9 {
    public final Context c;
    public final rh2 d;

    public nh2(rh2 rh2Var, Context context) {
        this.d = rh2Var;
        this.c = context;
    }

    @Override
    public final void A(ue9 ue9Var) {
        View view = ue9Var.a;
        if (view instanceof wn6) {
            ((wn6) view).a();
        }
    }

    @Override
    public final boolean D(defpackage.ue9 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nh2.D(ue9):boolean");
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
    public final void t(defpackage.ue9 r25, int r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nh2.t(ue9, int):void");
    }

    @Override
    public final ue9 x(ViewGroup viewGroup, int i) {
        int i2;
        boolean z;
        hvb hvbVar;
        eua euaVar;
        eua euaVar2;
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
                wn6 wn6Var = new wn6(this.c, i2, i3, z, null);
                wn6Var.setDelegate(new mh2(this, (byte) 0));
                euaVar2 = wn6Var;
                euaVar = euaVar2;
                break;
            case 1:
                euaVar = new tsb(context);
                break;
            case 2:
                euaVar = new tn6(context);
                break;
            case 3:
                euaVar = new mja(context, (io9) null);
                break;
            case 4:
                tsb tsbVar = new tsb(context);
                if (rh2Var.s) {
                    tsbVar.setText(ag6.M0(2131747916, null));
                    euaVar = tsbVar;
                    break;
                } else if (rh2Var.w) {
                    tsbVar.setText(ag6.M0(2131747915, null));
                    euaVar = tsbVar;
                    break;
                } else {
                    tsbVar.setText(ag6.M0(2131747914, null));
                    euaVar = tsbVar;
                    break;
                }
            case 5:
                pj5 pj5Var = new pj5(this.c, lvb.L6, 21, 11, false, null);
                pj5Var.setHeight(43);
                euaVar2 = pj5Var;
                euaVar = euaVar2;
                break;
            case 6:
                euaVar = new bub(context);
                break;
            case 7:
            case 14:
                euaVar = new gsb(context);
                break;
            case 8:
                hvbVar = ((e) rh2Var).resourceProvider;
                View q95Var = new q95(26, hvbVar, context);
                q95Var.setBackground(null);
                euaVar = q95Var;
                break;
            case 9:
            default:
                eua euaVar3 = new eua(context, null);
                euaVar3.b(rh2Var.p1, null, ag6.M0(2131744977, "SlowmodeOff"), ag6.a0(null, null, 2131744976, 5), ag6.a0(null, null, 2131744976, 10), ag6.a0(null, null, 2131744976, 30), ag6.a0(null, null, 2131744978, 1), ag6.a0(null, null, 2131744978, 5), ag6.a0(null, null, 2131744978, 15), ag6.a0(null, null, 2131744981, 1));
                euaVar3.setCallback(new mh2(this, (byte) 1));
                euaVar = euaVar3;
                break;
            case 10:
                euaVar = new ff6(context, pl.M(40.0f), pl.M(120.0f));
                break;
            case 11:
                vn4 vn4Var = new vn4(context, null);
                vn4Var.setIsSingleCell(true);
                vn4Var.setViewType(6);
                vn4Var.x = false;
                vn4Var.setUseHeaderOffset(false);
                vn4Var.setPaddingLeft(pl.M(5.0f));
                ge9 ge9Var = new ge9(-1, -1);
                int M = pl.M(12.0f);
                ((ViewGroup.MarginLayoutParams) ge9Var).rightMargin = M;
                ((ViewGroup.MarginLayoutParams) ge9Var).leftMargin = M;
                ((ViewGroup.MarginLayoutParams) ge9Var).topMargin = pl.M(30.0f);
                vn4Var.setLayoutParams(ge9Var);
                euaVar = vn4Var;
                break;
            case 12:
                dsb dsbVar = new dsb(23, rh2Var.getResourceProvider(), this.c, false, true);
                dsbVar.w = (byte) 50;
                euaVar = dsbVar;
                break;
            case 13:
                ii2 ii2Var = new ii2(this.c, 4, 21, false, rh2Var.getResourceProvider());
                ii2Var.getCheckBoxRound().setDrawBackgroundAsArc(14);
                ii2Var.getCheckBoxRound().b(lvb.V6, lvb.g7, lvb.k7);
                ii2Var.setEnabled(true);
                euaVar = ii2Var;
                break;
            case 15:
                eua euaVar4 = new eua(context, null);
                Drawable[] drawableArr = {rh2Var.getParentActivity().getDrawable(2131231937), rh2Var.getParentActivity().getDrawable(2131231938), rh2Var.getParentActivity().getDrawable(2131231938), rh2Var.getParentActivity().getDrawable(2131231938), rh2Var.getParentActivity().getDrawable(2131231938)};
                int i6 = rh2Var.s1;
                if (i6 > 0) {
                    i4 = i6 - 1;
                }
                euaVar4.b(i4, drawableArr, "1", "2", "3", "4", "5");
                euaVar4.setCallback(new mh2(this, (byte) 2));
                euaVar2 = euaVar4;
                euaVar = euaVar2;
                break;
            case 16:
                euaVar = new hsb(context, rh2Var.getResourceProvider());
                break;
            case 17:
                euaVar = new gua(context, rh2Var.getResourceProvider());
                break;
        }
        return new ue9(euaVar);
    }
}
