package defpackage;

import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.p;
public final class dyb implements ho2 {
    public final zyb a;

    public dyb(zyb zybVar) {
        this.a = zybVar;
    }

    @Override
    public final void a(boolean z) {
        int i;
        int i2;
        zyb zybVar = this.a;
        hwb hwbVar = zybVar.w;
        if (z) {
            if (hwbVar.r == null) {
                zybVar.finishFragment();
                i2 = ((e) zybVar).currentAccount;
                li7.s1(i2).K4(hwbVar.b, hwbVar);
                ru7.e().k(ru7.x4, hwbVar.b, hwbVar);
                return;
            }
            StringBuilder sb = new StringBuilder("https://");
            i = ((e) zybVar).currentAccount;
            sb.append(li7.s1(i).P2);
            sb.append("/addtheme/");
            sb.append(hwbVar.r.slug);
            String sb2 = sb.toString();
            zybVar.showDialog(new gma(zybVar.getParentActivity(), null, sb2, false, sb2, false, null));
            return;
        }
        ck.T(zybVar, 1, null, null);
    }

    @Override
    public final void b() {
        zyb zybVar = this.a;
        if (zybVar.getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(zybVar.getParentActivity());
            String M0 = jh6.M0(2131751443, null);
            ce ceVar = alertDialog$Builder.a;
            ceVar.S = M0;
            ceVar.U = jh6.M0(2131751444, null);
            alertDialog$Builder.j(jh6.M0(2131751557, null), new cyb(this, (byte) 0));
            alertDialog$Builder.g(jh6.M0(2131752564, null), null);
            zybVar.showDialog(ceVar);
            TextView textView = (TextView) ceVar.d(-1);
            if (textView != null) {
                hxb.X(textView, jwb.q7, zybVar.a);
            }
        }
    }

    @Override
    public final void c(int i, int i2, boolean z) {
        zyb zybVar = this.a;
        if (zybVar.b == 2) {
            zybVar.g1(i, i2, true);
            return;
        }
        Runnable runnable = zybVar.a0;
        hwb hwbVar = zybVar.w;
        if (i2 == -1) {
            int i3 = zybVar.n;
            if (i3 == 1 || i3 == 2) {
                long j = zybVar.K;
                if (j != 0) {
                    hwbVar.j = j;
                } else {
                    hwbVar.j = 0L;
                }
                long j2 = zybVar.L;
                if (j2 != 0) {
                    hwbVar.k = j2;
                } else {
                    hwbVar.k = 0L;
                }
                long j3 = zybVar.M;
                if (j3 != 0) {
                    hwbVar.l = j3;
                } else {
                    hwbVar.l = 0L;
                }
                long j4 = zybVar.N;
                if (j4 != 0) {
                    hwbVar.m = j4;
                } else {
                    hwbVar.m = 0L;
                }
                hwbVar.n = zybVar.Q;
                if (i3 == 2) {
                    int D0 = jwb.D0(jwb.Ee);
                    int D02 = jwb.D0(jwb.Fe);
                    int D03 = jwb.D0(jwb.Ge);
                    int D04 = jwb.D0(jwb.He);
                    int i4 = (int) hwbVar.k;
                    int i5 = (int) hwbVar.l;
                    int i6 = (int) hwbVar.m;
                    int i7 = (int) hwbVar.j;
                    p pVar = zybVar.X;
                    if (i6 != 0) {
                        D04 = i6;
                    }
                    pVar.e(D04, 3);
                    p pVar2 = zybVar.X;
                    if (i5 != 0) {
                        D03 = i5;
                    }
                    pVar2.e(D03, 2);
                    p pVar3 = zybVar.X;
                    if (i4 != 0) {
                        D02 = i4;
                    }
                    pVar3.e(D02, 1);
                    p pVar4 = zybVar.X;
                    if (i7 != 0) {
                        D0 = i7;
                    }
                    pVar4.e(D0, 0);
                }
            }
            int i8 = zybVar.n;
            if (i8 == 1 || i8 == 3) {
                int i9 = zybVar.F;
                if (i9 != 0) {
                    hwbVar.e = i9;
                } else {
                    hwbVar.e = 0;
                }
                int i10 = zybVar.G;
                if (i10 != 0) {
                    hwbVar.f = i10;
                } else {
                    hwbVar.f = 0;
                }
                int i11 = zybVar.H;
                if (i11 != 0) {
                    hwbVar.g = i11;
                } else {
                    hwbVar.g = 0;
                }
                int i12 = zybVar.I;
                if (i12 != 0) {
                    hwbVar.h = i12;
                } else {
                    hwbVar.h = 0;
                    i12 = 0;
                }
                if (i8 == 3) {
                    zybVar.X.e(i12, 3);
                    zybVar.X.e(hwbVar.g, 2);
                    zybVar.X.e(hwbVar.f, 1);
                    p pVar5 = zybVar.X;
                    int i13 = hwbVar.e;
                    if (i13 == 0) {
                        i13 = hwbVar.c;
                    }
                    pVar5.e(i13, 0);
                }
            }
            jwb.t1(false, false);
            zybVar.w0.m1();
            return;
        }
        int i14 = zybVar.Z;
        if (i14 != -1 && i14 != i2) {
            runnable.run();
        }
        zybVar.Y = i;
        zybVar.Z = i2;
        if (z) {
            runnable.run();
        } else if (!zybVar.b0) {
            zybVar.b0 = true;
            zybVar.fragmentView.postDelayed(runnable, 16L);
        }
    }

    @Override
    public final int d(int i) {
        hwb hwbVar;
        zyb zybVar = this.a;
        if (zybVar.n == 3) {
            iwb iwbVar = zybVar.g0;
            if (iwbVar.T && i == 0 && (hwbVar = (hwb) iwbVar.b0.get(jwb.n)) != null) {
                return hwbVar.e;
            }
            return 0;
        }
        return 0;
    }
}
