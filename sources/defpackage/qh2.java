package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
public final class qh2 extends jf9 {
    public final Context c;
    public final uh2 d;

    public qh2(uh2 uh2Var, Context context) {
        this.d = uh2Var;
        this.c = context;
    }

    @Override
    public final void A(kg9 kg9Var) {
        View view = kg9Var.a;
        if (view instanceof kq6) {
            ((kq6) view).a();
        }
    }

    @Override
    public final boolean D(defpackage.kg9 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qh2.D(kg9):boolean");
    }

    public final TLObject E(int i) {
        uh2 uh2Var = this.d;
        int i2 = uh2Var.H0;
        if (i >= i2 && i < uh2Var.I0) {
            return (TLObject) uh2Var.I.get(i - i2);
        }
        int i3 = uh2Var.X0;
        if (i >= i3 && i < uh2Var.Y0) {
            return (TLObject) uh2Var.K.get(i - i3);
        }
        int i4 = uh2Var.a1;
        if (i >= i4 && i < uh2Var.b1) {
            return (TLObject) uh2Var.J.get(i - i4);
        }
        return null;
    }

    @Override
    public final int b() {
        return this.d.g1;
    }

    @Override
    public final int d(int i) {
        uh2 uh2Var = this.d;
        if (i != uh2Var.C0 && i != uh2Var.D0 && i != uh2Var.y0 && i != uh2Var.w0) {
            if (i < uh2Var.H0 || i >= uh2Var.I0) {
                if (i < uh2Var.a1 || i >= uh2Var.b1) {
                    if (i < uh2Var.X0 || i >= uh2Var.Y0) {
                        if (i != uh2Var.F0 && i != uh2Var.J0 && i != uh2Var.K0) {
                            if (i != uh2Var.G0 && i != uh2Var.V && i != uh2Var.Q0 && i != uh2Var.v0 && i != uh2Var.s0) {
                                if (i != uh2Var.e1 && i != uh2Var.S0 && i != uh2Var.U0 && i != uh2Var.x0 && i != uh2Var.B0 && i != uh2Var.N0 && i != uh2Var.P0 && i != uh2Var.m1 && i != uh2Var.r0 && i != uh2Var.u0) {
                                    if (i == uh2Var.f1) {
                                        return 4;
                                    }
                                    if (i == uh2Var.E0) {
                                        return 6;
                                    }
                                    if (i != uh2Var.j0 && i != uh2Var.k0 && i != uh2Var.p0 && i != uh2Var.l0 && i != uh2Var.m0 && i != uh2Var.W && i != uh2Var.h0 && i != uh2Var.i0 && i != uh2Var.o0 && i != uh2Var.T0) {
                                        if (i != uh2Var.c1 && i != uh2Var.W0 && i != uh2Var.Z0 && i != uh2Var.j1) {
                                            if (i == uh2Var.R0) {
                                                return 9;
                                            }
                                            if (i == uh2Var.d1) {
                                                return 10;
                                            }
                                            if (i == uh2Var.i1) {
                                                return 11;
                                            }
                                            if (i != uh2Var.A0 && i != uh2Var.M0 && i != uh2Var.O0) {
                                                if (uh2Var.y0(i)) {
                                                    return 13;
                                                }
                                                if (i == uh2Var.X) {
                                                    return 14;
                                                }
                                                if (i == uh2Var.V0) {
                                                    return 15;
                                                }
                                                if (i != uh2Var.k1 && i != uh2Var.l1 && i != uh2Var.q0) {
                                                    if (i == uh2Var.t0) {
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
    public final void t(defpackage.kg9 r24, int r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qh2.t(kg9, int):void");
    }

    @Override
    public final kg9 x(ViewGroup viewGroup, int i) {
        int i2;
        boolean z;
        wie wieVar;
        cva cvaVar;
        cva cvaVar2;
        int i3 = 2;
        int i4 = 0;
        Context context = this.c;
        uh2 uh2Var = this.d;
        switch (i) {
            case 0:
                int i5 = uh2Var.R;
                if (i5 != 0 && i5 != 3) {
                    i2 = 6;
                } else {
                    i2 = 7;
                }
                if (i5 == 0 || i5 == 3) {
                    i3 = 6;
                }
                if (uh2Var.h1 == 0) {
                    z = true;
                } else {
                    z = false;
                }
                kq6 kq6Var = new kq6(i2, i3, null, this.c, z);
                kq6Var.setDelegate(new ph2(this, (byte) 0));
                cvaVar2 = kq6Var;
                cvaVar = cvaVar2;
                break;
            case 1:
                cvaVar = new jge(context);
                break;
            case 2:
                cvaVar = new gq6(context, null);
                break;
            case 3:
                cvaVar = new yka(context, (g59) null);
                break;
            case 4:
                jge jgeVar = new jge(context);
                if (uh2Var.s) {
                    jgeVar.setText(ki6.M0(2131747807, null));
                    cvaVar = jgeVar;
                    break;
                } else if (uh2Var.w) {
                    jgeVar.setText(ki6.M0(2131747806, null));
                    cvaVar = jgeVar;
                    break;
                } else {
                    jgeVar.setText(ki6.M0(2131747805, null));
                    cvaVar = jgeVar;
                    break;
                }
            case 5:
                zl5 zl5Var = new zl5(this.c, aje.F6, 21, 11, false, null);
                zl5Var.setHeight(43);
                cvaVar2 = zl5Var;
                cvaVar = cvaVar2;
                break;
            case 6:
                cvaVar = new rhe(context);
                break;
            case 7:
            case 14:
                cvaVar = new wfe(context);
                break;
            case 8:
                wieVar = ((e) uh2Var).resourceProvider;
                View id5Var = new id5(26, wieVar, context);
                id5Var.setBackground(null);
                cvaVar = id5Var;
                break;
            case 9:
            default:
                cva cvaVar3 = new cva(context, null);
                cvaVar3.b(uh2Var.s1, null, ki6.M0(2131744832, "SlowmodeOff"), ki6.a0(null, null, 2131744831, 5), ki6.a0(null, null, 2131744831, 10), ki6.a0(null, null, 2131744831, 30), ki6.a0(null, null, 2131744833, 1), ki6.a0(null, null, 2131744833, 5), ki6.a0(null, null, 2131744833, 15), ki6.a0(null, null, 2131744836, 1));
                cvaVar3.setCallback(new ph2(this, (byte) 1));
                cvaVar = cvaVar3;
                break;
            case 10:
                cvaVar = new ph6(context, nm.M(40.0f), nm.M(120.0f));
                break;
            case 11:
                kp4 kp4Var = new kp4(context, null);
                kp4Var.setIsSingleCell(true);
                kp4Var.setViewType(6);
                kp4Var.x = false;
                kp4Var.setUseHeaderOffset(false);
                kp4Var.setPaddingLeft(nm.M(5.0f));
                wf9 wf9Var = new wf9(-1, -1);
                int M = nm.M(12.0f);
                ((ViewGroup.MarginLayoutParams) wf9Var).rightMargin = M;
                ((ViewGroup.MarginLayoutParams) wf9Var).leftMargin = M;
                ((ViewGroup.MarginLayoutParams) wf9Var).topMargin = nm.M(30.0f);
                kp4Var.setLayoutParams(wf9Var);
                cvaVar = kp4Var;
                break;
            case 12:
                tfe tfeVar = new tfe(23, uh2Var.getResourceProvider(), this.c, false, true);
                tfeVar.x = (byte) 50;
                cvaVar = tfeVar;
                break;
            case 13:
                ni2 ni2Var = new ni2(4, 21, uh2Var.getResourceProvider(), this.c, false);
                ni2Var.getCheckBoxRound().setDrawBackgroundAsArc(14);
                ni2Var.getCheckBoxRound().b(aje.P6, aje.a7, aje.e7);
                ni2Var.setEnabled(true);
                cvaVar = ni2Var;
                break;
            case 15:
                cva cvaVar4 = new cva(context, null);
                Drawable[] drawableArr = {uh2Var.getParentActivity().getDrawable(2131231943), uh2Var.getParentActivity().getDrawable(2131231944), uh2Var.getParentActivity().getDrawable(2131231944), uh2Var.getParentActivity().getDrawable(2131231944), uh2Var.getParentActivity().getDrawable(2131231944)};
                int i6 = uh2Var.v1;
                if (i6 > 0) {
                    i4 = i6 - 1;
                }
                cvaVar4.b(i4, drawableArr, "1", "2", "3", "4", "5");
                cvaVar4.setCallback(new ph2(this, (byte) 2));
                cvaVar2 = cvaVar4;
                cvaVar = cvaVar2;
                break;
            case 16:
                cvaVar = new xfe(context, uh2Var.getResourceProvider());
                break;
            case 17:
                cvaVar = new eva(context, uh2Var.getResourceProvider());
                break;
        }
        return new kg9(cvaVar);
    }
}
