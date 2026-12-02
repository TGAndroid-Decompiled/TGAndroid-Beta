package defpackage;

import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.p;
public final class rvb implements yn2 {
    public final nwb a;

    public rvb(nwb nwbVar) {
        this.a = nwbVar;
    }

    @Override
    public final void a(boolean z) {
        int i;
        int i2;
        nwb nwbVar = this.a;
        vtb vtbVar = nwbVar.w;
        if (z) {
            if (vtbVar.r == null) {
                nwbVar.finishFragment();
                i2 = ((e) nwbVar).currentAccount;
                zg7.s1(i2).I4(vtbVar.b, vtbVar);
                es7.e().k(es7.v4, vtbVar.b, vtbVar);
                return;
            }
            StringBuilder sb = new StringBuilder("https://");
            i = ((e) nwbVar).currentAccount;
            sb.append(zg7.s1(i).N2);
            sb.append("/addtheme/");
            sb.append(vtbVar.r.slug);
            String sb2 = sb.toString();
            nwbVar.showDialog(new zja(nwbVar.getParentActivity(), null, sb2, false, sb2, false, null));
            return;
        }
        qj.T(nwbVar, 1, null, null);
    }

    @Override
    public final void b() {
        nwb nwbVar = this.a;
        if (nwbVar.getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(nwbVar.getParentActivity());
            String M0 = pf6.M0(2131751441, null);
            pd pdVar = alertDialog$Builder.a;
            pdVar.S = M0;
            pdVar.U = pf6.M0(2131751442, null);
            alertDialog$Builder.j(pf6.M0(2131751555, null), new xoa(this, (byte) 28));
            alertDialog$Builder.g(pf6.M0(2131752562, null), null);
            nwbVar.showDialog(pdVar);
            TextView textView = (TextView) pdVar.c(-1);
            if (textView != null) {
                vub.X(textView, xtb.q7, nwbVar.a);
            }
        }
    }

    @Override
    public final void c(int i, int i2, boolean z) {
        nwb nwbVar = this.a;
        if (nwbVar.b == 2) {
            nwbVar.f1(i, i2, true);
            return;
        }
        Runnable runnable = nwbVar.a0;
        vtb vtbVar = nwbVar.w;
        if (i2 == -1) {
            int i3 = nwbVar.n;
            if (i3 == 1 || i3 == 2) {
                long j = nwbVar.K;
                if (j != 0) {
                    vtbVar.j = j;
                } else {
                    vtbVar.j = 0L;
                }
                long j2 = nwbVar.L;
                if (j2 != 0) {
                    vtbVar.k = j2;
                } else {
                    vtbVar.k = 0L;
                }
                long j3 = nwbVar.M;
                if (j3 != 0) {
                    vtbVar.l = j3;
                } else {
                    vtbVar.l = 0L;
                }
                long j4 = nwbVar.N;
                if (j4 != 0) {
                    vtbVar.m = j4;
                } else {
                    vtbVar.m = 0L;
                }
                vtbVar.n = nwbVar.Q;
                if (i3 == 2) {
                    int C0 = xtb.C0(xtb.Ee);
                    int C02 = xtb.C0(xtb.Fe);
                    int C03 = xtb.C0(xtb.Ge);
                    int C04 = xtb.C0(xtb.He);
                    int i4 = (int) vtbVar.k;
                    int i5 = (int) vtbVar.l;
                    int i6 = (int) vtbVar.m;
                    int i7 = (int) vtbVar.j;
                    p pVar = nwbVar.X;
                    if (i6 != 0) {
                        C04 = i6;
                    }
                    pVar.e(C04, 3);
                    p pVar2 = nwbVar.X;
                    if (i5 != 0) {
                        C03 = i5;
                    }
                    pVar2.e(C03, 2);
                    p pVar3 = nwbVar.X;
                    if (i4 != 0) {
                        C02 = i4;
                    }
                    pVar3.e(C02, 1);
                    p pVar4 = nwbVar.X;
                    if (i7 != 0) {
                        C0 = i7;
                    }
                    pVar4.e(C0, 0);
                }
            }
            int i8 = nwbVar.n;
            if (i8 == 1 || i8 == 3) {
                int i9 = nwbVar.F;
                if (i9 != 0) {
                    vtbVar.e = i9;
                } else {
                    vtbVar.e = 0;
                }
                int i10 = nwbVar.G;
                if (i10 != 0) {
                    vtbVar.f = i10;
                } else {
                    vtbVar.f = 0;
                }
                int i11 = nwbVar.H;
                if (i11 != 0) {
                    vtbVar.g = i11;
                } else {
                    vtbVar.g = 0;
                }
                int i12 = nwbVar.I;
                if (i12 != 0) {
                    vtbVar.h = i12;
                } else {
                    vtbVar.h = 0;
                    i12 = 0;
                }
                if (i8 == 3) {
                    nwbVar.X.e(i12, 3);
                    nwbVar.X.e(vtbVar.g, 2);
                    nwbVar.X.e(vtbVar.f, 1);
                    p pVar5 = nwbVar.X;
                    int i13 = vtbVar.e;
                    if (i13 == 0) {
                        i13 = vtbVar.c;
                    }
                    pVar5.e(i13, 0);
                }
            }
            xtb.r1(false, false);
            nwbVar.w0.m1();
            return;
        }
        int i14 = nwbVar.Z;
        if (i14 != -1 && i14 != i2) {
            runnable.run();
        }
        nwbVar.Y = i;
        nwbVar.Z = i2;
        if (z) {
            runnable.run();
        } else if (!nwbVar.b0) {
            nwbVar.b0 = true;
            nwbVar.fragmentView.postDelayed(runnable, 16L);
        }
    }

    @Override
    public final int d(int i) {
        vtb vtbVar;
        nwb nwbVar = this.a;
        if (nwbVar.n == 3) {
            wtb wtbVar = nwbVar.g0;
            if (wtbVar.T && i == 0 && (vtbVar = (vtb) wtbVar.b0.get(xtb.n)) != null) {
                return vtbVar.e;
            }
            return 0;
        }
        return 0;
    }
}
