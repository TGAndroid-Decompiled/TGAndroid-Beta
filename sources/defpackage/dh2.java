package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
public final class dh2 extends t99 {
    public final Context c;
    public final hh2 d;

    public dh2(hh2 hh2Var, Context context) {
        this.d = hh2Var;
        this.c = context;
    }

    @Override
    public final void A(xa9 xa9Var) {
        View view = xa9Var.a;
        if (view instanceof ll6) {
            ((ll6) view).a();
        }
    }

    @Override
    public final boolean D(defpackage.xa9 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dh2.D(xa9):boolean");
    }

    public final TLObject E(int i) {
        hh2 hh2Var = this.d;
        int i2 = hh2Var.E0;
        if (i >= i2 && i < hh2Var.F0) {
            return (TLObject) hh2Var.F.get(i - i2);
        }
        int i3 = hh2Var.U0;
        if (i >= i3 && i < hh2Var.V0) {
            return (TLObject) hh2Var.H.get(i - i3);
        }
        int i4 = hh2Var.X0;
        if (i >= i4 && i < hh2Var.Y0) {
            return (TLObject) hh2Var.G.get(i - i4);
        }
        return null;
    }

    @Override
    public final int b() {
        return this.d.d1;
    }

    @Override
    public final int d(int i) {
        hh2 hh2Var = this.d;
        if (i != hh2Var.z0 && i != hh2Var.A0 && i != hh2Var.v0 && i != hh2Var.t0) {
            if (i < hh2Var.E0 || i >= hh2Var.F0) {
                if (i < hh2Var.X0 || i >= hh2Var.Y0) {
                    if (i < hh2Var.U0 || i >= hh2Var.V0) {
                        if (i != hh2Var.C0 && i != hh2Var.G0 && i != hh2Var.H0) {
                            if (i != hh2Var.D0 && i != hh2Var.S && i != hh2Var.N0 && i != hh2Var.s0 && i != hh2Var.p0) {
                                if (i != hh2Var.b1 && i != hh2Var.P0 && i != hh2Var.R0 && i != hh2Var.u0 && i != hh2Var.y0 && i != hh2Var.K0 && i != hh2Var.M0 && i != hh2Var.j1 && i != hh2Var.o0 && i != hh2Var.r0) {
                                    if (i == hh2Var.c1) {
                                        return 4;
                                    }
                                    if (i == hh2Var.B0) {
                                        return 6;
                                    }
                                    if (i != hh2Var.g0 && i != hh2Var.h0 && i != hh2Var.m0 && i != hh2Var.i0 && i != hh2Var.j0 && i != hh2Var.T && i != hh2Var.e0 && i != hh2Var.f0 && i != hh2Var.l0 && i != hh2Var.Q0) {
                                        if (i != hh2Var.Z0 && i != hh2Var.T0 && i != hh2Var.W0 && i != hh2Var.g1) {
                                            if (i == hh2Var.O0) {
                                                return 9;
                                            }
                                            if (i == hh2Var.a1) {
                                                return 10;
                                            }
                                            if (i == hh2Var.f1) {
                                                return 11;
                                            }
                                            if (i != hh2Var.x0 && i != hh2Var.J0 && i != hh2Var.L0) {
                                                if (hh2Var.q0(i)) {
                                                    return 13;
                                                }
                                                if (i == hh2Var.U) {
                                                    return 14;
                                                }
                                                if (i == hh2Var.S0) {
                                                    return 15;
                                                }
                                                if (i != hh2Var.h1 && i != hh2Var.i1 && i != hh2Var.n0) {
                                                    if (i == hh2Var.q0) {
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
    public final void t(defpackage.xa9 r25, int r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dh2.t(xa9, int):void");
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        int i2;
        boolean z;
        wqb wqbVar;
        upa upaVar;
        upa upaVar2;
        int i3 = 2;
        int i4 = 0;
        Context context = this.c;
        hh2 hh2Var = this.d;
        switch (i) {
            case 0:
                int i5 = hh2Var.O;
                if (i5 != 0 && i5 != 3) {
                    i2 = 6;
                } else {
                    i2 = 7;
                }
                if (i5 == 0 || i5 == 3) {
                    i3 = 6;
                }
                if (hh2Var.e1 == 0) {
                    z = true;
                } else {
                    z = false;
                }
                ll6 ll6Var = new ll6(this.c, i2, i3, z, null);
                ll6Var.setDelegate(new ch2(this, (byte) 0));
                upaVar2 = ll6Var;
                upaVar = upaVar2;
                break;
            case 1:
                upaVar = new job(context);
                break;
            case 2:
                upaVar = new il6(context);
                break;
            case 3:
                upaVar = new kfa(context, (mk9) null);
                break;
            case 4:
                job jobVar = new job(context);
                if (hh2Var.s) {
                    jobVar.setText(nd6.M0(2131747937, null));
                    upaVar = jobVar;
                    break;
                } else if (hh2Var.w) {
                    jobVar.setText(nd6.M0(2131747936, null));
                    upaVar = jobVar;
                    break;
                } else {
                    jobVar.setText(nd6.M0(2131747935, null));
                    upaVar = jobVar;
                    break;
                }
            case 5:
                fh5 fh5Var = new fh5(this.c, brb.L6, 21, 11, false, null);
                fh5Var.setHeight(43);
                upaVar2 = fh5Var;
                upaVar = upaVar2;
                break;
            case 6:
                upaVar = new rpb(context);
                break;
            case 7:
            case 14:
                upaVar = new wnb(context);
                break;
            case 8:
                wqbVar = ((e) hh2Var).resourceProvider;
                View h75Var = new h75(26, wqbVar, context);
                h75Var.setBackground(null);
                upaVar = h75Var;
                break;
            case 9:
            default:
                upa upaVar3 = new upa(context, null);
                upaVar3.b(hh2Var.p1, null, nd6.M0(2131745001, "SlowmodeOff"), nd6.a0(null, null, 2131745000, 5), nd6.a0(null, null, 2131745000, 10), nd6.a0(null, null, 2131745000, 30), nd6.a0(null, null, 2131745002, 1), nd6.a0(null, null, 2131745002, 5), nd6.a0(null, null, 2131745002, 15), nd6.a0(null, null, 2131745005, 1));
                upaVar3.setCallback(new ch2(this, (byte) 1));
                upaVar = upaVar3;
                break;
            case 10:
                upaVar = new tc6(context, hm.L(40.0f), hm.L(120.0f));
                break;
            case 11:
                xl4 xl4Var = new xl4(context, null);
                xl4Var.setIsSingleCell(true);
                xl4Var.setViewType(6);
                xl4Var.x = false;
                xl4Var.setUseHeaderOffset(false);
                xl4Var.setPaddingLeft(hm.L(5.0f));
                ja9 ja9Var = new ja9(-1, -1);
                int L = hm.L(12.0f);
                ((ViewGroup.MarginLayoutParams) ja9Var).rightMargin = L;
                ((ViewGroup.MarginLayoutParams) ja9Var).leftMargin = L;
                ((ViewGroup.MarginLayoutParams) ja9Var).topMargin = hm.L(30.0f);
                xl4Var.setLayoutParams(ja9Var);
                upaVar = xl4Var;
                break;
            case 12:
                tnb tnbVar = new tnb(23, hh2Var.getResourceProvider(), this.c, false, true);
                tnbVar.w = (byte) 50;
                upaVar = tnbVar;
                break;
            case 13:
                ai2 ai2Var = new ai2(this.c, 4, 21, false, hh2Var.getResourceProvider());
                ai2Var.getCheckBoxRound().setDrawBackgroundAsArc(14);
                ai2Var.getCheckBoxRound().b(brb.V6, brb.g7, brb.k7);
                ai2Var.setEnabled(true);
                upaVar = ai2Var;
                break;
            case 15:
                upa upaVar4 = new upa(context, null);
                Drawable[] drawableArr = {hh2Var.getParentActivity().getDrawable(2131231935), hh2Var.getParentActivity().getDrawable(2131231936), hh2Var.getParentActivity().getDrawable(2131231936), hh2Var.getParentActivity().getDrawable(2131231936), hh2Var.getParentActivity().getDrawable(2131231936)};
                int i6 = hh2Var.s1;
                if (i6 > 0) {
                    i4 = i6 - 1;
                }
                upaVar4.b(i4, drawableArr, "1", "2", "3", "4", "5");
                upaVar4.setCallback(new ch2(this, (byte) 2));
                upaVar2 = upaVar4;
                upaVar = upaVar2;
                break;
            case 16:
                upaVar = new xnb(context, hh2Var.getResourceProvider());
                break;
            case 17:
                upaVar = new xpa(context, hh2Var.getResourceProvider());
                break;
        }
        return new xa9(upaVar);
    }
}
