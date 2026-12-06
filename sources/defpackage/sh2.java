package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
public final class sh2 extends be9 {
    public final Context c;
    public final wh2 d;

    public sh2(wh2 wh2Var, Context context) {
        this.d = wh2Var;
        this.c = context;
    }

    @Override
    public final void A(ef9 ef9Var) {
        View view = ef9Var.a;
        if (view instanceof co6) {
            ((co6) view).a();
        }
    }

    @Override
    public final boolean D(defpackage.ef9 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sh2.D(ef9):boolean");
    }

    public final TLObject E(int i) {
        wh2 wh2Var = this.d;
        int i2 = wh2Var.E0;
        if (i >= i2 && i < wh2Var.F0) {
            return (TLObject) wh2Var.F.get(i - i2);
        }
        int i3 = wh2Var.U0;
        if (i >= i3 && i < wh2Var.V0) {
            return (TLObject) wh2Var.H.get(i - i3);
        }
        int i4 = wh2Var.X0;
        if (i >= i4 && i < wh2Var.Y0) {
            return (TLObject) wh2Var.G.get(i - i4);
        }
        return null;
    }

    @Override
    public final int b() {
        return this.d.d1;
    }

    @Override
    public final int d(int i) {
        wh2 wh2Var = this.d;
        if (i != wh2Var.z0 && i != wh2Var.A0 && i != wh2Var.v0 && i != wh2Var.t0) {
            if (i < wh2Var.E0 || i >= wh2Var.F0) {
                if (i < wh2Var.X0 || i >= wh2Var.Y0) {
                    if (i < wh2Var.U0 || i >= wh2Var.V0) {
                        if (i != wh2Var.C0 && i != wh2Var.G0 && i != wh2Var.H0) {
                            if (i != wh2Var.D0 && i != wh2Var.S && i != wh2Var.N0 && i != wh2Var.s0 && i != wh2Var.p0) {
                                if (i != wh2Var.b1 && i != wh2Var.P0 && i != wh2Var.R0 && i != wh2Var.u0 && i != wh2Var.y0 && i != wh2Var.K0 && i != wh2Var.M0 && i != wh2Var.j1 && i != wh2Var.o0 && i != wh2Var.r0) {
                                    if (i == wh2Var.c1) {
                                        return 4;
                                    }
                                    if (i == wh2Var.B0) {
                                        return 6;
                                    }
                                    if (i != wh2Var.g0 && i != wh2Var.h0 && i != wh2Var.m0 && i != wh2Var.i0 && i != wh2Var.j0 && i != wh2Var.T && i != wh2Var.e0 && i != wh2Var.f0 && i != wh2Var.l0 && i != wh2Var.Q0) {
                                        if (i != wh2Var.Z0 && i != wh2Var.T0 && i != wh2Var.W0 && i != wh2Var.g1) {
                                            if (i == wh2Var.O0) {
                                                return 9;
                                            }
                                            if (i == wh2Var.a1) {
                                                return 10;
                                            }
                                            if (i == wh2Var.f1) {
                                                return 11;
                                            }
                                            if (i != wh2Var.x0 && i != wh2Var.J0 && i != wh2Var.L0) {
                                                if (wh2Var.q0(i)) {
                                                    return 13;
                                                }
                                                if (i == wh2Var.U) {
                                                    return 14;
                                                }
                                                if (i == wh2Var.S0) {
                                                    return 15;
                                                }
                                                if (i != wh2Var.h1 && i != wh2Var.i1 && i != wh2Var.n0) {
                                                    if (i == wh2Var.q0) {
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
    public final void t(defpackage.ef9 r25, int r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sh2.t(ef9, int):void");
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        int i2;
        boolean z;
        nvb nvbVar;
        nua nuaVar;
        nua nuaVar2;
        int i3 = 2;
        int i4 = 0;
        Context context = this.c;
        wh2 wh2Var = this.d;
        switch (i) {
            case 0:
                int i5 = wh2Var.O;
                if (i5 != 0 && i5 != 3) {
                    i2 = 6;
                } else {
                    i2 = 7;
                }
                if (i5 == 0 || i5 == 3) {
                    i3 = 6;
                }
                if (wh2Var.e1 == 0) {
                    z = true;
                } else {
                    z = false;
                }
                co6 co6Var = new co6(this.c, i2, i3, z, null);
                co6Var.setDelegate(new rh2(this, (byte) 0));
                nuaVar2 = co6Var;
                nuaVar = nuaVar2;
                break;
            case 1:
                nuaVar = new atb(context);
                break;
            case 2:
                nuaVar = new zn6(context, null);
                break;
            case 3:
                nuaVar = new xja(context, (to9) null);
                break;
            case 4:
                atb atbVar = new atb(context);
                if (wh2Var.s) {
                    atbVar.setText(fg6.M0(2131747917, null));
                    nuaVar = atbVar;
                    break;
                } else if (wh2Var.w) {
                    atbVar.setText(fg6.M0(2131747916, null));
                    nuaVar = atbVar;
                    break;
                } else {
                    atbVar.setText(fg6.M0(2131747915, null));
                    nuaVar = atbVar;
                    break;
                }
            case 5:
                vj5 vj5Var = new vj5(this.c, svb.L6, 21, 11, false, null);
                vj5Var.setHeight(43);
                nuaVar2 = vj5Var;
                nuaVar = nuaVar2;
                break;
            case 6:
                nuaVar = new iub(context);
                break;
            case 7:
            case 14:
                nuaVar = new nsb(context);
                break;
            case 8:
                nvbVar = ((e) wh2Var).resourceProvider;
                View w95Var = new w95(26, nvbVar, context);
                w95Var.setBackground(null);
                nuaVar = w95Var;
                break;
            case 9:
            default:
                nua nuaVar3 = new nua(context, null);
                nuaVar3.b(wh2Var.p1, null, fg6.M0(2131744978, "SlowmodeOff"), fg6.a0(null, null, 2131744977, 5), fg6.a0(null, null, 2131744977, 10), fg6.a0(null, null, 2131744977, 30), fg6.a0(null, null, 2131744979, 1), fg6.a0(null, null, 2131744979, 5), fg6.a0(null, null, 2131744979, 15), fg6.a0(null, null, 2131744982, 1));
                nuaVar3.setCallback(new rh2(this, (byte) 1));
                nuaVar = nuaVar3;
                break;
            case 10:
                nuaVar = new kf6(context, ul.M(40.0f), ul.M(120.0f));
                break;
            case 11:
                wn4 wn4Var = new wn4(context, null);
                wn4Var.setIsSingleCell(true);
                wn4Var.setViewType(6);
                wn4Var.x = false;
                wn4Var.setUseHeaderOffset(false);
                wn4Var.setPaddingLeft(ul.M(5.0f));
                qe9 qe9Var = new qe9(-1, -1);
                int M = ul.M(12.0f);
                ((ViewGroup.MarginLayoutParams) qe9Var).rightMargin = M;
                ((ViewGroup.MarginLayoutParams) qe9Var).leftMargin = M;
                ((ViewGroup.MarginLayoutParams) qe9Var).topMargin = ul.M(30.0f);
                wn4Var.setLayoutParams(qe9Var);
                nuaVar = wn4Var;
                break;
            case 12:
                ksb ksbVar = new ksb(23, wh2Var.getResourceProvider(), this.c, false, true);
                ksbVar.w = (byte) 50;
                nuaVar = ksbVar;
                break;
            case 13:
                ni2 ni2Var = new ni2(this.c, 4, 21, false, wh2Var.getResourceProvider());
                ni2Var.getCheckBoxRound().setDrawBackgroundAsArc(14);
                ni2Var.getCheckBoxRound().b(svb.V6, svb.g7, svb.k7);
                ni2Var.setEnabled(true);
                nuaVar = ni2Var;
                break;
            case 15:
                nua nuaVar4 = new nua(context, null);
                Drawable[] drawableArr = {wh2Var.getParentActivity().getDrawable(2131231937), wh2Var.getParentActivity().getDrawable(2131231938), wh2Var.getParentActivity().getDrawable(2131231938), wh2Var.getParentActivity().getDrawable(2131231938), wh2Var.getParentActivity().getDrawable(2131231938)};
                int i6 = wh2Var.s1;
                if (i6 > 0) {
                    i4 = i6 - 1;
                }
                nuaVar4.b(i4, drawableArr, "1", "2", "3", "4", "5");
                nuaVar4.setCallback(new rh2(this, (byte) 2));
                nuaVar2 = nuaVar4;
                nuaVar = nuaVar2;
                break;
            case 16:
                nuaVar = new osb(context, wh2Var.getResourceProvider());
                break;
            case 17:
                nuaVar = new pua(context, wh2Var.getResourceProvider());
                break;
        }
        return new ef9(nuaVar);
    }
}
