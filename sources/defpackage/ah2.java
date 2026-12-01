package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
public final class ah2 extends pb9 {
    public final Context c;
    public final eh2 d;

    public ah2(eh2 eh2Var, Context context) {
        this.d = eh2Var;
        this.c = context;
    }

    @Override
    public final void A(vc9 vc9Var) {
        View view = vc9Var.a;
        if (view instanceof rm6) {
            ((rm6) view).a();
        }
    }

    @Override
    public final boolean D(defpackage.vc9 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ah2.D(vc9):boolean");
    }

    public final TLObject E(int i) {
        eh2 eh2Var = this.d;
        int i2 = eh2Var.E0;
        if (i >= i2 && i < eh2Var.F0) {
            return (TLObject) eh2Var.F.get(i - i2);
        }
        int i3 = eh2Var.U0;
        if (i >= i3 && i < eh2Var.V0) {
            return (TLObject) eh2Var.H.get(i - i3);
        }
        int i4 = eh2Var.X0;
        if (i >= i4 && i < eh2Var.Y0) {
            return (TLObject) eh2Var.G.get(i - i4);
        }
        return null;
    }

    @Override
    public final int b() {
        return this.d.d1;
    }

    @Override
    public final int d(int i) {
        eh2 eh2Var = this.d;
        if (i != eh2Var.z0 && i != eh2Var.A0 && i != eh2Var.v0 && i != eh2Var.t0) {
            if (i < eh2Var.E0 || i >= eh2Var.F0) {
                if (i < eh2Var.X0 || i >= eh2Var.Y0) {
                    if (i < eh2Var.U0 || i >= eh2Var.V0) {
                        if (i != eh2Var.C0 && i != eh2Var.G0 && i != eh2Var.H0) {
                            if (i != eh2Var.D0 && i != eh2Var.S && i != eh2Var.N0 && i != eh2Var.s0 && i != eh2Var.p0) {
                                if (i != eh2Var.b1 && i != eh2Var.P0 && i != eh2Var.R0 && i != eh2Var.u0 && i != eh2Var.y0 && i != eh2Var.K0 && i != eh2Var.M0 && i != eh2Var.j1 && i != eh2Var.o0 && i != eh2Var.r0) {
                                    if (i == eh2Var.c1) {
                                        return 4;
                                    }
                                    if (i == eh2Var.B0) {
                                        return 6;
                                    }
                                    if (i != eh2Var.g0 && i != eh2Var.h0 && i != eh2Var.m0 && i != eh2Var.i0 && i != eh2Var.j0 && i != eh2Var.T && i != eh2Var.e0 && i != eh2Var.f0 && i != eh2Var.l0 && i != eh2Var.Q0) {
                                        if (i != eh2Var.Z0 && i != eh2Var.T0 && i != eh2Var.W0 && i != eh2Var.g1) {
                                            if (i == eh2Var.O0) {
                                                return 9;
                                            }
                                            if (i == eh2Var.a1) {
                                                return 10;
                                            }
                                            if (i == eh2Var.f1) {
                                                return 11;
                                            }
                                            if (i != eh2Var.x0 && i != eh2Var.J0 && i != eh2Var.L0) {
                                                if (eh2Var.p0(i)) {
                                                    return 13;
                                                }
                                                if (i == eh2Var.U) {
                                                    return 14;
                                                }
                                                if (i == eh2Var.S0) {
                                                    return 15;
                                                }
                                                if (i != eh2Var.h1 && i != eh2Var.i1 && i != eh2Var.n0) {
                                                    if (i == eh2Var.q0) {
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
    public final void t(defpackage.vc9 r25, int r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ah2.t(vc9, int):void");
    }

    @Override
    public final vc9 x(ViewGroup viewGroup, int i) {
        int i2;
        boolean z;
        vsb vsbVar;
        vra vraVar;
        vra vraVar2;
        int i3 = 2;
        int i4 = 0;
        Context context = this.c;
        eh2 eh2Var = this.d;
        switch (i) {
            case 0:
                int i5 = eh2Var.O;
                if (i5 != 0 && i5 != 3) {
                    i2 = 6;
                } else {
                    i2 = 7;
                }
                if (i5 == 0 || i5 == 3) {
                    i3 = 6;
                }
                if (eh2Var.e1 == 0) {
                    z = true;
                } else {
                    z = false;
                }
                rm6 rm6Var = new rm6(this.c, i2, i3, z, null);
                rm6Var.setDelegate(new zg2(this, (byte) 0));
                vraVar2 = rm6Var;
                vraVar = vraVar2;
                break;
            case 1:
                vraVar = new iqb(context);
                break;
            case 2:
                vraVar = new om6(context);
                break;
            case 3:
                vraVar = new lha(context, (jm9) null);
                break;
            case 4:
                iqb iqbVar = new iqb(context);
                if (eh2Var.s) {
                    iqbVar.setText(ue6.M0(2131747961, null));
                    vraVar = iqbVar;
                    break;
                } else if (eh2Var.w) {
                    iqbVar.setText(ue6.M0(2131747960, null));
                    vraVar = iqbVar;
                    break;
                } else {
                    iqbVar.setText(ue6.M0(2131747959, null));
                    vraVar = iqbVar;
                    break;
                }
            case 5:
                li5 li5Var = new li5(this.c, zsb.L6, 21, 11, false, null);
                li5Var.setHeight(43);
                vraVar2 = li5Var;
                vraVar = vraVar2;
                break;
            case 6:
                vraVar = new qrb(context);
                break;
            case 7:
            case 14:
                vraVar = new vpb(context);
                break;
            case 8:
                vsbVar = ((e) eh2Var).resourceProvider;
                View m85Var = new m85(26, vsbVar, context);
                m85Var.setBackground(null);
                vraVar = m85Var;
                break;
            case 9:
            default:
                vra vraVar3 = new vra(context, null);
                vraVar3.b(eh2Var.p1, null, ue6.M0(2131745025, "SlowmodeOff"), ue6.a0(null, null, 2131745024, 5), ue6.a0(null, null, 2131745024, 10), ue6.a0(null, null, 2131745024, 30), ue6.a0(null, null, 2131745026, 1), ue6.a0(null, null, 2131745026, 5), ue6.a0(null, null, 2131745026, 15), ue6.a0(null, null, 2131745029, 1));
                vraVar3.setCallback(new zg2(this, (byte) 1));
                vraVar = vraVar3;
                break;
            case 10:
                vraVar = new zd6(context, gl.M(40.0f), gl.M(120.0f));
                break;
            case 11:
                rm4 rm4Var = new rm4(context, null);
                rm4Var.setIsSingleCell(true);
                rm4Var.setViewType(6);
                rm4Var.x = false;
                rm4Var.setUseHeaderOffset(false);
                rm4Var.setPaddingLeft(gl.M(5.0f));
                hc9 hc9Var = new hc9(-1, -1);
                int M = gl.M(12.0f);
                ((ViewGroup.MarginLayoutParams) hc9Var).rightMargin = M;
                ((ViewGroup.MarginLayoutParams) hc9Var).leftMargin = M;
                ((ViewGroup.MarginLayoutParams) hc9Var).topMargin = gl.M(30.0f);
                rm4Var.setLayoutParams(hc9Var);
                vraVar = rm4Var;
                break;
            case 12:
                spb spbVar = new spb(23, eh2Var.getResourceProvider(), this.c, false, true);
                spbVar.w = (byte) 50;
                vraVar = spbVar;
                break;
            case 13:
                vh2 vh2Var = new vh2(this.c, 4, 21, false, eh2Var.getResourceProvider());
                vh2Var.getCheckBoxRound().setDrawBackgroundAsArc(14);
                vh2Var.getCheckBoxRound().b(zsb.V6, zsb.g7, zsb.k7);
                vh2Var.setEnabled(true);
                vraVar = vh2Var;
                break;
            case 15:
                vra vraVar4 = new vra(context, null);
                Drawable[] drawableArr = {eh2Var.getParentActivity().getDrawable(2131231937), eh2Var.getParentActivity().getDrawable(2131231938), eh2Var.getParentActivity().getDrawable(2131231938), eh2Var.getParentActivity().getDrawable(2131231938), eh2Var.getParentActivity().getDrawable(2131231938)};
                int i6 = eh2Var.s1;
                if (i6 > 0) {
                    i4 = i6 - 1;
                }
                vraVar4.b(i4, drawableArr, "1", "2", "3", "4", "5");
                vraVar4.setCallback(new zg2(this, (byte) 2));
                vraVar2 = vraVar4;
                vraVar = vraVar2;
                break;
            case 16:
                vraVar = new wpb(context, eh2Var.getResourceProvider());
                break;
            case 17:
                vraVar = new xra(context, eh2Var.getResourceProvider());
                break;
        }
        return new vc9(vraVar);
    }
}
