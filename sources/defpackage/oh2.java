package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
public final class oh2 extends lc9 {
    public final Context c;
    public final sh2 d;

    public oh2(sh2 sh2Var, Context context) {
        this.d = sh2Var;
        this.c = context;
    }

    @Override
    public final void A(pd9 pd9Var) {
        View view = pd9Var.a;
        if (view instanceof mn6) {
            ((mn6) view).a();
        }
    }

    @Override
    public final boolean D(defpackage.pd9 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oh2.D(pd9):boolean");
    }

    public final TLObject E(int i) {
        sh2 sh2Var = this.d;
        int i2 = sh2Var.E0;
        if (i >= i2 && i < sh2Var.F0) {
            return (TLObject) sh2Var.F.get(i - i2);
        }
        int i3 = sh2Var.U0;
        if (i >= i3 && i < sh2Var.V0) {
            return (TLObject) sh2Var.H.get(i - i3);
        }
        int i4 = sh2Var.X0;
        if (i >= i4 && i < sh2Var.Y0) {
            return (TLObject) sh2Var.G.get(i - i4);
        }
        return null;
    }

    @Override
    public final int b() {
        return this.d.d1;
    }

    @Override
    public final int d(int i) {
        sh2 sh2Var = this.d;
        if (i != sh2Var.z0 && i != sh2Var.A0 && i != sh2Var.v0 && i != sh2Var.t0) {
            if (i < sh2Var.E0 || i >= sh2Var.F0) {
                if (i < sh2Var.X0 || i >= sh2Var.Y0) {
                    if (i < sh2Var.U0 || i >= sh2Var.V0) {
                        if (i != sh2Var.C0 && i != sh2Var.G0 && i != sh2Var.H0) {
                            if (i != sh2Var.D0 && i != sh2Var.S && i != sh2Var.N0 && i != sh2Var.s0 && i != sh2Var.p0) {
                                if (i != sh2Var.b1 && i != sh2Var.P0 && i != sh2Var.R0 && i != sh2Var.u0 && i != sh2Var.y0 && i != sh2Var.K0 && i != sh2Var.M0 && i != sh2Var.j1 && i != sh2Var.o0 && i != sh2Var.r0) {
                                    if (i == sh2Var.c1) {
                                        return 4;
                                    }
                                    if (i == sh2Var.B0) {
                                        return 6;
                                    }
                                    if (i != sh2Var.g0 && i != sh2Var.h0 && i != sh2Var.m0 && i != sh2Var.i0 && i != sh2Var.j0 && i != sh2Var.T && i != sh2Var.e0 && i != sh2Var.f0 && i != sh2Var.l0 && i != sh2Var.Q0) {
                                        if (i != sh2Var.Z0 && i != sh2Var.T0 && i != sh2Var.W0 && i != sh2Var.g1) {
                                            if (i == sh2Var.O0) {
                                                return 9;
                                            }
                                            if (i == sh2Var.a1) {
                                                return 10;
                                            }
                                            if (i == sh2Var.f1) {
                                                return 11;
                                            }
                                            if (i != sh2Var.x0 && i != sh2Var.J0 && i != sh2Var.L0) {
                                                if (sh2Var.q0(i)) {
                                                    return 13;
                                                }
                                                if (i == sh2Var.U) {
                                                    return 14;
                                                }
                                                if (i == sh2Var.S0) {
                                                    return 15;
                                                }
                                                if (i != sh2Var.h1 && i != sh2Var.i1 && i != sh2Var.n0) {
                                                    if (i == sh2Var.q0) {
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
    public final void t(defpackage.pd9 r25, int r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oh2.t(pd9, int):void");
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        int i2;
        boolean z;
        stb stbVar;
        ssa ssaVar;
        ssa ssaVar2;
        int i3 = 2;
        int i4 = 0;
        Context context = this.c;
        sh2 sh2Var = this.d;
        switch (i) {
            case 0:
                int i5 = sh2Var.O;
                if (i5 != 0 && i5 != 3) {
                    i2 = 6;
                } else {
                    i2 = 7;
                }
                if (i5 == 0 || i5 == 3) {
                    i3 = 6;
                }
                if (sh2Var.e1 == 0) {
                    z = true;
                } else {
                    z = false;
                }
                mn6 mn6Var = new mn6(this.c, i2, i3, z, null);
                mn6Var.setDelegate(new nh2(this, (byte) 0));
                ssaVar2 = mn6Var;
                ssaVar = ssaVar2;
                break;
            case 1:
                ssaVar = new grb(context);
                break;
            case 2:
                ssaVar = new jn6(context);
                break;
            case 3:
                ssaVar = new fia(context, (ep9) null);
                break;
            case 4:
                grb grbVar = new grb(context);
                if (sh2Var.s) {
                    grbVar.setText(qf6.M0(2131747956, null));
                    ssaVar = grbVar;
                    break;
                } else if (sh2Var.w) {
                    grbVar.setText(qf6.M0(2131747955, null));
                    ssaVar = grbVar;
                    break;
                } else {
                    grbVar.setText(qf6.M0(2131747954, null));
                    ssaVar = grbVar;
                    break;
                }
            case 5:
                hj5 hj5Var = new hj5(this.c, wtb.L6, 21, 11, false, null);
                hj5Var.setHeight(43);
                ssaVar2 = hj5Var;
                ssaVar = ssaVar2;
                break;
            case 6:
                ssaVar = new osb(context);
                break;
            case 7:
            case 14:
                ssaVar = new tqb(context);
                break;
            case 8:
                stbVar = ((e) sh2Var).resourceProvider;
                View i95Var = new i95(26, stbVar, context);
                i95Var.setBackground(null);
                ssaVar = i95Var;
                break;
            case 9:
            default:
                ssa ssaVar3 = new ssa(context, null);
                ssaVar3.b(sh2Var.p1, null, qf6.M0(2131745018, "SlowmodeOff"), qf6.a0(null, null, 2131745017, 5), qf6.a0(null, null, 2131745017, 10), qf6.a0(null, null, 2131745017, 30), qf6.a0(null, null, 2131745019, 1), qf6.a0(null, null, 2131745019, 5), qf6.a0(null, null, 2131745019, 15), qf6.a0(null, null, 2131745022, 1));
                ssaVar3.setCallback(new nh2(this, (byte) 1));
                ssaVar = ssaVar3;
                break;
            case 10:
                ssaVar = new ve6(context, pl.M(40.0f), pl.M(120.0f));
                break;
            case 11:
                mn4 mn4Var = new mn4(context, null);
                mn4Var.setIsSingleCell(true);
                mn4Var.setViewType(6);
                mn4Var.x = false;
                mn4Var.setUseHeaderOffset(false);
                mn4Var.setPaddingLeft(pl.M(5.0f));
                bd9 bd9Var = new bd9(-1, -1);
                int M = pl.M(12.0f);
                ((ViewGroup.MarginLayoutParams) bd9Var).rightMargin = M;
                ((ViewGroup.MarginLayoutParams) bd9Var).leftMargin = M;
                ((ViewGroup.MarginLayoutParams) bd9Var).topMargin = pl.M(30.0f);
                mn4Var.setLayoutParams(bd9Var);
                ssaVar = mn4Var;
                break;
            case 12:
                qqb qqbVar = new qqb(23, sh2Var.getResourceProvider(), this.c, false, true);
                qqbVar.w = (byte) 50;
                ssaVar = qqbVar;
                break;
            case 13:
                ji2 ji2Var = new ji2(this.c, 4, 21, false, sh2Var.getResourceProvider());
                ji2Var.getCheckBoxRound().setDrawBackgroundAsArc(14);
                ji2Var.getCheckBoxRound().b(wtb.V6, wtb.g7, wtb.k7);
                ji2Var.setEnabled(true);
                ssaVar = ji2Var;
                break;
            case 15:
                ssa ssaVar4 = new ssa(context, null);
                Drawable[] drawableArr = {sh2Var.getParentActivity().getDrawable(2131231937), sh2Var.getParentActivity().getDrawable(2131231938), sh2Var.getParentActivity().getDrawable(2131231938), sh2Var.getParentActivity().getDrawable(2131231938), sh2Var.getParentActivity().getDrawable(2131231938)};
                int i6 = sh2Var.s1;
                if (i6 > 0) {
                    i4 = i6 - 1;
                }
                ssaVar4.b(i4, drawableArr, "1", "2", "3", "4", "5");
                ssaVar4.setCallback(new nh2(this, (byte) 2));
                ssaVar2 = ssaVar4;
                ssaVar = ssaVar2;
                break;
            case 16:
                ssaVar = new uqb(context, sh2Var.getResourceProvider());
                break;
            case 17:
                ssaVar = new usa(context, sh2Var.getResourceProvider());
                break;
        }
        return new pd9(ssaVar);
    }
}
