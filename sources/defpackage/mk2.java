package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
public final class mk2 extends to9 {
    public final Context c;
    public final qk2 d;

    public mk2(qk2 qk2Var, Context context) {
        this.d = qk2Var;
        this.c = context;
    }

    @Override
    public final void A(vp9 vp9Var) {
        View view = vp9Var.a;
        if (view instanceof yw6) {
            ((yw6) view).a();
        }
    }

    @Override
    public final boolean D(defpackage.vp9 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mk2.D(vp9):boolean");
    }

    public final TLObject E(int i) {
        qk2 qk2Var = this.d;
        int i2 = qk2Var.H0;
        if (i >= i2 && i < qk2Var.I0) {
            return (TLObject) qk2Var.I.get(i - i2);
        }
        int i3 = qk2Var.X0;
        if (i >= i3 && i < qk2Var.Y0) {
            return (TLObject) qk2Var.K.get(i - i3);
        }
        int i4 = qk2Var.a1;
        if (i >= i4 && i < qk2Var.b1) {
            return (TLObject) qk2Var.J.get(i - i4);
        }
        return null;
    }

    @Override
    public final int b() {
        return this.d.g1;
    }

    @Override
    public final int d(int i) {
        qk2 qk2Var = this.d;
        if (i != qk2Var.C0 && i != qk2Var.D0 && i != qk2Var.y0 && i != qk2Var.w0) {
            if (i < qk2Var.H0 || i >= qk2Var.I0) {
                if (i < qk2Var.a1 || i >= qk2Var.b1) {
                    if (i < qk2Var.X0 || i >= qk2Var.Y0) {
                        if (i != qk2Var.F0 && i != qk2Var.J0 && i != qk2Var.K0) {
                            if (i != qk2Var.G0 && i != qk2Var.V && i != qk2Var.Q0 && i != qk2Var.v0 && i != qk2Var.s0) {
                                if (i != qk2Var.e1 && i != qk2Var.S0 && i != qk2Var.U0 && i != qk2Var.x0 && i != qk2Var.B0 && i != qk2Var.N0 && i != qk2Var.P0 && i != qk2Var.m1 && i != qk2Var.r0 && i != qk2Var.u0) {
                                    if (i == qk2Var.f1) {
                                        return 4;
                                    }
                                    if (i == qk2Var.E0) {
                                        return 6;
                                    }
                                    if (i != qk2Var.j0 && i != qk2Var.k0 && i != qk2Var.p0 && i != qk2Var.l0 && i != qk2Var.m0 && i != qk2Var.W && i != qk2Var.h0 && i != qk2Var.i0 && i != qk2Var.o0 && i != qk2Var.T0) {
                                        if (i != qk2Var.c1 && i != qk2Var.W0 && i != qk2Var.Z0 && i != qk2Var.j1) {
                                            if (i == qk2Var.R0) {
                                                return 9;
                                            }
                                            if (i == qk2Var.d1) {
                                                return 10;
                                            }
                                            if (i == qk2Var.i1) {
                                                return 11;
                                            }
                                            if (i != qk2Var.A0 && i != qk2Var.M0 && i != qk2Var.O0) {
                                                if (qk2Var.y0(i)) {
                                                    return 13;
                                                }
                                                if (i == qk2Var.X) {
                                                    return 14;
                                                }
                                                if (i == qk2Var.V0) {
                                                    return 15;
                                                }
                                                if (i != qk2Var.k1 && i != qk2Var.l1 && i != qk2Var.q0) {
                                                    if (i == qk2Var.t0) {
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
    public final void t(defpackage.vp9 r24, int r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mk2.t(vp9, int):void");
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        int i2;
        boolean z;
        h8c h8cVar;
        l6b l6bVar;
        l6b l6bVar2;
        int i3 = 2;
        int i4 = 0;
        Context context = this.c;
        qk2 qk2Var = this.d;
        switch (i) {
            case 0:
                int i5 = qk2Var.R;
                if (i5 != 0 && i5 != 3) {
                    i2 = 6;
                } else {
                    i2 = 7;
                }
                if (i5 == 0 || i5 == 3) {
                    i3 = 6;
                }
                if (qk2Var.h1 == 0) {
                    z = true;
                } else {
                    z = false;
                }
                yw6 yw6Var = new yw6(i2, i3, null, this.c, z);
                yw6Var.setDelegate(new lk2(this, (byte) 0));
                l6bVar2 = yw6Var;
                l6bVar = l6bVar2;
                break;
            case 1:
                l6bVar = new s5c(context);
                break;
            case 2:
                l6bVar = new vw6(context, null);
                break;
            case 3:
                l6bVar = new qva(context, (dg9) null);
                break;
            case 4:
                s5c s5cVar = new s5c(context);
                if (qk2Var.s) {
                    s5cVar.setText(xo6.M0(2131747804, null));
                    l6bVar = s5cVar;
                    break;
                } else if (qk2Var.w) {
                    s5cVar.setText(xo6.M0(2131747803, null));
                    l6bVar = s5cVar;
                    break;
                } else {
                    s5cVar.setText(xo6.M0(2131747802, null));
                    l6bVar = s5cVar;
                    break;
                }
            case 5:
                xr5 xr5Var = new xr5(this.c, l8c.F6, 21, 11, false, null);
                xr5Var.setHeight(43);
                l6bVar2 = xr5Var;
                l6bVar = l6bVar2;
                break;
            case 6:
                l6bVar = new b7c(context);
                break;
            case 7:
            case 14:
                l6bVar = new f5c(context);
                break;
            case 8:
                h8cVar = ((e) qk2Var).resourceProvider;
                View vh5Var = new vh5(26, h8cVar, context);
                vh5Var.setBackground(null);
                l6bVar = vh5Var;
                break;
            case 9:
            default:
                l6b l6bVar3 = new l6b(context, null);
                l6bVar3.b(qk2Var.s1, null, xo6.M0(2131744829, "SlowmodeOff"), xo6.a0(null, null, 2131744828, 5), xo6.a0(null, null, 2131744828, 10), xo6.a0(null, null, 2131744828, 30), xo6.a0(null, null, 2131744830, 1), xo6.a0(null, null, 2131744830, 5), xo6.a0(null, null, 2131744830, 15), xo6.a0(null, null, 2131744833, 1));
                l6bVar3.setCallback(new lk2(this, (byte) 1));
                l6bVar = l6bVar3;
                break;
            case 10:
                l6bVar = new co6(context, cn.M(40.0f), cn.M(120.0f));
                break;
            case 11:
                pt4 pt4Var = new pt4(context, null);
                pt4Var.setIsSingleCell(true);
                pt4Var.setViewType(6);
                pt4Var.x = false;
                pt4Var.setUseHeaderOffset(false);
                pt4Var.setPaddingLeft(cn.M(5.0f));
                hp9 hp9Var = new hp9(-1, -1);
                int M = cn.M(12.0f);
                ((ViewGroup.MarginLayoutParams) hp9Var).rightMargin = M;
                ((ViewGroup.MarginLayoutParams) hp9Var).leftMargin = M;
                ((ViewGroup.MarginLayoutParams) hp9Var).topMargin = cn.M(30.0f);
                pt4Var.setLayoutParams(hp9Var);
                l6bVar = pt4Var;
                break;
            case 12:
                c5c c5cVar = new c5c(23, qk2Var.getResourceProvider(), this.c, false, true);
                c5cVar.x = (byte) 50;
                l6bVar = c5cVar;
                break;
            case 13:
                jl2 jl2Var = new jl2(4, 21, qk2Var.getResourceProvider(), this.c, false);
                jl2Var.getCheckBoxRound().setDrawBackgroundAsArc(14);
                jl2Var.getCheckBoxRound().b(l8c.P6, l8c.a7, l8c.e7);
                jl2Var.setEnabled(true);
                l6bVar = jl2Var;
                break;
            case 15:
                l6b l6bVar4 = new l6b(context, null);
                Drawable[] drawableArr = {qk2Var.getParentActivity().getDrawable(2131231943), qk2Var.getParentActivity().getDrawable(2131231944), qk2Var.getParentActivity().getDrawable(2131231944), qk2Var.getParentActivity().getDrawable(2131231944), qk2Var.getParentActivity().getDrawable(2131231944)};
                int i6 = qk2Var.v1;
                if (i6 > 0) {
                    i4 = i6 - 1;
                }
                l6bVar4.b(i4, drawableArr, "1", "2", "3", "4", "5");
                l6bVar4.setCallback(new lk2(this, (byte) 2));
                l6bVar2 = l6bVar4;
                l6bVar = l6bVar2;
                break;
            case 16:
                l6bVar = new g5c(context, qk2Var.getResourceProvider());
                break;
            case 17:
                l6bVar = new n6b(context, qk2Var.getResourceProvider());
                break;
        }
        return new vp9(l6bVar);
    }
}
