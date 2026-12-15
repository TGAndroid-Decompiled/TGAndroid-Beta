package defpackage;

import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.p;
public final class a0c implements to2 {
    public final w0c a;

    public a0c(w0c w0cVar) {
        this.a = w0cVar;
    }

    @Override
    public final void a(boolean z) {
        int i;
        int i2;
        w0c w0cVar = this.a;
        ayb aybVar = w0cVar.w;
        if (z) {
            if (aybVar.r == null) {
                w0cVar.finishFragment();
                i2 = ((e) w0cVar).currentAccount;
                lj7.s1(i2).K4(aybVar.b, aybVar);
                rv7.e().k(rv7.x4, aybVar.b, aybVar);
                return;
            }
            StringBuilder sb = new StringBuilder("https://");
            i = ((e) w0cVar).currentAccount;
            sb.append(lj7.s1(i).P2);
            sb.append("/addtheme/");
            sb.append(aybVar.r.slug);
            String sb2 = sb.toString();
            w0cVar.showDialog(new tna(w0cVar.getParentActivity(), null, sb2, false, sb2, false, null));
            return;
        }
        dk.T(w0cVar, 1, null, null);
    }

    @Override
    public final void b() {
        w0c w0cVar = this.a;
        if (w0cVar.getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(w0cVar.getParentActivity());
            String M0 = hi6.M0(2131751443, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = hi6.M0(2131751444, null);
            alertDialog$Builder.j(hi6.M0(2131751557, null), new mpa(this, (byte) 29));
            alertDialog$Builder.g(hi6.M0(2131752564, null), null);
            w0cVar.showDialog(deVar);
            TextView textView = (TextView) deVar.d(-1);
            if (textView != null) {
                ezb.X(textView, cyb.k7, w0cVar.a);
            }
        }
    }

    @Override
    public final void c(int i, int i2, boolean z) {
        w0c w0cVar = this.a;
        if (w0cVar.b == 2) {
            w0cVar.g1(i, i2, true);
            return;
        }
        Runnable runnable = w0cVar.a0;
        ayb aybVar = w0cVar.w;
        if (i2 == -1) {
            int i3 = w0cVar.n;
            if (i3 == 1 || i3 == 2) {
                long j = w0cVar.K;
                if (j != 0) {
                    aybVar.j = j;
                } else {
                    aybVar.j = 0L;
                }
                long j2 = w0cVar.L;
                if (j2 != 0) {
                    aybVar.k = j2;
                } else {
                    aybVar.k = 0L;
                }
                long j3 = w0cVar.M;
                if (j3 != 0) {
                    aybVar.l = j3;
                } else {
                    aybVar.l = 0L;
                }
                long j4 = w0cVar.N;
                if (j4 != 0) {
                    aybVar.m = j4;
                } else {
                    aybVar.m = 0L;
                }
                aybVar.n = w0cVar.Q;
                if (i3 == 2) {
                    int B0 = cyb.B0(cyb.ye);
                    int B02 = cyb.B0(cyb.ze);
                    int B03 = cyb.B0(cyb.Ae);
                    int B04 = cyb.B0(cyb.Be);
                    int i4 = (int) aybVar.k;
                    int i5 = (int) aybVar.l;
                    int i6 = (int) aybVar.m;
                    int i7 = (int) aybVar.j;
                    p pVar = w0cVar.X;
                    if (i6 != 0) {
                        B04 = i6;
                    }
                    pVar.e(B04, 3);
                    p pVar2 = w0cVar.X;
                    if (i5 != 0) {
                        B03 = i5;
                    }
                    pVar2.e(B03, 2);
                    p pVar3 = w0cVar.X;
                    if (i4 != 0) {
                        B02 = i4;
                    }
                    pVar3.e(B02, 1);
                    p pVar4 = w0cVar.X;
                    if (i7 != 0) {
                        B0 = i7;
                    }
                    pVar4.e(B0, 0);
                }
            }
            int i8 = w0cVar.n;
            if (i8 == 1 || i8 == 3) {
                int i9 = w0cVar.F;
                if (i9 != 0) {
                    aybVar.e = i9;
                } else {
                    aybVar.e = 0;
                }
                int i10 = w0cVar.G;
                if (i10 != 0) {
                    aybVar.f = i10;
                } else {
                    aybVar.f = 0;
                }
                int i11 = w0cVar.H;
                if (i11 != 0) {
                    aybVar.g = i11;
                } else {
                    aybVar.g = 0;
                }
                int i12 = w0cVar.I;
                if (i12 != 0) {
                    aybVar.h = i12;
                } else {
                    aybVar.h = 0;
                    i12 = 0;
                }
                if (i8 == 3) {
                    w0cVar.X.e(i12, 3);
                    w0cVar.X.e(aybVar.g, 2);
                    w0cVar.X.e(aybVar.f, 1);
                    p pVar5 = w0cVar.X;
                    int i13 = aybVar.e;
                    if (i13 == 0) {
                        i13 = aybVar.c;
                    }
                    pVar5.e(i13, 0);
                }
            }
            cyb.r1(false, false);
            w0cVar.w0.m1();
            return;
        }
        int i14 = w0cVar.Z;
        if (i14 != -1 && i14 != i2) {
            runnable.run();
        }
        w0cVar.Y = i;
        w0cVar.Z = i2;
        if (z) {
            runnable.run();
        } else if (!w0cVar.b0) {
            w0cVar.b0 = true;
            w0cVar.fragmentView.postDelayed(runnable, 16L);
        }
    }

    @Override
    public final int d(int i) {
        ayb aybVar;
        w0c w0cVar = this.a;
        if (w0cVar.n == 3) {
            byb bybVar = w0cVar.g0;
            if (bybVar.T && i == 0 && (aybVar = (ayb) bybVar.b0.get(cyb.n)) != null) {
                return aybVar.e;
            }
            return 0;
        }
        return 0;
    }
}
