package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
public final class kk2 extends tn9 {
    public final Context c;
    public final ok2 d;

    public kk2(ok2 ok2Var, Context context) {
        this.d = ok2Var;
        this.c = context;
    }

    @Override
    public final void A(vo9 vo9Var) {
        View view = vo9Var.a;
        if (view instanceof ww6) {
            ((ww6) view).a();
        }
    }

    @Override
    public final boolean D(defpackage.vo9 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kk2.D(vo9):boolean");
    }

    public final TLObject E(int i) {
        ok2 ok2Var = this.d;
        int i2 = ok2Var.H0;
        if (i >= i2 && i < ok2Var.I0) {
            return (TLObject) ok2Var.I.get(i - i2);
        }
        int i3 = ok2Var.X0;
        if (i >= i3 && i < ok2Var.Y0) {
            return (TLObject) ok2Var.K.get(i - i3);
        }
        int i4 = ok2Var.a1;
        if (i >= i4 && i < ok2Var.b1) {
            return (TLObject) ok2Var.J.get(i - i4);
        }
        return null;
    }

    @Override
    public final int b() {
        return this.d.g1;
    }

    @Override
    public final int d(int i) {
        ok2 ok2Var = this.d;
        if (i != ok2Var.C0 && i != ok2Var.D0 && i != ok2Var.y0 && i != ok2Var.w0) {
            if (i < ok2Var.H0 || i >= ok2Var.I0) {
                if (i < ok2Var.a1 || i >= ok2Var.b1) {
                    if (i < ok2Var.X0 || i >= ok2Var.Y0) {
                        if (i != ok2Var.F0 && i != ok2Var.J0 && i != ok2Var.K0) {
                            if (i != ok2Var.G0 && i != ok2Var.V && i != ok2Var.Q0 && i != ok2Var.v0 && i != ok2Var.s0) {
                                if (i != ok2Var.e1 && i != ok2Var.S0 && i != ok2Var.U0 && i != ok2Var.x0 && i != ok2Var.B0 && i != ok2Var.N0 && i != ok2Var.P0 && i != ok2Var.m1 && i != ok2Var.r0 && i != ok2Var.u0) {
                                    if (i == ok2Var.f1) {
                                        return 4;
                                    }
                                    if (i == ok2Var.E0) {
                                        return 6;
                                    }
                                    if (i != ok2Var.j0 && i != ok2Var.k0 && i != ok2Var.p0 && i != ok2Var.l0 && i != ok2Var.m0 && i != ok2Var.W && i != ok2Var.h0 && i != ok2Var.i0 && i != ok2Var.o0 && i != ok2Var.T0) {
                                        if (i != ok2Var.c1 && i != ok2Var.W0 && i != ok2Var.Z0 && i != ok2Var.j1) {
                                            if (i == ok2Var.R0) {
                                                return 9;
                                            }
                                            if (i == ok2Var.d1) {
                                                return 10;
                                            }
                                            if (i == ok2Var.i1) {
                                                return 11;
                                            }
                                            if (i != ok2Var.A0 && i != ok2Var.M0 && i != ok2Var.O0) {
                                                if (ok2Var.y0(i)) {
                                                    return 13;
                                                }
                                                if (i == ok2Var.X) {
                                                    return 14;
                                                }
                                                if (i == ok2Var.V0) {
                                                    return 15;
                                                }
                                                if (i != ok2Var.k1 && i != ok2Var.l1 && i != ok2Var.q0) {
                                                    if (i == ok2Var.t0) {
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
    public final void t(defpackage.vo9 r24, int r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kk2.t(vo9, int):void");
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        int i2;
        boolean z;
        z6c z6cVar;
        m5b m5bVar;
        m5b m5bVar2;
        int i3 = 2;
        int i4 = 0;
        Context context = this.c;
        ok2 ok2Var = this.d;
        switch (i) {
            case 0:
                int i5 = ok2Var.R;
                if (i5 != 0 && i5 != 3) {
                    i2 = 6;
                } else {
                    i2 = 7;
                }
                if (i5 == 0 || i5 == 3) {
                    i3 = 6;
                }
                if (ok2Var.h1 == 0) {
                    z = true;
                } else {
                    z = false;
                }
                ww6 ww6Var = new ww6(i2, i3, null, this.c, z);
                ww6Var.setDelegate(new jk2(this, (byte) 0));
                m5bVar2 = ww6Var;
                m5bVar = m5bVar2;
                break;
            case 1:
                m5bVar = new m4c(context);
                break;
            case 2:
                m5bVar = new sw6(context, null);
                break;
            case 3:
                m5bVar = new qua(context, (hd9) null);
                break;
            case 4:
                m4c m4cVar = new m4c(context);
                if (ok2Var.s) {
                    m4cVar.setText(uo6.M0(2131747807, null));
                    m5bVar = m4cVar;
                    break;
                } else if (ok2Var.w) {
                    m4cVar.setText(uo6.M0(2131747806, null));
                    m5bVar = m4cVar;
                    break;
                } else {
                    m4cVar.setText(uo6.M0(2131747805, null));
                    m5bVar = m4cVar;
                    break;
                }
            case 5:
                tr5 tr5Var = new tr5(this.c, d7c.F6, 21, 11, false, null);
                tr5Var.setHeight(43);
                m5bVar2 = tr5Var;
                m5bVar = m5bVar2;
                break;
            case 6:
                m5bVar = new u5c(context);
                break;
            case 7:
            case 14:
                m5bVar = new z3c(context);
                break;
            case 8:
                z6cVar = ((e) ok2Var).resourceProvider;
                View rh5Var = new rh5(26, z6cVar, context);
                rh5Var.setBackground(null);
                m5bVar = rh5Var;
                break;
            case 9:
            default:
                m5b m5bVar3 = new m5b(context, null);
                m5bVar3.b(ok2Var.s1, null, uo6.M0(2131744832, "SlowmodeOff"), uo6.a0(null, null, 2131744831, 5), uo6.a0(null, null, 2131744831, 10), uo6.a0(null, null, 2131744831, 30), uo6.a0(null, null, 2131744833, 1), uo6.a0(null, null, 2131744833, 5), uo6.a0(null, null, 2131744833, 15), uo6.a0(null, null, 2131744836, 1));
                m5bVar3.setCallback(new jk2(this, (byte) 1));
                m5bVar = m5bVar3;
                break;
            case 10:
                m5bVar = new zn6(context, cn.M(40.0f), cn.M(120.0f));
                break;
            case 11:
                nt4 nt4Var = new nt4(context, null);
                nt4Var.setIsSingleCell(true);
                nt4Var.setViewType(6);
                nt4Var.x = false;
                nt4Var.setUseHeaderOffset(false);
                nt4Var.setPaddingLeft(cn.M(5.0f));
                ho9 ho9Var = new ho9(-1, -1);
                int M = cn.M(12.0f);
                ((ViewGroup.MarginLayoutParams) ho9Var).rightMargin = M;
                ((ViewGroup.MarginLayoutParams) ho9Var).leftMargin = M;
                ((ViewGroup.MarginLayoutParams) ho9Var).topMargin = cn.M(30.0f);
                nt4Var.setLayoutParams(ho9Var);
                m5bVar = nt4Var;
                break;
            case 12:
                w3c w3cVar = new w3c(23, ok2Var.getResourceProvider(), this.c, false, true);
                w3cVar.x = (byte) 50;
                m5bVar = w3cVar;
                break;
            case 13:
                hl2 hl2Var = new hl2(4, 21, ok2Var.getResourceProvider(), this.c, false);
                hl2Var.getCheckBoxRound().setDrawBackgroundAsArc(14);
                hl2Var.getCheckBoxRound().b(d7c.P6, d7c.a7, d7c.e7);
                hl2Var.setEnabled(true);
                m5bVar = hl2Var;
                break;
            case 15:
                m5b m5bVar4 = new m5b(context, null);
                Drawable[] drawableArr = {ok2Var.getParentActivity().getDrawable(2131231943), ok2Var.getParentActivity().getDrawable(2131231944), ok2Var.getParentActivity().getDrawable(2131231944), ok2Var.getParentActivity().getDrawable(2131231944), ok2Var.getParentActivity().getDrawable(2131231944)};
                int i6 = ok2Var.v1;
                if (i6 > 0) {
                    i4 = i6 - 1;
                }
                m5bVar4.b(i4, drawableArr, "1", "2", "3", "4", "5");
                m5bVar4.setCallback(new jk2(this, (byte) 2));
                m5bVar2 = m5bVar4;
                m5bVar = m5bVar2;
                break;
            case 16:
                m5bVar = new a4c(context, ok2Var.getResourceProvider());
                break;
            case 17:
                m5bVar = new o5b(context, ok2Var.getResourceProvider());
                break;
        }
        return new vo9(m5bVar);
    }
}
