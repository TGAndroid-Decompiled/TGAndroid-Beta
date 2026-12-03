package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
public final class nh2 extends kc9 {
    public final Context c;
    public final rh2 d;

    public nh2(rh2 rh2Var, Context context) {
        this.d = rh2Var;
        this.c = context;
    }

    @Override
    public final void A(od9 od9Var) {
        View view = od9Var.a;
        if (view instanceof kn6) {
            ((kn6) view).a();
        }
    }

    @Override
    public final boolean D(defpackage.od9 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nh2.D(od9):boolean");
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
    public final void t(defpackage.od9 r25, int r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nh2.t(od9, int):void");
    }

    @Override
    public final od9 x(ViewGroup viewGroup, int i) {
        int i2;
        boolean z;
        rtb rtbVar;
        rsa rsaVar;
        rsa rsaVar2;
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
                kn6 kn6Var = new kn6(this.c, i2, i3, z, null);
                kn6Var.setDelegate(new mh2(this, (byte) 0));
                rsaVar2 = kn6Var;
                rsaVar = rsaVar2;
                break;
            case 1:
                rsaVar = new frb(context);
                break;
            case 2:
                rsaVar = new hn6(context);
                break;
            case 3:
                rsaVar = new eia(context, (cn9) null);
                break;
            case 4:
                frb frbVar = new frb(context);
                if (rh2Var.s) {
                    frbVar.setText(of6.M0(2131747956, null));
                    rsaVar = frbVar;
                    break;
                } else if (rh2Var.w) {
                    frbVar.setText(of6.M0(2131747955, null));
                    rsaVar = frbVar;
                    break;
                } else {
                    frbVar.setText(of6.M0(2131747954, null));
                    rsaVar = frbVar;
                    break;
                }
            case 5:
                fj5 fj5Var = new fj5(this.c, wtb.L6, 21, 11, false, null);
                fj5Var.setHeight(43);
                rsaVar2 = fj5Var;
                rsaVar = rsaVar2;
                break;
            case 6:
                rsaVar = new nsb(context);
                break;
            case 7:
            case 14:
                rsaVar = new sqb(context);
                break;
            case 8:
                rtbVar = ((e) rh2Var).resourceProvider;
                View g95Var = new g95(26, rtbVar, context);
                g95Var.setBackground(null);
                rsaVar = g95Var;
                break;
            case 9:
            default:
                rsa rsaVar3 = new rsa(context, null);
                rsaVar3.b(rh2Var.p1, null, of6.M0(2131745020, "SlowmodeOff"), of6.a0(null, null, 2131745019, 5), of6.a0(null, null, 2131745019, 10), of6.a0(null, null, 2131745019, 30), of6.a0(null, null, 2131745021, 1), of6.a0(null, null, 2131745021, 5), of6.a0(null, null, 2131745021, 15), of6.a0(null, null, 2131745024, 1));
                rsaVar3.setCallback(new mh2(this, (byte) 1));
                rsaVar = rsaVar3;
                break;
            case 10:
                rsaVar = new te6(context, ol.M(40.0f), ol.M(120.0f));
                break;
            case 11:
                kn4 kn4Var = new kn4(context, null);
                kn4Var.setIsSingleCell(true);
                kn4Var.setViewType(6);
                kn4Var.x = false;
                kn4Var.setUseHeaderOffset(false);
                kn4Var.setPaddingLeft(ol.M(5.0f));
                ad9 ad9Var = new ad9(-1, -1);
                int M = ol.M(12.0f);
                ((ViewGroup.MarginLayoutParams) ad9Var).rightMargin = M;
                ((ViewGroup.MarginLayoutParams) ad9Var).leftMargin = M;
                ((ViewGroup.MarginLayoutParams) ad9Var).topMargin = ol.M(30.0f);
                kn4Var.setLayoutParams(ad9Var);
                rsaVar = kn4Var;
                break;
            case 12:
                pqb pqbVar = new pqb(23, rh2Var.getResourceProvider(), this.c, false, true);
                pqbVar.w = (byte) 50;
                rsaVar = pqbVar;
                break;
            case 13:
                ii2 ii2Var = new ii2(this.c, 4, 21, false, rh2Var.getResourceProvider());
                ii2Var.getCheckBoxRound().setDrawBackgroundAsArc(14);
                ii2Var.getCheckBoxRound().b(wtb.V6, wtb.g7, wtb.k7);
                ii2Var.setEnabled(true);
                rsaVar = ii2Var;
                break;
            case 15:
                rsa rsaVar4 = new rsa(context, null);
                Drawable[] drawableArr = {rh2Var.getParentActivity().getDrawable(2131231937), rh2Var.getParentActivity().getDrawable(2131231938), rh2Var.getParentActivity().getDrawable(2131231938), rh2Var.getParentActivity().getDrawable(2131231938), rh2Var.getParentActivity().getDrawable(2131231938)};
                int i6 = rh2Var.s1;
                if (i6 > 0) {
                    i4 = i6 - 1;
                }
                rsaVar4.b(i4, drawableArr, "1", "2", "3", "4", "5");
                rsaVar4.setCallback(new mh2(this, (byte) 2));
                rsaVar2 = rsaVar4;
                rsaVar = rsaVar2;
                break;
            case 16:
                rsaVar = new tqb(context, rh2Var.getResourceProvider());
                break;
            case 17:
                rsaVar = new tsa(context, rh2Var.getResourceProvider());
                break;
        }
        return new od9(rsaVar);
    }
}
