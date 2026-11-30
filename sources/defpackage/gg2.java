package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
public final class gg2 extends k99 {
    public final Context c;
    public final kg2 d;

    public gg2(kg2 kg2Var, Context context) {
        this.d = kg2Var;
        this.c = context;
    }

    @Override
    public final void A(na9 na9Var) {
        View view = na9Var.a;
        if (view instanceof qk6) {
            ((qk6) view).a();
        }
    }

    @Override
    public final boolean D(defpackage.na9 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gg2.D(na9):boolean");
    }

    public final TLObject E(int i) {
        kg2 kg2Var = this.d;
        int i2 = kg2Var.E0;
        if (i >= i2 && i < kg2Var.F0) {
            return (TLObject) kg2Var.F.get(i - i2);
        }
        int i3 = kg2Var.U0;
        if (i >= i3 && i < kg2Var.V0) {
            return (TLObject) kg2Var.H.get(i - i3);
        }
        int i4 = kg2Var.X0;
        if (i >= i4 && i < kg2Var.Y0) {
            return (TLObject) kg2Var.G.get(i - i4);
        }
        return null;
    }

    @Override
    public final int b() {
        return this.d.d1;
    }

    @Override
    public final int d(int i) {
        kg2 kg2Var = this.d;
        if (i != kg2Var.z0 && i != kg2Var.A0 && i != kg2Var.v0 && i != kg2Var.t0) {
            if (i < kg2Var.E0 || i >= kg2Var.F0) {
                if (i < kg2Var.X0 || i >= kg2Var.Y0) {
                    if (i < kg2Var.U0 || i >= kg2Var.V0) {
                        if (i != kg2Var.C0 && i != kg2Var.G0 && i != kg2Var.H0) {
                            if (i != kg2Var.D0 && i != kg2Var.S && i != kg2Var.N0 && i != kg2Var.s0 && i != kg2Var.p0) {
                                if (i != kg2Var.b1 && i != kg2Var.P0 && i != kg2Var.R0 && i != kg2Var.u0 && i != kg2Var.y0 && i != kg2Var.K0 && i != kg2Var.M0 && i != kg2Var.j1 && i != kg2Var.o0 && i != kg2Var.r0) {
                                    if (i == kg2Var.c1) {
                                        return 4;
                                    }
                                    if (i == kg2Var.B0) {
                                        return 6;
                                    }
                                    if (i != kg2Var.g0 && i != kg2Var.h0 && i != kg2Var.m0 && i != kg2Var.i0 && i != kg2Var.j0 && i != kg2Var.T && i != kg2Var.e0 && i != kg2Var.f0 && i != kg2Var.l0 && i != kg2Var.Q0) {
                                        if (i != kg2Var.Z0 && i != kg2Var.T0 && i != kg2Var.W0 && i != kg2Var.g1) {
                                            if (i == kg2Var.O0) {
                                                return 9;
                                            }
                                            if (i == kg2Var.a1) {
                                                return 10;
                                            }
                                            if (i == kg2Var.f1) {
                                                return 11;
                                            }
                                            if (i != kg2Var.x0 && i != kg2Var.J0 && i != kg2Var.L0) {
                                                if (kg2Var.o0(i)) {
                                                    return 13;
                                                }
                                                if (i == kg2Var.U) {
                                                    return 14;
                                                }
                                                if (i == kg2Var.S0) {
                                                    return 15;
                                                }
                                                if (i != kg2Var.h1 && i != kg2Var.i1 && i != kg2Var.n0) {
                                                    if (i == kg2Var.q0) {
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
    public final void t(defpackage.na9 r25, int r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gg2.t(na9, int):void");
    }

    @Override
    public final na9 x(ViewGroup viewGroup, int i) {
        int i2;
        boolean z;
        kqb kqbVar;
        mpa mpaVar;
        mpa mpaVar2;
        int i3 = 2;
        int i4 = 0;
        Context context = this.c;
        kg2 kg2Var = this.d;
        switch (i) {
            case 0:
                int i5 = kg2Var.O;
                if (i5 != 0 && i5 != 3) {
                    i2 = 6;
                } else {
                    i2 = 7;
                }
                if (i5 == 0 || i5 == 3) {
                    i3 = 6;
                }
                if (kg2Var.e1 == 0) {
                    z = true;
                } else {
                    z = false;
                }
                qk6 qk6Var = new qk6(this.c, i2, i3, z, null);
                qk6Var.setDelegate(new fg2(this, (byte) 0));
                mpaVar2 = qk6Var;
                mpaVar = mpaVar2;
                break;
            case 1:
                mpaVar = new xnb(context);
                break;
            case 2:
                mpaVar = new nk6(context);
                break;
            case 3:
                mpaVar = new efa(context, (ck9) null);
                break;
            case 4:
                xnb xnbVar = new xnb(context);
                if (kg2Var.s) {
                    xnbVar.setText(sc6.M0(2131747961, null));
                    mpaVar = xnbVar;
                    break;
                } else if (kg2Var.w) {
                    xnbVar.setText(sc6.M0(2131747960, null));
                    mpaVar = xnbVar;
                    break;
                } else {
                    xnbVar.setText(sc6.M0(2131747959, null));
                    mpaVar = xnbVar;
                    break;
                }
            case 5:
                kg5 kg5Var = new kg5(this.c, pqb.L6, 21, 11, false, null);
                kg5Var.setHeight(43);
                mpaVar2 = kg5Var;
                mpaVar = mpaVar2;
                break;
            case 6:
                mpaVar = new gpb(context);
                break;
            case 7:
            case 14:
                mpaVar = new knb(context);
                break;
            case 8:
                kqbVar = ((e) kg2Var).resourceProvider;
                View m65Var = new m65(26, kqbVar, context);
                m65Var.setBackground(null);
                mpaVar = m65Var;
                break;
            case 9:
            default:
                mpa mpaVar3 = new mpa(context, null);
                mpaVar3.b(kg2Var.p1, null, sc6.M0(2131745025, "SlowmodeOff"), sc6.a0(null, null, 2131745024, 5), sc6.a0(null, null, 2131745024, 10), sc6.a0(null, null, 2131745024, 30), sc6.a0(null, null, 2131745026, 1), sc6.a0(null, null, 2131745026, 5), sc6.a0(null, null, 2131745026, 15), sc6.a0(null, null, 2131745029, 1));
                mpaVar3.setCallback(new fg2(this, (byte) 1));
                mpaVar = mpaVar3;
                break;
            case 10:
                mpaVar = new yb6(context, gl.M(40.0f), gl.M(120.0f));
                break;
            case 11:
                pl4 pl4Var = new pl4(context, null);
                pl4Var.setIsSingleCell(true);
                pl4Var.setViewType(6);
                pl4Var.x = false;
                pl4Var.setUseHeaderOffset(false);
                pl4Var.setPaddingLeft(gl.M(5.0f));
                z99 z99Var = new z99(-1, -1);
                int M = gl.M(12.0f);
                ((ViewGroup.MarginLayoutParams) z99Var).rightMargin = M;
                ((ViewGroup.MarginLayoutParams) z99Var).leftMargin = M;
                ((ViewGroup.MarginLayoutParams) z99Var).topMargin = gl.M(30.0f);
                pl4Var.setLayoutParams(z99Var);
                mpaVar = pl4Var;
                break;
            case 12:
                hnb hnbVar = new hnb(23, kg2Var.getResourceProvider(), this.c, false, true);
                hnbVar.w = (byte) 50;
                mpaVar = hnbVar;
                break;
            case 13:
                bh2 bh2Var = new bh2(this.c, 4, 21, false, kg2Var.getResourceProvider());
                bh2Var.getCheckBoxRound().setDrawBackgroundAsArc(14);
                bh2Var.getCheckBoxRound().b(pqb.V6, pqb.g7, pqb.k7);
                bh2Var.setEnabled(true);
                mpaVar = bh2Var;
                break;
            case 15:
                mpa mpaVar4 = new mpa(context, null);
                Drawable[] drawableArr = {kg2Var.getParentActivity().getDrawable(2131231937), kg2Var.getParentActivity().getDrawable(2131231938), kg2Var.getParentActivity().getDrawable(2131231938), kg2Var.getParentActivity().getDrawable(2131231938), kg2Var.getParentActivity().getDrawable(2131231938)};
                int i6 = kg2Var.s1;
                if (i6 > 0) {
                    i4 = i6 - 1;
                }
                mpaVar4.b(i4, drawableArr, "1", "2", "3", "4", "5");
                mpaVar4.setCallback(new fg2(this, (byte) 2));
                mpaVar2 = mpaVar4;
                mpaVar = mpaVar2;
                break;
            case 16:
                mpaVar = new lnb(context, kg2Var.getResourceProvider());
                break;
            case 17:
                mpaVar = new opa(context, kg2Var.getResourceProvider());
                break;
        }
        return new na9(mpaVar);
    }
}
