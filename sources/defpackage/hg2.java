package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
public final class hg2 extends qa9 {
    public final Context c;
    public final lg2 d;

    public hg2(lg2 lg2Var, Context context) {
        this.d = lg2Var;
        this.c = context;
    }

    @Override
    public final void A(ub9 ub9Var) {
        View view = ub9Var.a;
        if (view instanceof ul6) {
            ((ul6) view).a();
        }
    }

    @Override
    public final boolean D(defpackage.ub9 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hg2.D(ub9):boolean");
    }

    public final TLObject E(int i) {
        lg2 lg2Var = this.d;
        int i2 = lg2Var.E0;
        if (i >= i2 && i < lg2Var.F0) {
            return (TLObject) lg2Var.F.get(i - i2);
        }
        int i3 = lg2Var.U0;
        if (i >= i3 && i < lg2Var.V0) {
            return (TLObject) lg2Var.H.get(i - i3);
        }
        int i4 = lg2Var.X0;
        if (i >= i4 && i < lg2Var.Y0) {
            return (TLObject) lg2Var.G.get(i - i4);
        }
        return null;
    }

    @Override
    public final int b() {
        return this.d.d1;
    }

    @Override
    public final int d(int i) {
        lg2 lg2Var = this.d;
        if (i != lg2Var.z0 && i != lg2Var.A0 && i != lg2Var.v0 && i != lg2Var.t0) {
            if (i < lg2Var.E0 || i >= lg2Var.F0) {
                if (i < lg2Var.X0 || i >= lg2Var.Y0) {
                    if (i < lg2Var.U0 || i >= lg2Var.V0) {
                        if (i != lg2Var.C0 && i != lg2Var.G0 && i != lg2Var.H0) {
                            if (i != lg2Var.D0 && i != lg2Var.S && i != lg2Var.N0 && i != lg2Var.s0 && i != lg2Var.p0) {
                                if (i != lg2Var.b1 && i != lg2Var.P0 && i != lg2Var.R0 && i != lg2Var.u0 && i != lg2Var.y0 && i != lg2Var.K0 && i != lg2Var.M0 && i != lg2Var.j1 && i != lg2Var.o0 && i != lg2Var.r0) {
                                    if (i == lg2Var.c1) {
                                        return 4;
                                    }
                                    if (i == lg2Var.B0) {
                                        return 6;
                                    }
                                    if (i != lg2Var.g0 && i != lg2Var.h0 && i != lg2Var.m0 && i != lg2Var.i0 && i != lg2Var.j0 && i != lg2Var.T && i != lg2Var.e0 && i != lg2Var.f0 && i != lg2Var.l0 && i != lg2Var.Q0) {
                                        if (i != lg2Var.Z0 && i != lg2Var.T0 && i != lg2Var.W0 && i != lg2Var.g1) {
                                            if (i == lg2Var.O0) {
                                                return 9;
                                            }
                                            if (i == lg2Var.a1) {
                                                return 10;
                                            }
                                            if (i == lg2Var.f1) {
                                                return 11;
                                            }
                                            if (i != lg2Var.x0 && i != lg2Var.J0 && i != lg2Var.L0) {
                                                if (lg2Var.p0(i)) {
                                                    return 13;
                                                }
                                                if (i == lg2Var.U) {
                                                    return 14;
                                                }
                                                if (i == lg2Var.S0) {
                                                    return 15;
                                                }
                                                if (i != lg2Var.h1 && i != lg2Var.i1 && i != lg2Var.n0) {
                                                    if (i == lg2Var.q0) {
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
    public final void t(defpackage.ub9 r25, int r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hg2.t(ub9, int):void");
    }

    @Override
    public final ub9 x(ViewGroup viewGroup, int i) {
        int i2;
        boolean z;
        trb trbVar;
        uqa uqaVar;
        uqa uqaVar2;
        int i3 = 2;
        int i4 = 0;
        Context context = this.c;
        lg2 lg2Var = this.d;
        switch (i) {
            case 0:
                int i5 = lg2Var.O;
                if (i5 != 0 && i5 != 3) {
                    i2 = 6;
                } else {
                    i2 = 7;
                }
                if (i5 == 0 || i5 == 3) {
                    i3 = 6;
                }
                if (lg2Var.e1 == 0) {
                    z = true;
                } else {
                    z = false;
                }
                ul6 ul6Var = new ul6(this.c, i2, i3, z, null);
                ul6Var.setDelegate(new gg2(this, (byte) 0));
                uqaVar2 = ul6Var;
                uqaVar = uqaVar2;
                break;
            case 1:
                uqaVar = new fpb(context);
                break;
            case 2:
                uqaVar = new rl6(context);
                break;
            case 3:
                uqaVar = new kga(context, (jl9) null);
                break;
            case 4:
                fpb fpbVar = new fpb(context);
                if (lg2Var.s) {
                    fpbVar.setText(xd6.M0(2131747961, null));
                    uqaVar = fpbVar;
                    break;
                } else if (lg2Var.w) {
                    fpbVar.setText(xd6.M0(2131747960, null));
                    uqaVar = fpbVar;
                    break;
                } else {
                    fpbVar.setText(xd6.M0(2131747959, null));
                    uqaVar = fpbVar;
                    break;
                }
            case 5:
                oh5 oh5Var = new oh5(this.c, xrb.L6, 21, 11, false, null);
                oh5Var.setHeight(43);
                uqaVar2 = oh5Var;
                uqaVar = uqaVar2;
                break;
            case 6:
                uqaVar = new oqb(context);
                break;
            case 7:
            case 14:
                uqaVar = new sob(context);
                break;
            case 8:
                trbVar = ((e) lg2Var).resourceProvider;
                View p75Var = new p75(26, trbVar, context);
                p75Var.setBackground(null);
                uqaVar = p75Var;
                break;
            case 9:
            default:
                uqa uqaVar3 = new uqa(context, null);
                uqaVar3.b(lg2Var.p1, null, xd6.M0(2131745025, "SlowmodeOff"), xd6.a0(null, null, 2131745024, 5), xd6.a0(null, null, 2131745024, 10), xd6.a0(null, null, 2131745024, 30), xd6.a0(null, null, 2131745026, 1), xd6.a0(null, null, 2131745026, 5), xd6.a0(null, null, 2131745026, 15), xd6.a0(null, null, 2131745029, 1));
                uqaVar3.setCallback(new gg2(this, (byte) 1));
                uqaVar = uqaVar3;
                break;
            case 10:
                uqaVar = new cd6(context, hl.M(40.0f), hl.M(120.0f));
                break;
            case 11:
                ul4 ul4Var = new ul4(context, null);
                ul4Var.setIsSingleCell(true);
                ul4Var.setViewType(6);
                ul4Var.x = false;
                ul4Var.setUseHeaderOffset(false);
                ul4Var.setPaddingLeft(hl.M(5.0f));
                gb9 gb9Var = new gb9(-1, -1);
                int M = hl.M(12.0f);
                ((ViewGroup.MarginLayoutParams) gb9Var).rightMargin = M;
                ((ViewGroup.MarginLayoutParams) gb9Var).leftMargin = M;
                ((ViewGroup.MarginLayoutParams) gb9Var).topMargin = hl.M(30.0f);
                ul4Var.setLayoutParams(gb9Var);
                uqaVar = ul4Var;
                break;
            case 12:
                pob pobVar = new pob(23, lg2Var.getResourceProvider(), this.c, false, true);
                pobVar.w = (byte) 50;
                uqaVar = pobVar;
                break;
            case 13:
                ch2 ch2Var = new ch2(this.c, 4, 21, false, lg2Var.getResourceProvider());
                ch2Var.getCheckBoxRound().setDrawBackgroundAsArc(14);
                ch2Var.getCheckBoxRound().b(xrb.V6, xrb.g7, xrb.k7);
                ch2Var.setEnabled(true);
                uqaVar = ch2Var;
                break;
            case 15:
                uqa uqaVar4 = new uqa(context, null);
                Drawable[] drawableArr = {lg2Var.getParentActivity().getDrawable(2131231937), lg2Var.getParentActivity().getDrawable(2131231938), lg2Var.getParentActivity().getDrawable(2131231938), lg2Var.getParentActivity().getDrawable(2131231938), lg2Var.getParentActivity().getDrawable(2131231938)};
                int i6 = lg2Var.s1;
                if (i6 > 0) {
                    i4 = i6 - 1;
                }
                uqaVar4.b(i4, drawableArr, "1", "2", "3", "4", "5");
                uqaVar4.setCallback(new gg2(this, (byte) 2));
                uqaVar2 = uqaVar4;
                uqaVar = uqaVar2;
                break;
            case 16:
                uqaVar = new tob(context, lg2Var.getResourceProvider());
                break;
            case 17:
                uqaVar = new wqa(context, lg2Var.getResourceProvider());
                break;
        }
        return new ub9(uqaVar);
    }
}
