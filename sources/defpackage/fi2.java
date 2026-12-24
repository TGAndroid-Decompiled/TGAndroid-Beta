package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
public final class fi2 extends ai9 {
    public final Context c;
    public final ji2 d;

    public fi2(ji2 ji2Var, Context context) {
        this.d = ji2Var;
        this.c = context;
    }

    @Override
    public final void A(cj9 cj9Var) {
        View view = cj9Var.a;
        if (view instanceof xq6) {
            ((xq6) view).a();
        }
    }

    @Override
    public final boolean D(defpackage.cj9 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fi2.D(cj9):boolean");
    }

    public final TLObject E(int i) {
        ji2 ji2Var = this.d;
        int i2 = ji2Var.E0;
        if (i >= i2 && i < ji2Var.F0) {
            return (TLObject) ji2Var.F.get(i - i2);
        }
        int i3 = ji2Var.U0;
        if (i >= i3 && i < ji2Var.V0) {
            return (TLObject) ji2Var.H.get(i - i3);
        }
        int i4 = ji2Var.X0;
        if (i >= i4 && i < ji2Var.Y0) {
            return (TLObject) ji2Var.G.get(i - i4);
        }
        return null;
    }

    @Override
    public final int b() {
        return this.d.d1;
    }

    @Override
    public final int d(int i) {
        ji2 ji2Var = this.d;
        if (i != ji2Var.z0 && i != ji2Var.A0 && i != ji2Var.v0 && i != ji2Var.t0) {
            if (i < ji2Var.E0 || i >= ji2Var.F0) {
                if (i < ji2Var.X0 || i >= ji2Var.Y0) {
                    if (i < ji2Var.U0 || i >= ji2Var.V0) {
                        if (i != ji2Var.C0 && i != ji2Var.G0 && i != ji2Var.H0) {
                            if (i != ji2Var.D0 && i != ji2Var.S && i != ji2Var.N0 && i != ji2Var.s0 && i != ji2Var.p0) {
                                if (i != ji2Var.b1 && i != ji2Var.P0 && i != ji2Var.R0 && i != ji2Var.u0 && i != ji2Var.y0 && i != ji2Var.K0 && i != ji2Var.M0 && i != ji2Var.j1 && i != ji2Var.o0 && i != ji2Var.r0) {
                                    if (i == ji2Var.c1) {
                                        return 4;
                                    }
                                    if (i == ji2Var.B0) {
                                        return 6;
                                    }
                                    if (i != ji2Var.g0 && i != ji2Var.h0 && i != ji2Var.m0 && i != ji2Var.i0 && i != ji2Var.j0 && i != ji2Var.T && i != ji2Var.e0 && i != ji2Var.f0 && i != ji2Var.l0 && i != ji2Var.Q0) {
                                        if (i != ji2Var.Z0 && i != ji2Var.T0 && i != ji2Var.W0 && i != ji2Var.g1) {
                                            if (i == ji2Var.O0) {
                                                return 9;
                                            }
                                            if (i == ji2Var.a1) {
                                                return 10;
                                            }
                                            if (i == ji2Var.f1) {
                                                return 11;
                                            }
                                            if (i != ji2Var.x0 && i != ji2Var.J0 && i != ji2Var.L0) {
                                                if (ji2Var.r0(i)) {
                                                    return 13;
                                                }
                                                if (i == ji2Var.U) {
                                                    return 14;
                                                }
                                                if (i == ji2Var.S0) {
                                                    return 15;
                                                }
                                                if (i != ji2Var.h1 && i != ji2Var.i1 && i != ji2Var.n0) {
                                                    if (i == ji2Var.q0) {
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
    public final void t(defpackage.cj9 r25, int r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fi2.t(cj9, int):void");
    }

    @Override
    public final cj9 x(ViewGroup viewGroup, int i) {
        int i2;
        boolean z;
        k0c k0cVar;
        rya ryaVar;
        rya ryaVar2;
        int i3 = 2;
        int i4 = 0;
        Context context = this.c;
        ji2 ji2Var = this.d;
        switch (i) {
            case 0:
                int i5 = ji2Var.O;
                if (i5 != 0 && i5 != 3) {
                    i2 = 6;
                } else {
                    i2 = 7;
                }
                if (i5 == 0 || i5 == 3) {
                    i3 = 6;
                }
                if (ji2Var.e1 == 0) {
                    z = true;
                } else {
                    z = false;
                }
                xq6 xq6Var = new xq6(i2, i3, null, this.c, z);
                xq6Var.setDelegate(new ei2(this, (byte) 0));
                ryaVar2 = xq6Var;
                ryaVar = ryaVar2;
                break;
            case 1:
                ryaVar = new wxb(context);
                break;
            case 2:
                ryaVar = new uq6(context, null);
                break;
            case 3:
                ryaVar = new aoa(context, (nu9) null);
                break;
            case 4:
                wxb wxbVar = new wxb(context);
                if (ji2Var.s) {
                    wxbVar.setText(wi6.M0(2131747835, null));
                    ryaVar = wxbVar;
                    break;
                } else if (ji2Var.w) {
                    wxbVar.setText(wi6.M0(2131747834, null));
                    ryaVar = wxbVar;
                    break;
                } else {
                    wxbVar.setText(wi6.M0(2131747833, null));
                    ryaVar = wxbVar;
                    break;
                }
            case 5:
                jm5 jm5Var = new jm5(this.c, p0c.F6, 21, 11, false, null);
                jm5Var.setHeight(43);
                ryaVar2 = jm5Var;
                ryaVar = ryaVar2;
                break;
            case 6:
                ryaVar = new fzb(context);
                break;
            case 7:
            case 14:
                ryaVar = new jxb(context);
                break;
            case 8:
                k0cVar = ((e) ji2Var).resourceProvider;
                View ec5Var = new ec5(26, k0cVar, context);
                ec5Var.setBackground(null);
                ryaVar = ec5Var;
                break;
            case 9:
            default:
                rya ryaVar3 = new rya(context, null);
                ryaVar3.b(ji2Var.p1, null, wi6.M0(2131744860, "SlowmodeOff"), wi6.a0(null, null, 2131744859, 5), wi6.a0(null, null, 2131744859, 10), wi6.a0(null, null, 2131744859, 30), wi6.a0(null, null, 2131744861, 1), wi6.a0(null, null, 2131744861, 5), wi6.a0(null, null, 2131744861, 15), wi6.a0(null, null, 2131744864, 1));
                ryaVar3.setCallback(new ei2(this, (byte) 1));
                ryaVar = ryaVar3;
                break;
            case 10:
                ryaVar = new bi6(context, bm.M(40.0f), bm.M(120.0f));
                break;
            case 11:
                po4 po4Var = new po4(context, null);
                po4Var.setIsSingleCell(true);
                po4Var.setViewType(6);
                po4Var.x = false;
                po4Var.setUseHeaderOffset(false);
                po4Var.setPaddingLeft(bm.M(5.0f));
                oi9 oi9Var = new oi9(-1, -1);
                int M = bm.M(12.0f);
                ((ViewGroup.MarginLayoutParams) oi9Var).rightMargin = M;
                ((ViewGroup.MarginLayoutParams) oi9Var).leftMargin = M;
                ((ViewGroup.MarginLayoutParams) oi9Var).topMargin = bm.M(30.0f);
                po4Var.setLayoutParams(oi9Var);
                ryaVar = po4Var;
                break;
            case 12:
                gxb gxbVar = new gxb(23, ji2Var.getResourceProvider(), this.c, false, true);
                gxbVar.x = (byte) 50;
                ryaVar = gxbVar;
                break;
            case 13:
                dj2 dj2Var = new dj2(4, 21, ji2Var.getResourceProvider(), this.c, false);
                dj2Var.getCheckBoxRound().setDrawBackgroundAsArc(14);
                dj2Var.getCheckBoxRound().b(p0c.P6, p0c.a7, p0c.e7);
                dj2Var.setEnabled(true);
                ryaVar = dj2Var;
                break;
            case 15:
                rya ryaVar4 = new rya(context, null);
                Drawable[] drawableArr = {ji2Var.getParentActivity().getDrawable(2131231942), ji2Var.getParentActivity().getDrawable(2131231943), ji2Var.getParentActivity().getDrawable(2131231943), ji2Var.getParentActivity().getDrawable(2131231943), ji2Var.getParentActivity().getDrawable(2131231943)};
                int i6 = ji2Var.s1;
                if (i6 > 0) {
                    i4 = i6 - 1;
                }
                ryaVar4.b(i4, drawableArr, "1", "2", "3", "4", "5");
                ryaVar4.setCallback(new ei2(this, (byte) 2));
                ryaVar2 = ryaVar4;
                ryaVar = ryaVar2;
                break;
            case 16:
                ryaVar = new kxb(context, ji2Var.getResourceProvider());
                break;
            case 17:
                ryaVar = new tya(context, ji2Var.getResourceProvider());
                break;
        }
        return new cj9(ryaVar);
    }
}
