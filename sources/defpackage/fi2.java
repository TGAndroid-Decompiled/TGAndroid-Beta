package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
public final class fi2 extends dg9 {
    public final Context c;
    public final ji2 d;

    public fi2(ji2 ji2Var, Context context) {
        this.d = ji2Var;
        this.c = context;
    }

    @Override
    public final void A(fh9 fh9Var) {
        View view = fh9Var.a;
        if (view instanceof fq6) {
            ((fq6) view).a();
        }
    }

    @Override
    public final boolean D(defpackage.fh9 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fi2.D(fh9):boolean");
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
    public final void t(defpackage.fh9 r25, int r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fi2.t(fh9, int):void");
    }

    @Override
    public final fh9 x(ViewGroup viewGroup, int i) {
        int i2;
        boolean z;
        ayb aybVar;
        qwa qwaVar;
        qwa qwaVar2;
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
                fq6 fq6Var = new fq6(this.c, i2, i3, z, null);
                fq6Var.setDelegate(new ei2(this, (byte) 0));
                qwaVar2 = fq6Var;
                qwaVar = qwaVar2;
                break;
            case 1:
                qwaVar = new ovb(context);
                break;
            case 2:
                qwaVar = new cq6(context, null);
                break;
            case 3:
                qwaVar = new ama(context, (qs9) null);
                break;
            case 4:
                ovb ovbVar = new ovb(context);
                if (ji2Var.s) {
                    ovbVar.setText(ii6.M0(2131747884, null));
                    qwaVar = ovbVar;
                    break;
                } else if (ji2Var.w) {
                    ovbVar.setText(ii6.M0(2131747883, null));
                    qwaVar = ovbVar;
                    break;
                } else {
                    ovbVar.setText(ii6.M0(2131747882, null));
                    qwaVar = ovbVar;
                    break;
                }
            case 5:
                wl5 wl5Var = new wl5(this.c, eyb.F6, 21, 11, false, null);
                wl5Var.setHeight(43);
                qwaVar2 = wl5Var;
                qwaVar = qwaVar2;
                break;
            case 6:
                qwaVar = new wwb(context);
                break;
            case 7:
            case 14:
                qwaVar = new bvb(context);
                break;
            case 8:
                aybVar = ((e) ji2Var).resourceProvider;
                View vb5Var = new vb5(26, aybVar, context);
                vb5Var.setBackground(null);
                qwaVar = vb5Var;
                break;
            case 9:
            default:
                qwa qwaVar3 = new qwa(context, null);
                qwaVar3.b(ji2Var.p1, null, ii6.M0(2131744939, "SlowmodeOff"), ii6.a0(null, null, 2131744938, 5), ii6.a0(null, null, 2131744938, 10), ii6.a0(null, null, 2131744938, 30), ii6.a0(null, null, 2131744940, 1), ii6.a0(null, null, 2131744940, 5), ii6.a0(null, null, 2131744940, 15), ii6.a0(null, null, 2131744943, 1));
                qwaVar3.setCallback(new ei2(this, (byte) 1));
                qwaVar = qwaVar3;
                break;
            case 10:
                qwaVar = new nh6(context, bm.M(40.0f), bm.M(120.0f));
                break;
            case 11:
                ro4 ro4Var = new ro4(context, null);
                ro4Var.setIsSingleCell(true);
                ro4Var.setViewType(6);
                ro4Var.x = false;
                ro4Var.setUseHeaderOffset(false);
                ro4Var.setPaddingLeft(bm.M(5.0f));
                rg9 rg9Var = new rg9(-1, -1);
                int M = bm.M(12.0f);
                ((ViewGroup.MarginLayoutParams) rg9Var).rightMargin = M;
                ((ViewGroup.MarginLayoutParams) rg9Var).leftMargin = M;
                ((ViewGroup.MarginLayoutParams) rg9Var).topMargin = bm.M(30.0f);
                ro4Var.setLayoutParams(rg9Var);
                qwaVar = ro4Var;
                break;
            case 12:
                yub yubVar = new yub(23, ji2Var.getResourceProvider(), this.c, false, true);
                yubVar.x = (byte) 50;
                qwaVar = yubVar;
                break;
            case 13:
                dj2 dj2Var = new dj2(this.c, 4, 21, false, ji2Var.getResourceProvider());
                dj2Var.getCheckBoxRound().setDrawBackgroundAsArc(14);
                dj2Var.getCheckBoxRound().b(eyb.P6, eyb.a7, eyb.e7);
                dj2Var.setEnabled(true);
                qwaVar = dj2Var;
                break;
            case 15:
                qwa qwaVar4 = new qwa(context, null);
                Drawable[] drawableArr = {ji2Var.getParentActivity().getDrawable(2131231938), ji2Var.getParentActivity().getDrawable(2131231939), ji2Var.getParentActivity().getDrawable(2131231939), ji2Var.getParentActivity().getDrawable(2131231939), ji2Var.getParentActivity().getDrawable(2131231939)};
                int i6 = ji2Var.s1;
                if (i6 > 0) {
                    i4 = i6 - 1;
                }
                qwaVar4.b(i4, drawableArr, "1", "2", "3", "4", "5");
                qwaVar4.setCallback(new ei2(this, (byte) 2));
                qwaVar2 = qwaVar4;
                qwaVar = qwaVar2;
                break;
            case 16:
                qwaVar = new cvb(context, ji2Var.getResourceProvider());
                break;
            case 17:
                qwaVar = new swa(context, ji2Var.getResourceProvider());
                break;
        }
        return new fh9(qwaVar);
    }
}
