package defpackage;

import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.p;
public final class jsb implements qm2 {
    public final ftb a;

    public jsb(ftb ftbVar) {
        this.a = ftbVar;
    }

    @Override
    public final void a(boolean z) {
        int i;
        int i2;
        ftb ftbVar = this.a;
        nqb nqbVar = ftbVar.w;
        if (z) {
            if (nqbVar.r == null) {
                ftbVar.finishFragment();
                i2 = ((e) ftbVar).currentAccount;
                ce7.s1(i2).J4(nqbVar.b, nqbVar);
                ep7.e().k(ep7.v4, nqbVar.b, nqbVar);
                return;
            }
            StringBuilder sb = new StringBuilder("https://");
            i = ((e) ftbVar).currentAccount;
            sb.append(ce7.s1(i).N2);
            sb.append("/addtheme/");
            sb.append(nqbVar.r.slug);
            String sb2 = sb.toString();
            ftbVar.showDialog(new xga(ftbVar.getParentActivity(), null, sb2, false, sb2, false, null));
            return;
        }
        ij.T(ftbVar, 1, null, null);
    }

    @Override
    public final void b() {
        ftb ftbVar = this.a;
        if (ftbVar.getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ftbVar.getParentActivity());
            String M0 = sc6.M0(2131751441, null);
            hd hdVar = alertDialog$Builder.a;
            hdVar.S = M0;
            hdVar.U = sc6.M0(2131751442, null);
            alertDialog$Builder.j(sc6.M0(2131751555, null), new qia(this, (byte) 29));
            alertDialog$Builder.g(sc6.M0(2131752562, null), null);
            ftbVar.showDialog(hdVar);
            TextView textView = (TextView) hdVar.c(-1);
            if (textView != null) {
                nrb.X(textView, pqb.q7, ftbVar.a);
            }
        }
    }

    @Override
    public final void c(int i, int i2, boolean z) {
        ftb ftbVar = this.a;
        if (ftbVar.b == 2) {
            ftbVar.e1(i, i2, true);
            return;
        }
        Runnable runnable = ftbVar.a0;
        nqb nqbVar = ftbVar.w;
        if (i2 == -1) {
            int i3 = ftbVar.n;
            if (i3 == 1 || i3 == 2) {
                long j = ftbVar.K;
                if (j != 0) {
                    nqbVar.j = j;
                } else {
                    nqbVar.j = 0L;
                }
                long j2 = ftbVar.L;
                if (j2 != 0) {
                    nqbVar.k = j2;
                } else {
                    nqbVar.k = 0L;
                }
                long j3 = ftbVar.M;
                if (j3 != 0) {
                    nqbVar.l = j3;
                } else {
                    nqbVar.l = 0L;
                }
                long j4 = ftbVar.N;
                if (j4 != 0) {
                    nqbVar.m = j4;
                } else {
                    nqbVar.m = 0L;
                }
                nqbVar.n = ftbVar.Q;
                if (i3 == 2) {
                    int C0 = pqb.C0(pqb.Ee);
                    int C02 = pqb.C0(pqb.Fe);
                    int C03 = pqb.C0(pqb.Ge);
                    int C04 = pqb.C0(pqb.He);
                    int i4 = (int) nqbVar.k;
                    int i5 = (int) nqbVar.l;
                    int i6 = (int) nqbVar.m;
                    int i7 = (int) nqbVar.j;
                    p pVar = ftbVar.X;
                    if (i6 != 0) {
                        C04 = i6;
                    }
                    pVar.e(C04, 3);
                    p pVar2 = ftbVar.X;
                    if (i5 != 0) {
                        C03 = i5;
                    }
                    pVar2.e(C03, 2);
                    p pVar3 = ftbVar.X;
                    if (i4 != 0) {
                        C02 = i4;
                    }
                    pVar3.e(C02, 1);
                    p pVar4 = ftbVar.X;
                    if (i7 != 0) {
                        C0 = i7;
                    }
                    pVar4.e(C0, 0);
                }
            }
            int i8 = ftbVar.n;
            if (i8 == 1 || i8 == 3) {
                int i9 = ftbVar.F;
                if (i9 != 0) {
                    nqbVar.e = i9;
                } else {
                    nqbVar.e = 0;
                }
                int i10 = ftbVar.G;
                if (i10 != 0) {
                    nqbVar.f = i10;
                } else {
                    nqbVar.f = 0;
                }
                int i11 = ftbVar.H;
                if (i11 != 0) {
                    nqbVar.g = i11;
                } else {
                    nqbVar.g = 0;
                }
                int i12 = ftbVar.I;
                if (i12 != 0) {
                    nqbVar.h = i12;
                } else {
                    nqbVar.h = 0;
                    i12 = 0;
                }
                if (i8 == 3) {
                    ftbVar.X.e(i12, 3);
                    ftbVar.X.e(nqbVar.g, 2);
                    ftbVar.X.e(nqbVar.f, 1);
                    p pVar5 = ftbVar.X;
                    int i13 = nqbVar.e;
                    if (i13 == 0) {
                        i13 = nqbVar.c;
                    }
                    pVar5.e(i13, 0);
                }
            }
            pqb.r1(false, false);
            ftbVar.w0.k1();
            return;
        }
        int i14 = ftbVar.Z;
        if (i14 != -1 && i14 != i2) {
            runnable.run();
        }
        ftbVar.Y = i;
        ftbVar.Z = i2;
        if (z) {
            runnable.run();
        } else if (!ftbVar.b0) {
            ftbVar.b0 = true;
            ftbVar.fragmentView.postDelayed(runnable, 16L);
        }
    }

    @Override
    public final int d(int i) {
        nqb nqbVar;
        ftb ftbVar = this.a;
        if (ftbVar.n == 3) {
            oqb oqbVar = ftbVar.g0;
            if (oqbVar.T && i == 0 && (nqbVar = (nqb) oqbVar.b0.get(pqb.n)) != null) {
                return nqbVar.e;
            }
            return 0;
        }
        return 0;
    }
}
