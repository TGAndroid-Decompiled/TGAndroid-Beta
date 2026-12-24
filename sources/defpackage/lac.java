package defpackage;

import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.q;
public final class lac implements ar2 {
    public final hbc a;

    public lac(hbc hbcVar) {
        this.a = hbcVar;
    }

    @Override
    public final void a(boolean z) {
        int i;
        int i2;
        hbc hbcVar = this.a;
        j8c j8cVar = hbcVar.w;
        if (z) {
            if (j8cVar.r == null) {
                hbcVar.finishFragment();
                i2 = ((e) hbcVar).currentAccount;
                pq7.v1(i2).O4(j8cVar.b, j8cVar);
                j38.e().k(j38.B4, j8cVar.b, j8cVar);
                return;
            }
            StringBuilder sb = new StringBuilder("https://");
            i = ((e) hbcVar).currentAccount;
            sb.append(pq7.v1(i).S2);
            sb.append("/addtheme/");
            sb.append(j8cVar.r.slug);
            String sb2 = sb.toString();
            hbcVar.showDialog(new jxa(hbcVar.getParentActivity(), null, sb2, false, sb2, false, null));
            return;
        }
        el.T(hbcVar, 1, null, null);
    }

    @Override
    public final void b() {
        hbc hbcVar = this.a;
        if (hbcVar.getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(hbcVar.getParentActivity());
            String M0 = xo6.M0(2131751407, null);
            ef efVar = alertDialog$Builder.a;
            efVar.V = M0;
            efVar.X = xo6.M0(2131751408, null);
            alertDialog$Builder.j(xo6.M0(2131751521, null), new jzb(this, (byte) 5));
            alertDialog$Builder.g(xo6.M0(2131752532, null), null);
            hbcVar.showDialog(efVar);
            TextView textView = (TextView) efVar.d(-1);
            if (textView != null) {
                n9c.X(textView, l8c.k7, hbcVar.a);
            }
        }
    }

    @Override
    public final void c(int i, int i2, boolean z) {
        hbc hbcVar = this.a;
        if (hbcVar.b == 2) {
            hbcVar.n1(i, i2, true);
            return;
        }
        Runnable runnable = hbcVar.d0;
        j8c j8cVar = hbcVar.w;
        if (i2 == -1) {
            int i3 = hbcVar.n;
            if (i3 == 1 || i3 == 2) {
                long j = hbcVar.N;
                if (j != 0) {
                    j8cVar.j = j;
                } else {
                    j8cVar.j = 0L;
                }
                long j2 = hbcVar.O;
                if (j2 != 0) {
                    j8cVar.k = j2;
                } else {
                    j8cVar.k = 0L;
                }
                long j3 = hbcVar.P;
                if (j3 != 0) {
                    j8cVar.l = j3;
                } else {
                    j8cVar.l = 0L;
                }
                long j4 = hbcVar.Q;
                if (j4 != 0) {
                    j8cVar.m = j4;
                } else {
                    j8cVar.m = 0L;
                }
                j8cVar.n = hbcVar.T;
                if (i3 == 2) {
                    int C0 = l8c.C0(l8c.ye);
                    int C02 = l8c.C0(l8c.ze);
                    int C03 = l8c.C0(l8c.Ae);
                    int C04 = l8c.C0(l8c.Be);
                    int i4 = (int) j8cVar.k;
                    int i5 = (int) j8cVar.l;
                    int i6 = (int) j8cVar.m;
                    int i7 = (int) j8cVar.j;
                    q qVar = hbcVar.a0;
                    if (i6 != 0) {
                        C04 = i6;
                    }
                    qVar.e(C04, 3);
                    q qVar2 = hbcVar.a0;
                    if (i5 != 0) {
                        C03 = i5;
                    }
                    qVar2.e(C03, 2);
                    q qVar3 = hbcVar.a0;
                    if (i4 != 0) {
                        C02 = i4;
                    }
                    qVar3.e(C02, 1);
                    q qVar4 = hbcVar.a0;
                    if (i7 != 0) {
                        C0 = i7;
                    }
                    qVar4.e(C0, 0);
                }
            }
            int i8 = hbcVar.n;
            if (i8 == 1 || i8 == 3) {
                int i9 = hbcVar.I;
                if (i9 != 0) {
                    j8cVar.e = i9;
                } else {
                    j8cVar.e = 0;
                }
                int i10 = hbcVar.J;
                if (i10 != 0) {
                    j8cVar.f = i10;
                } else {
                    j8cVar.f = 0;
                }
                int i11 = hbcVar.K;
                if (i11 != 0) {
                    j8cVar.g = i11;
                } else {
                    j8cVar.g = 0;
                }
                int i12 = hbcVar.L;
                if (i12 != 0) {
                    j8cVar.h = i12;
                } else {
                    j8cVar.h = 0;
                    i12 = 0;
                }
                if (i8 == 3) {
                    hbcVar.a0.e(i12, 3);
                    hbcVar.a0.e(j8cVar.g, 2);
                    hbcVar.a0.e(j8cVar.f, 1);
                    q qVar5 = hbcVar.a0;
                    int i13 = j8cVar.e;
                    if (i13 == 0) {
                        i13 = j8cVar.c;
                    }
                    qVar5.e(i13, 0);
                }
            }
            l8c.s1(false, false);
            hbcVar.z0.n1();
            return;
        }
        int i14 = hbcVar.c0;
        if (i14 != -1 && i14 != i2) {
            runnable.run();
        }
        hbcVar.b0 = i;
        hbcVar.c0 = i2;
        if (z) {
            runnable.run();
        } else if (!hbcVar.e0) {
            hbcVar.e0 = true;
            hbcVar.fragmentView.postDelayed(runnable, 16L);
        }
    }

    @Override
    public final int d(int i) {
        j8c j8cVar;
        hbc hbcVar = this.a;
        if (hbcVar.n == 3) {
            k8c k8cVar = hbcVar.j0;
            if (k8cVar.W && i == 0 && (j8cVar = (j8c) k8cVar.e0.get(l8c.n)) != null) {
                return j8cVar.e;
            }
            return 0;
        }
        return 0;
    }
}
