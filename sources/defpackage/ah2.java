package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
public final class ah2 extends sb9 {
    public final Context c;
    public final eh2 d;

    public ah2(eh2 eh2Var, Context context) {
        this.d = eh2Var;
        this.c = context;
    }

    @Override
    public final void A(yc9 yc9Var) {
        View view = yc9Var.a;
        if (view instanceof sm6) {
            ((sm6) view).a();
        }
    }

    @Override
    public final boolean D(defpackage.yc9 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ah2.D(yc9):boolean");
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
    public final void t(defpackage.yc9 r25, int r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ah2.t(yc9, int):void");
    }

    @Override
    public final yc9 x(ViewGroup viewGroup, int i) {
        int i2;
        boolean z;
        ysb ysbVar;
        yra yraVar;
        yra yraVar2;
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
                sm6 sm6Var = new sm6(this.c, i2, i3, z, null);
                sm6Var.setDelegate(new zg2(this, (byte) 0));
                yraVar2 = sm6Var;
                yraVar = yraVar2;
                break;
            case 1:
                yraVar = new lqb(context);
                break;
            case 2:
                yraVar = new pm6(context);
                break;
            case 3:
                yraVar = new oha(context, (mm9) null);
                break;
            case 4:
                lqb lqbVar = new lqb(context);
                if (eh2Var.s) {
                    lqbVar.setText(ve6.M0(2131747961, null));
                    yraVar = lqbVar;
                    break;
                } else if (eh2Var.w) {
                    lqbVar.setText(ve6.M0(2131747960, null));
                    yraVar = lqbVar;
                    break;
                } else {
                    lqbVar.setText(ve6.M0(2131747959, null));
                    yraVar = lqbVar;
                    break;
                }
            case 5:
                mi5 mi5Var = new mi5(this.c, ctb.L6, 21, 11, false, null);
                mi5Var.setHeight(43);
                yraVar2 = mi5Var;
                yraVar = yraVar2;
                break;
            case 6:
                yraVar = new trb(context);
                break;
            case 7:
            case 14:
                yraVar = new ypb(context);
                break;
            case 8:
                ysbVar = ((e) eh2Var).resourceProvider;
                View n85Var = new n85(26, ysbVar, context);
                n85Var.setBackground(null);
                yraVar = n85Var;
                break;
            case 9:
            default:
                yra yraVar3 = new yra(context, null);
                yraVar3.b(eh2Var.p1, null, ve6.M0(2131745025, "SlowmodeOff"), ve6.a0(null, null, 2131745024, 5), ve6.a0(null, null, 2131745024, 10), ve6.a0(null, null, 2131745024, 30), ve6.a0(null, null, 2131745026, 1), ve6.a0(null, null, 2131745026, 5), ve6.a0(null, null, 2131745026, 15), ve6.a0(null, null, 2131745029, 1));
                yraVar3.setCallback(new zg2(this, (byte) 1));
                yraVar = yraVar3;
                break;
            case 10:
                yraVar = new ae6(context, gl.M(40.0f), gl.M(120.0f));
                break;
            case 11:
                sm4 sm4Var = new sm4(context, null);
                sm4Var.setIsSingleCell(true);
                sm4Var.setViewType(6);
                sm4Var.x = false;
                sm4Var.setUseHeaderOffset(false);
                sm4Var.setPaddingLeft(gl.M(5.0f));
                kc9 kc9Var = new kc9(-1, -1);
                int M = gl.M(12.0f);
                ((ViewGroup.MarginLayoutParams) kc9Var).rightMargin = M;
                ((ViewGroup.MarginLayoutParams) kc9Var).leftMargin = M;
                ((ViewGroup.MarginLayoutParams) kc9Var).topMargin = gl.M(30.0f);
                sm4Var.setLayoutParams(kc9Var);
                yraVar = sm4Var;
                break;
            case 12:
                vpb vpbVar = new vpb(23, eh2Var.getResourceProvider(), this.c, false, true);
                vpbVar.w = (byte) 50;
                yraVar = vpbVar;
                break;
            case 13:
                vh2 vh2Var = new vh2(this.c, 4, 21, false, eh2Var.getResourceProvider());
                vh2Var.getCheckBoxRound().setDrawBackgroundAsArc(14);
                vh2Var.getCheckBoxRound().b(ctb.V6, ctb.g7, ctb.k7);
                vh2Var.setEnabled(true);
                yraVar = vh2Var;
                break;
            case 15:
                yra yraVar4 = new yra(context, null);
                Drawable[] drawableArr = {eh2Var.getParentActivity().getDrawable(2131231937), eh2Var.getParentActivity().getDrawable(2131231938), eh2Var.getParentActivity().getDrawable(2131231938), eh2Var.getParentActivity().getDrawable(2131231938), eh2Var.getParentActivity().getDrawable(2131231938)};
                int i6 = eh2Var.s1;
                if (i6 > 0) {
                    i4 = i6 - 1;
                }
                yraVar4.b(i4, drawableArr, "1", "2", "3", "4", "5");
                yraVar4.setCallback(new zg2(this, (byte) 2));
                yraVar2 = yraVar4;
                yraVar = yraVar2;
                break;
            case 16:
                yraVar = new zpb(context, eh2Var.getResourceProvider());
                break;
            case 17:
                yraVar = new asa(context, eh2Var.getResourceProvider());
                break;
        }
        return new yc9(yraVar);
    }
}
