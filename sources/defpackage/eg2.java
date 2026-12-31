package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
public final class eg2 extends qb9 {
    public final Context c;
    public final ig2 d;

    public eg2(ig2 ig2Var, Context context) {
        this.d = ig2Var;
        this.c = context;
    }

    @Override
    public final void A(rc9 rc9Var) {
        View view = rc9Var.a;
        if (view instanceof nn6) {
            ((nn6) view).a();
        }
    }

    @Override
    public final boolean D(defpackage.rc9 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eg2.D(rc9):boolean");
    }

    public final TLObject E(int i) {
        ig2 ig2Var = this.d;
        int i2 = ig2Var.H0;
        if (i >= i2 && i < ig2Var.I0) {
            return (TLObject) ig2Var.I.get(i - i2);
        }
        int i3 = ig2Var.X0;
        if (i >= i3 && i < ig2Var.Y0) {
            return (TLObject) ig2Var.K.get(i - i3);
        }
        int i4 = ig2Var.a1;
        if (i >= i4 && i < ig2Var.b1) {
            return (TLObject) ig2Var.J.get(i - i4);
        }
        return null;
    }

    @Override
    public final int b() {
        return this.d.g1;
    }

    @Override
    public final int d(int i) {
        ig2 ig2Var = this.d;
        if (i != ig2Var.C0 && i != ig2Var.D0 && i != ig2Var.y0 && i != ig2Var.w0) {
            if (i < ig2Var.H0 || i >= ig2Var.I0) {
                if (i < ig2Var.a1 || i >= ig2Var.b1) {
                    if (i < ig2Var.X0 || i >= ig2Var.Y0) {
                        if (i != ig2Var.F0 && i != ig2Var.J0 && i != ig2Var.K0) {
                            if (i != ig2Var.G0 && i != ig2Var.V && i != ig2Var.Q0 && i != ig2Var.v0 && i != ig2Var.s0) {
                                if (i != ig2Var.e1 && i != ig2Var.S0 && i != ig2Var.U0 && i != ig2Var.x0 && i != ig2Var.B0 && i != ig2Var.N0 && i != ig2Var.P0 && i != ig2Var.m1 && i != ig2Var.r0 && i != ig2Var.u0) {
                                    if (i == ig2Var.f1) {
                                        return 4;
                                    }
                                    if (i == ig2Var.E0) {
                                        return 6;
                                    }
                                    if (i != ig2Var.j0 && i != ig2Var.k0 && i != ig2Var.p0 && i != ig2Var.l0 && i != ig2Var.m0 && i != ig2Var.W && i != ig2Var.h0 && i != ig2Var.i0 && i != ig2Var.o0 && i != ig2Var.T0) {
                                        if (i != ig2Var.c1 && i != ig2Var.W0 && i != ig2Var.Z0 && i != ig2Var.j1) {
                                            if (i == ig2Var.R0) {
                                                return 9;
                                            }
                                            if (i == ig2Var.d1) {
                                                return 10;
                                            }
                                            if (i == ig2Var.i1) {
                                                return 11;
                                            }
                                            if (i != ig2Var.A0 && i != ig2Var.M0 && i != ig2Var.O0) {
                                                if (ig2Var.x0(i)) {
                                                    return 13;
                                                }
                                                if (i == ig2Var.X) {
                                                    return 14;
                                                }
                                                if (i == ig2Var.V0) {
                                                    return 15;
                                                }
                                                if (i != ig2Var.k1 && i != ig2Var.l1 && i != ig2Var.q0) {
                                                    if (i == ig2Var.t0) {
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
    public final void t(defpackage.rc9 r24, int r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eg2.t(rc9, int):void");
    }

    @Override
    public final rc9 x(ViewGroup viewGroup, int i) {
        int i2;
        boolean z;
        wue wueVar;
        fqa fqaVar;
        fqa fqaVar2;
        int i3 = 2;
        int i4 = 0;
        Context context = this.c;
        ig2 ig2Var = this.d;
        switch (i) {
            case 0:
                int i5 = ig2Var.R;
                if (i5 != 0 && i5 != 3) {
                    i2 = 6;
                } else {
                    i2 = 7;
                }
                if (i5 == 0 || i5 == 3) {
                    i3 = 6;
                }
                if (ig2Var.h1 == 0) {
                    z = true;
                } else {
                    z = false;
                }
                nn6 nn6Var = new nn6(i2, i3, null, this.c, z);
                nn6Var.setDelegate(new dg2(this, (byte) 0));
                fqaVar2 = nn6Var;
                fqaVar = fqaVar2;
                break;
            case 1:
                fqaVar = new hse(context);
                break;
            case 2:
                fqaVar = new kn6(context, null);
                break;
            case 3:
                fqaVar = new iga(context, (dd8) null);
                break;
            case 4:
                hse hseVar = new hse(context);
                if (ig2Var.s) {
                    hseVar.setText(rf6.M0(2131747774, null));
                    fqaVar = hseVar;
                    break;
                } else if (ig2Var.w) {
                    hseVar.setText(rf6.M0(2131747773, null));
                    fqaVar = hseVar;
                    break;
                } else {
                    hseVar.setText(rf6.M0(2131747772, null));
                    fqaVar = hseVar;
                    break;
                }
            case 5:
                xi5 xi5Var = new xi5(this.c, ave.F6, 21, 11, false, null);
                xi5Var.setHeight(43);
                fqaVar2 = xi5Var;
                fqaVar = fqaVar2;
                break;
            case 6:
                fqaVar = new pte(context);
                break;
            case 7:
            case 14:
                fqaVar = new ure(context);
                break;
            case 8:
                wueVar = ((e) ig2Var).resourceProvider;
                View qa5Var = new qa5(26, wueVar, context);
                qa5Var.setBackground(null);
                fqaVar = qa5Var;
                break;
            case 9:
            default:
                fqa fqaVar3 = new fqa(context, null);
                fqaVar3.b(ig2Var.s1, null, rf6.M0(2131744797, "SlowmodeOff"), rf6.a0(null, null, 2131744796, 5), rf6.a0(null, null, 2131744796, 10), rf6.a0(null, null, 2131744796, 30), rf6.a0(null, null, 2131744798, 1), rf6.a0(null, null, 2131744798, 5), rf6.a0(null, null, 2131744798, 15), rf6.a0(null, null, 2131744801, 1));
                fqaVar3.setCallback(new dg2(this, (byte) 1));
                fqaVar = fqaVar3;
                break;
            case 10:
                fqaVar = new fe6(context, pm.M(40.0f), pm.M(120.0f));
                break;
            case 11:
                zm4 zm4Var = new zm4(context, null);
                zm4Var.setIsSingleCell(true);
                zm4Var.setViewType(6);
                zm4Var.x = false;
                zm4Var.setUseHeaderOffset(false);
                zm4Var.setPaddingLeft(pm.M(5.0f));
                dc9 dc9Var = new dc9(-1, -1);
                int M = pm.M(12.0f);
                ((ViewGroup.MarginLayoutParams) dc9Var).rightMargin = M;
                ((ViewGroup.MarginLayoutParams) dc9Var).leftMargin = M;
                ((ViewGroup.MarginLayoutParams) dc9Var).topMargin = pm.M(30.0f);
                zm4Var.setLayoutParams(dc9Var);
                fqaVar = zm4Var;
                break;
            case 12:
                rre rreVar = new rre(23, ig2Var.getResourceProvider(), this.c, false, true);
                rreVar.x = (byte) 50;
                fqaVar = rreVar;
                break;
            case 13:
                bh2 bh2Var = new bh2(4, 21, ig2Var.getResourceProvider(), this.c, false);
                bh2Var.getCheckBoxRound().setDrawBackgroundAsArc(14);
                bh2Var.getCheckBoxRound().b(ave.P6, ave.a7, ave.e7);
                bh2Var.setEnabled(true);
                fqaVar = bh2Var;
                break;
            case 15:
                fqa fqaVar4 = new fqa(context, null);
                Drawable[] drawableArr = {ig2Var.getParentActivity().getDrawable(2131231943), ig2Var.getParentActivity().getDrawable(2131231944), ig2Var.getParentActivity().getDrawable(2131231944), ig2Var.getParentActivity().getDrawable(2131231944), ig2Var.getParentActivity().getDrawable(2131231944)};
                int i6 = ig2Var.v1;
                if (i6 > 0) {
                    i4 = i6 - 1;
                }
                fqaVar4.b(i4, drawableArr, "1", "2", "3", "4", "5");
                fqaVar4.setCallback(new dg2(this, (byte) 2));
                fqaVar2 = fqaVar4;
                fqaVar = fqaVar2;
                break;
            case 16:
                fqaVar = new vre(context, ig2Var.getResourceProvider());
                break;
            case 17:
                fqaVar = new hqa(context, ig2Var.getResourceProvider());
                break;
        }
        return new rc9(fqaVar);
    }
}
