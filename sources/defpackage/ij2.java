package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
public final class ij2 extends an9 {
    public final Context c;
    public final mj2 d;

    public ij2(mj2 mj2Var, Context context) {
        this.d = mj2Var;
        this.c = context;
    }

    @Override
    public final void A(co9 co9Var) {
        View view = co9Var.a;
        if (view instanceof ov6) {
            ((ov6) view).a();
        }
    }

    @Override
    public final boolean D(defpackage.co9 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ij2.D(co9):boolean");
    }

    public final TLObject E(int i) {
        mj2 mj2Var = this.d;
        int i2 = mj2Var.H0;
        if (i >= i2 && i < mj2Var.I0) {
            return (TLObject) mj2Var.I.get(i - i2);
        }
        int i3 = mj2Var.X0;
        if (i >= i3 && i < mj2Var.Y0) {
            return (TLObject) mj2Var.K.get(i - i3);
        }
        int i4 = mj2Var.a1;
        if (i >= i4 && i < mj2Var.b1) {
            return (TLObject) mj2Var.J.get(i - i4);
        }
        return null;
    }

    @Override
    public final int b() {
        return this.d.g1;
    }

    @Override
    public final int d(int i) {
        mj2 mj2Var = this.d;
        if (i != mj2Var.C0 && i != mj2Var.D0 && i != mj2Var.y0 && i != mj2Var.w0) {
            if (i < mj2Var.H0 || i >= mj2Var.I0) {
                if (i < mj2Var.a1 || i >= mj2Var.b1) {
                    if (i < mj2Var.X0 || i >= mj2Var.Y0) {
                        if (i != mj2Var.F0 && i != mj2Var.J0 && i != mj2Var.K0) {
                            if (i != mj2Var.G0 && i != mj2Var.V && i != mj2Var.Q0 && i != mj2Var.v0 && i != mj2Var.s0) {
                                if (i != mj2Var.e1 && i != mj2Var.S0 && i != mj2Var.U0 && i != mj2Var.x0 && i != mj2Var.B0 && i != mj2Var.N0 && i != mj2Var.P0 && i != mj2Var.m1 && i != mj2Var.r0 && i != mj2Var.u0) {
                                    if (i == mj2Var.f1) {
                                        return 4;
                                    }
                                    if (i == mj2Var.E0) {
                                        return 6;
                                    }
                                    if (i != mj2Var.j0 && i != mj2Var.k0 && i != mj2Var.p0 && i != mj2Var.l0 && i != mj2Var.m0 && i != mj2Var.W && i != mj2Var.h0 && i != mj2Var.i0 && i != mj2Var.o0 && i != mj2Var.T0) {
                                        if (i != mj2Var.c1 && i != mj2Var.W0 && i != mj2Var.Z0 && i != mj2Var.j1) {
                                            if (i == mj2Var.R0) {
                                                return 9;
                                            }
                                            if (i == mj2Var.d1) {
                                                return 10;
                                            }
                                            if (i == mj2Var.i1) {
                                                return 11;
                                            }
                                            if (i != mj2Var.A0 && i != mj2Var.M0 && i != mj2Var.O0) {
                                                if (mj2Var.x0(i)) {
                                                    return 13;
                                                }
                                                if (i == mj2Var.X) {
                                                    return 14;
                                                }
                                                if (i == mj2Var.V0) {
                                                    return 15;
                                                }
                                                if (i != mj2Var.k1 && i != mj2Var.l1 && i != mj2Var.q0) {
                                                    if (i == mj2Var.t0) {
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
    public final void t(defpackage.co9 r24, int r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ij2.t(co9, int):void");
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        int i2;
        boolean z;
        f6c f6cVar;
        o4b o4bVar;
        o4b o4bVar2;
        int i3 = 2;
        int i4 = 0;
        Context context = this.c;
        mj2 mj2Var = this.d;
        switch (i) {
            case 0:
                int i5 = mj2Var.R;
                if (i5 != 0 && i5 != 3) {
                    i2 = 6;
                } else {
                    i2 = 7;
                }
                if (i5 == 0 || i5 == 3) {
                    i3 = 6;
                }
                if (mj2Var.h1 == 0) {
                    z = true;
                } else {
                    z = false;
                }
                ov6 ov6Var = new ov6(this.c, i2, i3, z, null);
                ov6Var.setDelegate(new hj2(this, (byte) 0));
                o4bVar2 = ov6Var;
                o4bVar = o4bVar2;
                break;
            case 1:
                o4bVar = new r3c(context);
                break;
            case 2:
                o4bVar = new lv6(context, null);
                break;
            case 3:
                o4bVar = new aua(context, (le9) null);
                break;
            case 4:
                r3c r3cVar = new r3c(context);
                if (mj2Var.s) {
                    r3cVar.setText(on6.M0(2131747848, null));
                    o4bVar = r3cVar;
                    break;
                } else if (mj2Var.w) {
                    r3cVar.setText(on6.M0(2131747847, null));
                    o4bVar = r3cVar;
                    break;
                } else {
                    r3cVar.setText(on6.M0(2131747846, null));
                    o4bVar = r3cVar;
                    break;
                }
            case 5:
                qq5 qq5Var = new qq5(this.c, j6c.F6, 21, 11, false, null);
                qq5Var.setHeight(43);
                o4bVar2 = qq5Var;
                o4bVar = o4bVar2;
                break;
            case 6:
                o4bVar = new z4c(context);
                break;
            case 7:
            case 14:
                o4bVar = new e3c(context);
                break;
            case 8:
                f6cVar = ((e) mj2Var).resourceProvider;
                View og5Var = new og5(26, f6cVar, context);
                og5Var.setBackground(null);
                o4bVar = og5Var;
                break;
            case 9:
            default:
                o4b o4bVar3 = new o4b(context, null);
                o4bVar3.b(mj2Var.s1, null, on6.M0(2131744903, "SlowmodeOff"), on6.a0(null, null, 2131744902, 5), on6.a0(null, null, 2131744902, 10), on6.a0(null, null, 2131744902, 30), on6.a0(null, null, 2131744904, 1), on6.a0(null, null, 2131744904, 5), on6.a0(null, null, 2131744904, 15), on6.a0(null, null, 2131744907, 1));
                o4bVar3.setCallback(new hj2(this, (byte) 1));
                o4bVar = o4bVar3;
                break;
            case 10:
                o4bVar = new tm6(context, cm.M(40.0f), cm.M(120.0f));
                break;
            case 11:
                js4 js4Var = new js4(context, null);
                js4Var.setIsSingleCell(true);
                js4Var.setViewType(6);
                js4Var.x = false;
                js4Var.setUseHeaderOffset(false);
                js4Var.setPaddingLeft(cm.M(5.0f));
                on9 on9Var = new on9(-1, -1);
                int M = cm.M(12.0f);
                ((ViewGroup.MarginLayoutParams) on9Var).rightMargin = M;
                ((ViewGroup.MarginLayoutParams) on9Var).leftMargin = M;
                ((ViewGroup.MarginLayoutParams) on9Var).topMargin = cm.M(30.0f);
                js4Var.setLayoutParams(on9Var);
                o4bVar = js4Var;
                break;
            case 12:
                b3c b3cVar = new b3c(23, mj2Var.getResourceProvider(), this.c, false, true);
                b3cVar.x = (byte) 50;
                o4bVar = b3cVar;
                break;
            case 13:
                gk2 gk2Var = new gk2(this.c, 4, 21, false, mj2Var.getResourceProvider());
                gk2Var.getCheckBoxRound().setDrawBackgroundAsArc(14);
                gk2Var.getCheckBoxRound().b(j6c.P6, j6c.a7, j6c.e7);
                gk2Var.setEnabled(true);
                o4bVar = gk2Var;
                break;
            case 15:
                o4b o4bVar4 = new o4b(context, null);
                Drawable[] drawableArr = {mj2Var.getParentActivity().getDrawable(2131231942), mj2Var.getParentActivity().getDrawable(2131231943), mj2Var.getParentActivity().getDrawable(2131231943), mj2Var.getParentActivity().getDrawable(2131231943), mj2Var.getParentActivity().getDrawable(2131231943)};
                int i6 = mj2Var.v1;
                if (i6 > 0) {
                    i4 = i6 - 1;
                }
                o4bVar4.b(i4, drawableArr, "1", "2", "3", "4", "5");
                o4bVar4.setCallback(new hj2(this, (byte) 2));
                o4bVar2 = o4bVar4;
                o4bVar = o4bVar2;
                break;
            case 16:
                o4bVar = new f3c(context, mj2Var.getResourceProvider());
                break;
            case 17:
                o4bVar = new q4b(context, mj2Var.getResourceProvider());
                break;
        }
        return new co9(o4bVar);
    }
}
