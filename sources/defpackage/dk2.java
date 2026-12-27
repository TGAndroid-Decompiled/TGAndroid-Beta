package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
public final class dk2 extends no9 {
    public final Context c;
    public final hk2 d;

    public dk2(hk2 hk2Var, Context context) {
        this.d = hk2Var;
        this.c = context;
    }

    @Override
    public final void A(pp9 pp9Var) {
        View view = pp9Var.a;
        if (view instanceof sw6) {
            ((sw6) view).a();
        }
    }

    @Override
    public final boolean D(defpackage.pp9 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dk2.D(pp9):boolean");
    }

    public final TLObject E(int i) {
        hk2 hk2Var = this.d;
        int i2 = hk2Var.H0;
        if (i >= i2 && i < hk2Var.I0) {
            return (TLObject) hk2Var.I.get(i - i2);
        }
        int i3 = hk2Var.X0;
        if (i >= i3 && i < hk2Var.Y0) {
            return (TLObject) hk2Var.K.get(i - i3);
        }
        int i4 = hk2Var.a1;
        if (i >= i4 && i < hk2Var.b1) {
            return (TLObject) hk2Var.J.get(i - i4);
        }
        return null;
    }

    @Override
    public final int b() {
        return this.d.g1;
    }

    @Override
    public final int d(int i) {
        hk2 hk2Var = this.d;
        if (i != hk2Var.C0 && i != hk2Var.D0 && i != hk2Var.y0 && i != hk2Var.w0) {
            if (i < hk2Var.H0 || i >= hk2Var.I0) {
                if (i < hk2Var.a1 || i >= hk2Var.b1) {
                    if (i < hk2Var.X0 || i >= hk2Var.Y0) {
                        if (i != hk2Var.F0 && i != hk2Var.J0 && i != hk2Var.K0) {
                            if (i != hk2Var.G0 && i != hk2Var.V && i != hk2Var.Q0 && i != hk2Var.v0 && i != hk2Var.s0) {
                                if (i != hk2Var.e1 && i != hk2Var.S0 && i != hk2Var.U0 && i != hk2Var.x0 && i != hk2Var.B0 && i != hk2Var.N0 && i != hk2Var.P0 && i != hk2Var.m1 && i != hk2Var.r0 && i != hk2Var.u0) {
                                    if (i == hk2Var.f1) {
                                        return 4;
                                    }
                                    if (i == hk2Var.E0) {
                                        return 6;
                                    }
                                    if (i != hk2Var.j0 && i != hk2Var.k0 && i != hk2Var.p0 && i != hk2Var.l0 && i != hk2Var.m0 && i != hk2Var.W && i != hk2Var.h0 && i != hk2Var.i0 && i != hk2Var.o0 && i != hk2Var.T0) {
                                        if (i != hk2Var.c1 && i != hk2Var.W0 && i != hk2Var.Z0 && i != hk2Var.j1) {
                                            if (i == hk2Var.R0) {
                                                return 9;
                                            }
                                            if (i == hk2Var.d1) {
                                                return 10;
                                            }
                                            if (i == hk2Var.i1) {
                                                return 11;
                                            }
                                            if (i != hk2Var.A0 && i != hk2Var.M0 && i != hk2Var.O0) {
                                                if (hk2Var.y0(i)) {
                                                    return 13;
                                                }
                                                if (i == hk2Var.X) {
                                                    return 14;
                                                }
                                                if (i == hk2Var.V0) {
                                                    return 15;
                                                }
                                                if (i != hk2Var.k1 && i != hk2Var.l1 && i != hk2Var.q0) {
                                                    if (i == hk2Var.t0) {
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
    public final void t(defpackage.pp9 r24, int r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dk2.t(pp9, int):void");
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        int i2;
        boolean z;
        krd krdVar;
        e6b e6bVar;
        e6b e6bVar2;
        int i3 = 2;
        int i4 = 0;
        Context context = this.c;
        hk2 hk2Var = this.d;
        switch (i) {
            case 0:
                int i5 = hk2Var.R;
                if (i5 != 0 && i5 != 3) {
                    i2 = 6;
                } else {
                    i2 = 7;
                }
                if (i5 == 0 || i5 == 3) {
                    i3 = 6;
                }
                if (hk2Var.h1 == 0) {
                    z = true;
                } else {
                    z = false;
                }
                sw6 sw6Var = new sw6(i2, i3, null, this.c, z);
                sw6Var.setDelegate(new ck2(this, (byte) 0));
                e6bVar2 = sw6Var;
                e6bVar = e6bVar2;
                break;
            case 1:
                e6bVar = new xod(context);
                break;
            case 2:
                e6bVar = new ow6(context, null);
                break;
            case 3:
                e6bVar = new iva(context, (de9) null);
                break;
            case 4:
                xod xodVar = new xod(context);
                if (hk2Var.s) {
                    xodVar.setText(qo6.M0(2131747807, null));
                    e6bVar = xodVar;
                    break;
                } else if (hk2Var.w) {
                    xodVar.setText(qo6.M0(2131747806, null));
                    e6bVar = xodVar;
                    break;
                } else {
                    xodVar.setText(qo6.M0(2131747805, null));
                    e6bVar = xodVar;
                    break;
                }
            case 5:
                or5 or5Var = new or5(this.c, ord.F6, 21, 11, false, null);
                or5Var.setHeight(43);
                e6bVar2 = or5Var;
                e6bVar = e6bVar2;
                break;
            case 6:
                e6bVar = new fqd(context);
                break;
            case 7:
            case 14:
                e6bVar = new kod(context);
                break;
            case 8:
                krdVar = ((e) hk2Var).resourceProvider;
                View mh5Var = new mh5(26, krdVar, context);
                mh5Var.setBackground(null);
                e6bVar = mh5Var;
                break;
            case 9:
            default:
                e6b e6bVar3 = new e6b(context, null);
                e6bVar3.b(hk2Var.s1, null, qo6.M0(2131744832, "SlowmodeOff"), qo6.a0(null, null, 2131744831, 5), qo6.a0(null, null, 2131744831, 10), qo6.a0(null, null, 2131744831, 30), qo6.a0(null, null, 2131744833, 1), qo6.a0(null, null, 2131744833, 5), qo6.a0(null, null, 2131744833, 15), qo6.a0(null, null, 2131744836, 1));
                e6bVar3.setCallback(new ck2(this, (byte) 1));
                e6bVar = e6bVar3;
                break;
            case 10:
                e6bVar = new vn6(context, an.M(40.0f), an.M(120.0f));
                break;
            case 11:
                it4 it4Var = new it4(context, null);
                it4Var.setIsSingleCell(true);
                it4Var.setViewType(6);
                it4Var.x = false;
                it4Var.setUseHeaderOffset(false);
                it4Var.setPaddingLeft(an.M(5.0f));
                bp9 bp9Var = new bp9(-1, -1);
                int M = an.M(12.0f);
                ((ViewGroup.MarginLayoutParams) bp9Var).rightMargin = M;
                ((ViewGroup.MarginLayoutParams) bp9Var).leftMargin = M;
                ((ViewGroup.MarginLayoutParams) bp9Var).topMargin = an.M(30.0f);
                it4Var.setLayoutParams(bp9Var);
                e6bVar = it4Var;
                break;
            case 12:
                hod hodVar = new hod(23, hk2Var.getResourceProvider(), this.c, false, true);
                hodVar.x = (byte) 50;
                e6bVar = hodVar;
                break;
            case 13:
                al2 al2Var = new al2(4, 21, hk2Var.getResourceProvider(), this.c, false);
                al2Var.getCheckBoxRound().setDrawBackgroundAsArc(14);
                al2Var.getCheckBoxRound().b(ord.P6, ord.a7, ord.e7);
                al2Var.setEnabled(true);
                e6bVar = al2Var;
                break;
            case 15:
                e6b e6bVar4 = new e6b(context, null);
                Drawable[] drawableArr = {hk2Var.getParentActivity().getDrawable(2131231943), hk2Var.getParentActivity().getDrawable(2131231944), hk2Var.getParentActivity().getDrawable(2131231944), hk2Var.getParentActivity().getDrawable(2131231944), hk2Var.getParentActivity().getDrawable(2131231944)};
                int i6 = hk2Var.v1;
                if (i6 > 0) {
                    i4 = i6 - 1;
                }
                e6bVar4.b(i4, drawableArr, "1", "2", "3", "4", "5");
                e6bVar4.setCallback(new ck2(this, (byte) 2));
                e6bVar2 = e6bVar4;
                e6bVar = e6bVar2;
                break;
            case 16:
                e6bVar = new lod(context, hk2Var.getResourceProvider());
                break;
            case 17:
                e6bVar = new g6b(context, hk2Var.getResourceProvider());
                break;
        }
        return new pp9(e6bVar);
    }
}
