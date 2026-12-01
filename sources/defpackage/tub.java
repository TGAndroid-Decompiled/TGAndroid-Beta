package defpackage;

import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.p;
public final class tub implements kn2 {
    public final pvb a;

    public tub(pvb pvbVar) {
        this.a = pvbVar;
    }

    @Override
    public final void a(boolean z) {
        int i;
        int i2;
        pvb pvbVar = this.a;
        xsb xsbVar = pvbVar.w;
        if (z) {
            if (xsbVar.r == null) {
                pvbVar.finishFragment();
                i2 = ((e) pvbVar).currentAccount;
                fg7.s1(i2).J4(xsbVar.b, xsbVar);
                kr7.e().k(kr7.v4, xsbVar.b, xsbVar);
                return;
            }
            StringBuilder sb = new StringBuilder("https://");
            i = ((e) pvbVar).currentAccount;
            sb.append(fg7.s1(i).N2);
            sb.append("/addtheme/");
            sb.append(xsbVar.r.slug);
            String sb2 = sb.toString();
            pvbVar.showDialog(new fja(pvbVar.getParentActivity(), null, sb2, false, sb2, false, null));
            return;
        }
        ij.T(pvbVar, 1, null, null);
    }

    @Override
    public final void b() {
        pvb pvbVar = this.a;
        if (pvbVar.getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(pvbVar.getParentActivity());
            String M0 = ue6.M0(2131751441, null);
            hd hdVar = alertDialog$Builder.a;
            hdVar.S = M0;
            hdVar.U = ue6.M0(2131751442, null);
            alertDialog$Builder.j(ue6.M0(2131751555, null), new zka(this, (byte) 29));
            alertDialog$Builder.g(ue6.M0(2131752562, null), null);
            pvbVar.showDialog(hdVar);
            TextView textView = (TextView) hdVar.c(-1);
            if (textView != null) {
                xtb.X(textView, zsb.q7, pvbVar.a);
            }
        }
    }

    @Override
    public final void c(int i, int i2, boolean z) {
        pvb pvbVar = this.a;
        if (pvbVar.b == 2) {
            pvbVar.e1(i, i2, true);
            return;
        }
        Runnable runnable = pvbVar.a0;
        xsb xsbVar = pvbVar.w;
        if (i2 == -1) {
            int i3 = pvbVar.n;
            if (i3 == 1 || i3 == 2) {
                long j = pvbVar.K;
                if (j != 0) {
                    xsbVar.j = j;
                } else {
                    xsbVar.j = 0L;
                }
                long j2 = pvbVar.L;
                if (j2 != 0) {
                    xsbVar.k = j2;
                } else {
                    xsbVar.k = 0L;
                }
                long j3 = pvbVar.M;
                if (j3 != 0) {
                    xsbVar.l = j3;
                } else {
                    xsbVar.l = 0L;
                }
                long j4 = pvbVar.N;
                if (j4 != 0) {
                    xsbVar.m = j4;
                } else {
                    xsbVar.m = 0L;
                }
                xsbVar.n = pvbVar.Q;
                if (i3 == 2) {
                    int C0 = zsb.C0(zsb.Ee);
                    int C02 = zsb.C0(zsb.Fe);
                    int C03 = zsb.C0(zsb.Ge);
                    int C04 = zsb.C0(zsb.He);
                    int i4 = (int) xsbVar.k;
                    int i5 = (int) xsbVar.l;
                    int i6 = (int) xsbVar.m;
                    int i7 = (int) xsbVar.j;
                    p pVar = pvbVar.X;
                    if (i6 != 0) {
                        C04 = i6;
                    }
                    pVar.e(C04, 3);
                    p pVar2 = pvbVar.X;
                    if (i5 != 0) {
                        C03 = i5;
                    }
                    pVar2.e(C03, 2);
                    p pVar3 = pvbVar.X;
                    if (i4 != 0) {
                        C02 = i4;
                    }
                    pVar3.e(C02, 1);
                    p pVar4 = pvbVar.X;
                    if (i7 != 0) {
                        C0 = i7;
                    }
                    pVar4.e(C0, 0);
                }
            }
            int i8 = pvbVar.n;
            if (i8 == 1 || i8 == 3) {
                int i9 = pvbVar.F;
                if (i9 != 0) {
                    xsbVar.e = i9;
                } else {
                    xsbVar.e = 0;
                }
                int i10 = pvbVar.G;
                if (i10 != 0) {
                    xsbVar.f = i10;
                } else {
                    xsbVar.f = 0;
                }
                int i11 = pvbVar.H;
                if (i11 != 0) {
                    xsbVar.g = i11;
                } else {
                    xsbVar.g = 0;
                }
                int i12 = pvbVar.I;
                if (i12 != 0) {
                    xsbVar.h = i12;
                } else {
                    xsbVar.h = 0;
                    i12 = 0;
                }
                if (i8 == 3) {
                    pvbVar.X.e(i12, 3);
                    pvbVar.X.e(xsbVar.g, 2);
                    pvbVar.X.e(xsbVar.f, 1);
                    p pVar5 = pvbVar.X;
                    int i13 = xsbVar.e;
                    if (i13 == 0) {
                        i13 = xsbVar.c;
                    }
                    pVar5.e(i13, 0);
                }
            }
            zsb.r1(false, false);
            pvbVar.w0.l1();
            return;
        }
        int i14 = pvbVar.Z;
        if (i14 != -1 && i14 != i2) {
            runnable.run();
        }
        pvbVar.Y = i;
        pvbVar.Z = i2;
        if (z) {
            runnable.run();
        } else if (!pvbVar.b0) {
            pvbVar.b0 = true;
            pvbVar.fragmentView.postDelayed(runnable, 16L);
        }
    }

    @Override
    public final int d(int i) {
        xsb xsbVar;
        pvb pvbVar = this.a;
        if (pvbVar.n == 3) {
            ysb ysbVar = pvbVar.g0;
            if (ysbVar.T && i == 0 && (xsbVar = (xsb) ysbVar.b0.get(zsb.n)) != null) {
                return xsbVar.e;
            }
            return 0;
        }
        return 0;
    }
}
