package defpackage;

import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.p;
public final class o2c implements ro2 {
    public final k3c a;

    public o2c(k3c k3cVar) {
        this.a = k3cVar;
    }

    @Override
    public final void a(boolean z) {
        int i;
        int i2;
        k3c k3cVar = this.a;
        n0c n0cVar = k3cVar.w;
        if (z) {
            if (n0cVar.r == null) {
                k3cVar.finishFragment();
                i2 = ((e) k3cVar).currentAccount;
                pk7.u1(i2).M4(n0cVar.b, n0cVar);
                xw7.e().k(xw7.A4, n0cVar.b, n0cVar);
                return;
            }
            StringBuilder sb = new StringBuilder("https://");
            i = ((e) k3cVar).currentAccount;
            sb.append(pk7.u1(i).P2);
            sb.append("/addtheme/");
            sb.append(n0cVar.r.slug);
            String sb2 = sb.toString();
            k3cVar.showDialog(new tpa(k3cVar.getParentActivity(), null, sb2, false, sb2, false, null));
            return;
        }
        dk.T(k3cVar, 1, null, null);
    }

    @Override
    public final void b() {
        k3c k3cVar = this.a;
        if (k3cVar.getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(k3cVar.getParentActivity());
            String M0 = wi6.M0(2131751440, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = wi6.M0(2131751441, null);
            alertDialog$Builder.j(wi6.M0(2131751554, null), new ztb(this, (byte) 3));
            alertDialog$Builder.g(wi6.M0(2131752564, null), null);
            k3cVar.showDialog(deVar);
            TextView textView = (TextView) deVar.d(-1);
            if (textView != null) {
                r1c.X(textView, p0c.k7, k3cVar.a);
            }
        }
    }

    @Override
    public final void c(int i, int i2, boolean z) {
        k3c k3cVar = this.a;
        if (k3cVar.b == 2) {
            k3cVar.g1(i, i2, true);
            return;
        }
        Runnable runnable = k3cVar.a0;
        n0c n0cVar = k3cVar.w;
        if (i2 == -1) {
            int i3 = k3cVar.n;
            if (i3 == 1 || i3 == 2) {
                long j = k3cVar.K;
                if (j != 0) {
                    n0cVar.j = j;
                } else {
                    n0cVar.j = 0L;
                }
                long j2 = k3cVar.L;
                if (j2 != 0) {
                    n0cVar.k = j2;
                } else {
                    n0cVar.k = 0L;
                }
                long j3 = k3cVar.M;
                if (j3 != 0) {
                    n0cVar.l = j3;
                } else {
                    n0cVar.l = 0L;
                }
                long j4 = k3cVar.N;
                if (j4 != 0) {
                    n0cVar.m = j4;
                } else {
                    n0cVar.m = 0L;
                }
                n0cVar.n = k3cVar.Q;
                if (i3 == 2) {
                    int C0 = p0c.C0(p0c.ye);
                    int C02 = p0c.C0(p0c.ze);
                    int C03 = p0c.C0(p0c.Ae);
                    int C04 = p0c.C0(p0c.Be);
                    int i4 = (int) n0cVar.k;
                    int i5 = (int) n0cVar.l;
                    int i6 = (int) n0cVar.m;
                    int i7 = (int) n0cVar.j;
                    p pVar = k3cVar.X;
                    if (i6 != 0) {
                        C04 = i6;
                    }
                    pVar.e(C04, 3);
                    p pVar2 = k3cVar.X;
                    if (i5 != 0) {
                        C03 = i5;
                    }
                    pVar2.e(C03, 2);
                    p pVar3 = k3cVar.X;
                    if (i4 != 0) {
                        C02 = i4;
                    }
                    pVar3.e(C02, 1);
                    p pVar4 = k3cVar.X;
                    if (i7 != 0) {
                        C0 = i7;
                    }
                    pVar4.e(C0, 0);
                }
            }
            int i8 = k3cVar.n;
            if (i8 == 1 || i8 == 3) {
                int i9 = k3cVar.F;
                if (i9 != 0) {
                    n0cVar.e = i9;
                } else {
                    n0cVar.e = 0;
                }
                int i10 = k3cVar.G;
                if (i10 != 0) {
                    n0cVar.f = i10;
                } else {
                    n0cVar.f = 0;
                }
                int i11 = k3cVar.H;
                if (i11 != 0) {
                    n0cVar.g = i11;
                } else {
                    n0cVar.g = 0;
                }
                int i12 = k3cVar.I;
                if (i12 != 0) {
                    n0cVar.h = i12;
                } else {
                    n0cVar.h = 0;
                    i12 = 0;
                }
                if (i8 == 3) {
                    k3cVar.X.e(i12, 3);
                    k3cVar.X.e(n0cVar.g, 2);
                    k3cVar.X.e(n0cVar.f, 1);
                    p pVar5 = k3cVar.X;
                    int i13 = n0cVar.e;
                    if (i13 == 0) {
                        i13 = n0cVar.c;
                    }
                    pVar5.e(i13, 0);
                }
            }
            p0c.r1(false, false);
            k3cVar.w0.n1();
            return;
        }
        int i14 = k3cVar.Z;
        if (i14 != -1 && i14 != i2) {
            runnable.run();
        }
        k3cVar.Y = i;
        k3cVar.Z = i2;
        if (z) {
            runnable.run();
        } else if (!k3cVar.b0) {
            k3cVar.b0 = true;
            k3cVar.fragmentView.postDelayed(runnable, 16L);
        }
    }

    @Override
    public final int d(int i) {
        n0c n0cVar;
        k3c k3cVar = this.a;
        if (k3cVar.n == 3) {
            o0c o0cVar = k3cVar.g0;
            if (o0cVar.T && i == 0 && (n0cVar = (n0c) o0cVar.b0.get(p0c.n)) != null) {
                return n0cVar.e;
            }
            return 0;
        }
        return 0;
    }
}
