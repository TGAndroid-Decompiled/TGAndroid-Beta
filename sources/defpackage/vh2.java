package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
public final class vh2 extends xe9 {
    public final Context c;
    public final zh2 d;

    public vh2(zh2 zh2Var, Context context) {
        this.d = zh2Var;
        this.c = context;
    }

    @Override
    public final void A(zf9 zf9Var) {
        View view = zf9Var.a;
        if (view instanceof ip6) {
            ((ip6) view).a();
        }
    }

    @Override
    public final boolean D(defpackage.zf9 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vh2.D(zf9):boolean");
    }

    public final TLObject E(int i) {
        zh2 zh2Var = this.d;
        int i2 = zh2Var.E0;
        if (i >= i2 && i < zh2Var.F0) {
            return (TLObject) zh2Var.F.get(i - i2);
        }
        int i3 = zh2Var.U0;
        if (i >= i3 && i < zh2Var.V0) {
            return (TLObject) zh2Var.H.get(i - i3);
        }
        int i4 = zh2Var.X0;
        if (i >= i4 && i < zh2Var.Y0) {
            return (TLObject) zh2Var.G.get(i - i4);
        }
        return null;
    }

    @Override
    public final int b() {
        return this.d.d1;
    }

    @Override
    public final int d(int i) {
        zh2 zh2Var = this.d;
        if (i != zh2Var.z0 && i != zh2Var.A0 && i != zh2Var.v0 && i != zh2Var.t0) {
            if (i < zh2Var.E0 || i >= zh2Var.F0) {
                if (i < zh2Var.X0 || i >= zh2Var.Y0) {
                    if (i < zh2Var.U0 || i >= zh2Var.V0) {
                        if (i != zh2Var.C0 && i != zh2Var.G0 && i != zh2Var.H0) {
                            if (i != zh2Var.D0 && i != zh2Var.S && i != zh2Var.N0 && i != zh2Var.s0 && i != zh2Var.p0) {
                                if (i != zh2Var.b1 && i != zh2Var.P0 && i != zh2Var.R0 && i != zh2Var.u0 && i != zh2Var.y0 && i != zh2Var.K0 && i != zh2Var.M0 && i != zh2Var.j1 && i != zh2Var.o0 && i != zh2Var.r0) {
                                    if (i == zh2Var.c1) {
                                        return 4;
                                    }
                                    if (i == zh2Var.B0) {
                                        return 6;
                                    }
                                    if (i != zh2Var.g0 && i != zh2Var.h0 && i != zh2Var.m0 && i != zh2Var.i0 && i != zh2Var.j0 && i != zh2Var.T && i != zh2Var.e0 && i != zh2Var.f0 && i != zh2Var.l0 && i != zh2Var.Q0) {
                                        if (i != zh2Var.Z0 && i != zh2Var.T0 && i != zh2Var.W0 && i != zh2Var.g1) {
                                            if (i == zh2Var.O0) {
                                                return 9;
                                            }
                                            if (i == zh2Var.a1) {
                                                return 10;
                                            }
                                            if (i == zh2Var.f1) {
                                                return 11;
                                            }
                                            if (i != zh2Var.x0 && i != zh2Var.J0 && i != zh2Var.L0) {
                                                if (zh2Var.r0(i)) {
                                                    return 13;
                                                }
                                                if (i == zh2Var.U) {
                                                    return 14;
                                                }
                                                if (i == zh2Var.S0) {
                                                    return 15;
                                                }
                                                if (i != zh2Var.h1 && i != zh2Var.i1 && i != zh2Var.n0) {
                                                    if (i == zh2Var.q0) {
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
    public final void t(defpackage.zf9 r25, int r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vh2.t(zf9, int):void");
    }

    @Override
    public final zf9 x(ViewGroup viewGroup, int i) {
        int i2;
        boolean z;
        ewb ewbVar;
        eva evaVar;
        eva evaVar2;
        int i3 = 2;
        int i4 = 0;
        Context context = this.c;
        zh2 zh2Var = this.d;
        switch (i) {
            case 0:
                int i5 = zh2Var.O;
                if (i5 != 0 && i5 != 3) {
                    i2 = 6;
                } else {
                    i2 = 7;
                }
                if (i5 == 0 || i5 == 3) {
                    i3 = 6;
                }
                if (zh2Var.e1 == 0) {
                    z = true;
                } else {
                    z = false;
                }
                ip6 ip6Var = new ip6(this.c, i2, i3, z, null);
                ip6Var.setDelegate(new uh2(this, (byte) 0));
                evaVar2 = ip6Var;
                evaVar = evaVar2;
                break;
            case 1:
                evaVar = new rtb(context);
                break;
            case 2:
                evaVar = new fp6(context, null);
                break;
            case 3:
                evaVar = new mka(context, (gp9) null);
                break;
            case 4:
                rtb rtbVar = new rtb(context);
                if (zh2Var.s) {
                    rtbVar.setText(jh6.M0(2131747900, null));
                    evaVar = rtbVar;
                    break;
                } else if (zh2Var.w) {
                    rtbVar.setText(jh6.M0(2131747899, null));
                    evaVar = rtbVar;
                    break;
                } else {
                    rtbVar.setText(jh6.M0(2131747898, null));
                    evaVar = rtbVar;
                    break;
                }
            case 5:
                yk5 yk5Var = new yk5(this.c, jwb.L6, 21, 11, false, null);
                yk5Var.setHeight(43);
                evaVar2 = yk5Var;
                evaVar = evaVar2;
                break;
            case 6:
                evaVar = new avb(context);
                break;
            case 7:
            case 14:
                evaVar = new etb(context);
                break;
            case 8:
                ewbVar = ((e) zh2Var).resourceProvider;
                View ab5Var = new ab5(26, ewbVar, context);
                ab5Var.setBackground(null);
                evaVar = ab5Var;
                break;
            case 9:
            default:
                eva evaVar3 = new eva(context, null);
                evaVar3.b(zh2Var.p1, null, jh6.M0(2131744955, "SlowmodeOff"), jh6.a0(null, null, 2131744954, 5), jh6.a0(null, null, 2131744954, 10), jh6.a0(null, null, 2131744954, 30), jh6.a0(null, null, 2131744956, 1), jh6.a0(null, null, 2131744956, 5), jh6.a0(null, null, 2131744956, 15), jh6.a0(null, null, 2131744959, 1));
                evaVar3.setCallback(new uh2(this, (byte) 1));
                evaVar = evaVar3;
                break;
            case 10:
                evaVar = new og6(context, am.M(40.0f), am.M(120.0f));
                break;
            case 11:
                ao4 ao4Var = new ao4(context, null);
                ao4Var.setIsSingleCell(true);
                ao4Var.setViewType(6);
                ao4Var.x = false;
                ao4Var.setUseHeaderOffset(false);
                ao4Var.setPaddingLeft(am.M(5.0f));
                lf9 lf9Var = new lf9(-1, -1);
                int M = am.M(12.0f);
                ((ViewGroup.MarginLayoutParams) lf9Var).rightMargin = M;
                ((ViewGroup.MarginLayoutParams) lf9Var).leftMargin = M;
                ((ViewGroup.MarginLayoutParams) lf9Var).topMargin = am.M(30.0f);
                ao4Var.setLayoutParams(lf9Var);
                evaVar = ao4Var;
                break;
            case 12:
                btb btbVar = new btb(23, zh2Var.getResourceProvider(), this.c, false, true);
                btbVar.x = (byte) 50;
                evaVar = btbVar;
                break;
            case 13:
                ri2 ri2Var = new ri2(this.c, 4, 21, false, zh2Var.getResourceProvider());
                ri2Var.getCheckBoxRound().setDrawBackgroundAsArc(14);
                ri2Var.getCheckBoxRound().b(jwb.V6, jwb.g7, jwb.k7);
                ri2Var.setEnabled(true);
                evaVar = ri2Var;
                break;
            case 15:
                eva evaVar4 = new eva(context, null);
                Drawable[] drawableArr = {zh2Var.getParentActivity().getDrawable(2131231938), zh2Var.getParentActivity().getDrawable(2131231939), zh2Var.getParentActivity().getDrawable(2131231939), zh2Var.getParentActivity().getDrawable(2131231939), zh2Var.getParentActivity().getDrawable(2131231939)};
                int i6 = zh2Var.s1;
                if (i6 > 0) {
                    i4 = i6 - 1;
                }
                evaVar4.b(i4, drawableArr, "1", "2", "3", "4", "5");
                evaVar4.setCallback(new uh2(this, (byte) 2));
                evaVar2 = evaVar4;
                evaVar = evaVar2;
                break;
            case 16:
                evaVar = new ftb(context, zh2Var.getResourceProvider());
                break;
            case 17:
                evaVar = new gva(context, zh2Var.getResourceProvider());
                break;
        }
        return new zf9(evaVar);
    }
}
