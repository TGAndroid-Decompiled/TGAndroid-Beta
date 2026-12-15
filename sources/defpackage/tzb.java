package defpackage;

import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.p;
public final class tzb implements to2 {
    public final p0c a;

    public tzb(p0c p0cVar) {
        this.a = p0cVar;
    }

    @Override
    public final void a(boolean z) {
        int i;
        int i2;
        p0c p0cVar = this.a;
        txb txbVar = p0cVar.w;
        if (z) {
            if (txbVar.r == null) {
                p0cVar.finishFragment();
                i2 = ((e) p0cVar).currentAccount;
                ij7.s1(i2).K4(txbVar.b, txbVar);
                ov7.e().k(ov7.x4, txbVar.b, txbVar);
                return;
            }
            StringBuilder sb = new StringBuilder("https://");
            i = ((e) p0cVar).currentAccount;
            sb.append(ij7.s1(i).P2);
            sb.append("/addtheme/");
            sb.append(txbVar.r.slug);
            String sb2 = sb.toString();
            p0cVar.showDialog(new qna(p0cVar.getParentActivity(), null, sb2, false, sb2, false, null));
            return;
        }
        dk.T(p0cVar, 1, null, null);
    }

    @Override
    public final void b() {
        p0c p0cVar = this.a;
        if (p0cVar.getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(p0cVar.getParentActivity());
            String M0 = fi6.M0(2131751443, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = fi6.M0(2131751444, null);
            alertDialog$Builder.j(fi6.M0(2131751557, null), new jpa(this, (byte) 29));
            alertDialog$Builder.g(fi6.M0(2131752564, null), null);
            p0cVar.showDialog(deVar);
            TextView textView = (TextView) deVar.d(-1);
            if (textView != null) {
                xyb.X(textView, vxb.k7, p0cVar.a);
            }
        }
    }

    @Override
    public final void c(int i, int i2, boolean z) {
        p0c p0cVar = this.a;
        if (p0cVar.b == 2) {
            p0cVar.g1(i, i2, true);
            return;
        }
        Runnable runnable = p0cVar.a0;
        txb txbVar = p0cVar.w;
        if (i2 == -1) {
            int i3 = p0cVar.n;
            if (i3 == 1 || i3 == 2) {
                long j = p0cVar.K;
                if (j != 0) {
                    txbVar.j = j;
                } else {
                    txbVar.j = 0L;
                }
                long j2 = p0cVar.L;
                if (j2 != 0) {
                    txbVar.k = j2;
                } else {
                    txbVar.k = 0L;
                }
                long j3 = p0cVar.M;
                if (j3 != 0) {
                    txbVar.l = j3;
                } else {
                    txbVar.l = 0L;
                }
                long j4 = p0cVar.N;
                if (j4 != 0) {
                    txbVar.m = j4;
                } else {
                    txbVar.m = 0L;
                }
                txbVar.n = p0cVar.Q;
                if (i3 == 2) {
                    int B0 = vxb.B0(vxb.ye);
                    int B02 = vxb.B0(vxb.ze);
                    int B03 = vxb.B0(vxb.Ae);
                    int B04 = vxb.B0(vxb.Be);
                    int i4 = (int) txbVar.k;
                    int i5 = (int) txbVar.l;
                    int i6 = (int) txbVar.m;
                    int i7 = (int) txbVar.j;
                    p pVar = p0cVar.X;
                    if (i6 != 0) {
                        B04 = i6;
                    }
                    pVar.e(B04, 3);
                    p pVar2 = p0cVar.X;
                    if (i5 != 0) {
                        B03 = i5;
                    }
                    pVar2.e(B03, 2);
                    p pVar3 = p0cVar.X;
                    if (i4 != 0) {
                        B02 = i4;
                    }
                    pVar3.e(B02, 1);
                    p pVar4 = p0cVar.X;
                    if (i7 != 0) {
                        B0 = i7;
                    }
                    pVar4.e(B0, 0);
                }
            }
            int i8 = p0cVar.n;
            if (i8 == 1 || i8 == 3) {
                int i9 = p0cVar.F;
                if (i9 != 0) {
                    txbVar.e = i9;
                } else {
                    txbVar.e = 0;
                }
                int i10 = p0cVar.G;
                if (i10 != 0) {
                    txbVar.f = i10;
                } else {
                    txbVar.f = 0;
                }
                int i11 = p0cVar.H;
                if (i11 != 0) {
                    txbVar.g = i11;
                } else {
                    txbVar.g = 0;
                }
                int i12 = p0cVar.I;
                if (i12 != 0) {
                    txbVar.h = i12;
                } else {
                    txbVar.h = 0;
                    i12 = 0;
                }
                if (i8 == 3) {
                    p0cVar.X.e(i12, 3);
                    p0cVar.X.e(txbVar.g, 2);
                    p0cVar.X.e(txbVar.f, 1);
                    p pVar5 = p0cVar.X;
                    int i13 = txbVar.e;
                    if (i13 == 0) {
                        i13 = txbVar.c;
                    }
                    pVar5.e(i13, 0);
                }
            }
            vxb.r1(false, false);
            p0cVar.w0.m1();
            return;
        }
        int i14 = p0cVar.Z;
        if (i14 != -1 && i14 != i2) {
            runnable.run();
        }
        p0cVar.Y = i;
        p0cVar.Z = i2;
        if (z) {
            runnable.run();
        } else if (!p0cVar.b0) {
            p0cVar.b0 = true;
            p0cVar.fragmentView.postDelayed(runnable, 16L);
        }
    }

    @Override
    public final int d(int i) {
        txb txbVar;
        p0c p0cVar = this.a;
        if (p0cVar.n == 3) {
            uxb uxbVar = p0cVar.g0;
            if (uxbVar.T && i == 0 && (txbVar = (txb) uxbVar.b0.get(vxb.n)) != null) {
                return txbVar.e;
            }
            return 0;
        }
        return 0;
    }
}
