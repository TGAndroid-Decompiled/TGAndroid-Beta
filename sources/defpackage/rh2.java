package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
public final class rh2 extends bh9 {
    public final Context c;
    public final vh2 d;

    public rh2(vh2 vh2Var, Context context) {
        this.d = vh2Var;
        this.c = context;
    }

    @Override
    public final void A(ci9 ci9Var) {
        View view = ci9Var.a;
        if (view instanceof fr6) {
            ((fr6) view).a();
        }
    }

    @Override
    public final boolean D(defpackage.ci9 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rh2.D(ci9):boolean");
    }

    public final TLObject E(int i) {
        vh2 vh2Var = this.d;
        int i2 = vh2Var.H0;
        if (i >= i2 && i < vh2Var.I0) {
            return (TLObject) vh2Var.I.get(i - i2);
        }
        int i3 = vh2Var.X0;
        if (i >= i3 && i < vh2Var.Y0) {
            return (TLObject) vh2Var.K.get(i - i3);
        }
        int i4 = vh2Var.a1;
        if (i >= i4 && i < vh2Var.b1) {
            return (TLObject) vh2Var.J.get(i - i4);
        }
        return null;
    }

    @Override
    public final int b() {
        return this.d.g1;
    }

    @Override
    public final int d(int i) {
        vh2 vh2Var = this.d;
        if (i != vh2Var.C0 && i != vh2Var.D0 && i != vh2Var.y0 && i != vh2Var.w0) {
            if (i < vh2Var.H0 || i >= vh2Var.I0) {
                if (i < vh2Var.a1 || i >= vh2Var.b1) {
                    if (i < vh2Var.X0 || i >= vh2Var.Y0) {
                        if (i != vh2Var.F0 && i != vh2Var.J0 && i != vh2Var.K0) {
                            if (i != vh2Var.G0 && i != vh2Var.V && i != vh2Var.Q0 && i != vh2Var.v0 && i != vh2Var.s0) {
                                if (i != vh2Var.e1 && i != vh2Var.S0 && i != vh2Var.U0 && i != vh2Var.x0 && i != vh2Var.B0 && i != vh2Var.N0 && i != vh2Var.P0 && i != vh2Var.m1 && i != vh2Var.r0 && i != vh2Var.u0) {
                                    if (i == vh2Var.f1) {
                                        return 4;
                                    }
                                    if (i == vh2Var.E0) {
                                        return 6;
                                    }
                                    if (i != vh2Var.j0 && i != vh2Var.k0 && i != vh2Var.p0 && i != vh2Var.l0 && i != vh2Var.m0 && i != vh2Var.W && i != vh2Var.h0 && i != vh2Var.i0 && i != vh2Var.o0 && i != vh2Var.T0) {
                                        if (i != vh2Var.c1 && i != vh2Var.W0 && i != vh2Var.Z0 && i != vh2Var.j1) {
                                            if (i == vh2Var.R0) {
                                                return 9;
                                            }
                                            if (i == vh2Var.d1) {
                                                return 10;
                                            }
                                            if (i == vh2Var.i1) {
                                                return 11;
                                            }
                                            if (i != vh2Var.A0 && i != vh2Var.M0 && i != vh2Var.O0) {
                                                if (vh2Var.y0(i)) {
                                                    return 13;
                                                }
                                                if (i == vh2Var.X) {
                                                    return 14;
                                                }
                                                if (i == vh2Var.V0) {
                                                    return 15;
                                                }
                                                if (i != vh2Var.k1 && i != vh2Var.l1 && i != vh2Var.q0) {
                                                    if (i == vh2Var.t0) {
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
    public final void t(defpackage.ci9 r24, int r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rh2.t(ci9, int):void");
    }

    @Override
    public final ci9 x(ViewGroup viewGroup, int i) {
        int i2;
        boolean z;
        ule uleVar;
        xwa xwaVar;
        xwa xwaVar2;
        int i3 = 2;
        int i4 = 0;
        Context context = this.c;
        vh2 vh2Var = this.d;
        switch (i) {
            case 0:
                int i5 = vh2Var.R;
                if (i5 != 0 && i5 != 3) {
                    i2 = 6;
                } else {
                    i2 = 7;
                }
                if (i5 == 0 || i5 == 3) {
                    i3 = 6;
                }
                if (vh2Var.h1 == 0) {
                    z = true;
                } else {
                    z = false;
                }
                fr6 fr6Var = new fr6(i2, i3, null, this.c, z);
                fr6Var.setDelegate(new qh2(this, (byte) 0));
                xwaVar2 = fr6Var;
                xwaVar = xwaVar2;
                break;
            case 1:
                xwaVar = new fje(context);
                break;
            case 2:
                xwaVar = new br6(context, null);
                break;
            case 3:
                xwaVar = new tma(context, (y69) null);
                break;
            case 4:
                fje fjeVar = new fje(context);
                if (vh2Var.s) {
                    fjeVar.setText(fj6.M0(2131747774, null));
                    xwaVar = fjeVar;
                    break;
                } else if (vh2Var.w) {
                    fjeVar.setText(fj6.M0(2131747773, null));
                    xwaVar = fjeVar;
                    break;
                } else {
                    fjeVar.setText(fj6.M0(2131747772, null));
                    xwaVar = fjeVar;
                    break;
                }
            case 5:
                bm5 bm5Var = new bm5(this.c, yle.F6, 21, 11, false, null);
                bm5Var.setHeight(43);
                xwaVar2 = bm5Var;
                xwaVar = xwaVar2;
                break;
            case 6:
                xwaVar = new nke(context);
                break;
            case 7:
            case 14:
                xwaVar = new sie(context);
                break;
            case 8:
                uleVar = ((e) vh2Var).resourceProvider;
                View kd5Var = new kd5(26, uleVar, context);
                kd5Var.setBackground(null);
                xwaVar = kd5Var;
                break;
            case 9:
            default:
                xwa xwaVar3 = new xwa(context, null);
                xwaVar3.b(vh2Var.s1, null, fj6.M0(2131744799, "SlowmodeOff"), fj6.a0(null, null, 2131744798, 5), fj6.a0(null, null, 2131744798, 10), fj6.a0(null, null, 2131744798, 30), fj6.a0(null, null, 2131744800, 1), fj6.a0(null, null, 2131744800, 5), fj6.a0(null, null, 2131744800, 15), fj6.a0(null, null, 2131744803, 1));
                xwaVar3.setCallback(new qh2(this, (byte) 1));
                xwaVar = xwaVar3;
                break;
            case 10:
                xwaVar = new th6(context, nm.M(40.0f), nm.M(120.0f));
                break;
            case 11:
                lp4 lp4Var = new lp4(context, null);
                lp4Var.setIsSingleCell(true);
                lp4Var.setViewType(6);
                lp4Var.x = false;
                lp4Var.setUseHeaderOffset(false);
                lp4Var.setPaddingLeft(nm.M(5.0f));
                oh9 oh9Var = new oh9(-1, -1);
                int M = nm.M(12.0f);
                ((ViewGroup.MarginLayoutParams) oh9Var).rightMargin = M;
                ((ViewGroup.MarginLayoutParams) oh9Var).leftMargin = M;
                ((ViewGroup.MarginLayoutParams) oh9Var).topMargin = nm.M(30.0f);
                lp4Var.setLayoutParams(oh9Var);
                xwaVar = lp4Var;
                break;
            case 12:
                pie pieVar = new pie(23, vh2Var.getResourceProvider(), this.c, false, true);
                pieVar.x = (byte) 50;
                xwaVar = pieVar;
                break;
            case 13:
                oi2 oi2Var = new oi2(4, 21, vh2Var.getResourceProvider(), this.c, false);
                oi2Var.getCheckBoxRound().setDrawBackgroundAsArc(14);
                oi2Var.getCheckBoxRound().b(yle.P6, yle.a7, yle.e7);
                oi2Var.setEnabled(true);
                xwaVar = oi2Var;
                break;
            case 15:
                xwa xwaVar4 = new xwa(context, null);
                Drawable[] drawableArr = {vh2Var.getParentActivity().getDrawable(2131231943), vh2Var.getParentActivity().getDrawable(2131231944), vh2Var.getParentActivity().getDrawable(2131231944), vh2Var.getParentActivity().getDrawable(2131231944), vh2Var.getParentActivity().getDrawable(2131231944)};
                int i6 = vh2Var.v1;
                if (i6 > 0) {
                    i4 = i6 - 1;
                }
                xwaVar4.b(i4, drawableArr, "1", "2", "3", "4", "5");
                xwaVar4.setCallback(new qh2(this, (byte) 2));
                xwaVar2 = xwaVar4;
                xwaVar = xwaVar2;
                break;
            case 16:
                xwaVar = new tie(context, vh2Var.getResourceProvider());
                break;
            case 17:
                xwaVar = new zwa(context, vh2Var.getResourceProvider());
                break;
        }
        return new ci9(xwaVar);
    }
}
