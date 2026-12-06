package defpackage;

import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.p;
public final class nxb implements co2 {
    public final jyb a;

    public nxb(jyb jybVar) {
        this.a = jybVar;
    }

    @Override
    public final void a(boolean z) {
        int i;
        int i2;
        jyb jybVar = this.a;
        qvb qvbVar = jybVar.w;
        if (z) {
            if (qvbVar.r == null) {
                jybVar.finishFragment();
                i2 = ((e) jybVar).currentAccount;
                qh7.s1(i2).K4(qvbVar.b, qvbVar);
                yt7.e().k(yt7.x4, qvbVar.b, qvbVar);
                return;
            }
            StringBuilder sb = new StringBuilder("https://");
            i = ((e) jybVar).currentAccount;
            sb.append(qh7.s1(i).P2);
            sb.append("/addtheme/");
            sb.append(qvbVar.r.slug);
            String sb2 = sb.toString();
            jybVar.showDialog(new qla(jybVar.getParentActivity(), null, sb2, false, sb2, false, null));
            return;
        }
        xj.T(jybVar, 1, null, null);
    }

    @Override
    public final void b() {
        jyb jybVar = this.a;
        if (jybVar.getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(jybVar.getParentActivity());
            String M0 = fg6.M0(2131751442, null);
            wd wdVar = alertDialog$Builder.a;
            wdVar.S = M0;
            wdVar.U = fg6.M0(2131751443, null);
            alertDialog$Builder.j(fg6.M0(2131751556, null), new rqa(this, (byte) 28));
            alertDialog$Builder.g(fg6.M0(2131752563, null), null);
            jybVar.showDialog(wdVar);
            TextView textView = (TextView) wdVar.f(-1);
            if (textView != null) {
                qwb.X(textView, svb.q7, jybVar.a);
            }
        }
    }

    @Override
    public final void c(int i, int i2, boolean z) {
        jyb jybVar = this.a;
        if (jybVar.b == 2) {
            jybVar.f1(i, i2, true);
            return;
        }
        Runnable runnable = jybVar.a0;
        qvb qvbVar = jybVar.w;
        if (i2 == -1) {
            int i3 = jybVar.n;
            if (i3 == 1 || i3 == 2) {
                long j = jybVar.K;
                if (j != 0) {
                    qvbVar.j = j;
                } else {
                    qvbVar.j = 0L;
                }
                long j2 = jybVar.L;
                if (j2 != 0) {
                    qvbVar.k = j2;
                } else {
                    qvbVar.k = 0L;
                }
                long j3 = jybVar.M;
                if (j3 != 0) {
                    qvbVar.l = j3;
                } else {
                    qvbVar.l = 0L;
                }
                long j4 = jybVar.N;
                if (j4 != 0) {
                    qvbVar.m = j4;
                } else {
                    qvbVar.m = 0L;
                }
                qvbVar.n = jybVar.Q;
                if (i3 == 2) {
                    int D0 = svb.D0(svb.Ee);
                    int D02 = svb.D0(svb.Fe);
                    int D03 = svb.D0(svb.Ge);
                    int D04 = svb.D0(svb.He);
                    int i4 = (int) qvbVar.k;
                    int i5 = (int) qvbVar.l;
                    int i6 = (int) qvbVar.m;
                    int i7 = (int) qvbVar.j;
                    p pVar = jybVar.X;
                    if (i6 != 0) {
                        D04 = i6;
                    }
                    pVar.e(D04, 3);
                    p pVar2 = jybVar.X;
                    if (i5 != 0) {
                        D03 = i5;
                    }
                    pVar2.e(D03, 2);
                    p pVar3 = jybVar.X;
                    if (i4 != 0) {
                        D02 = i4;
                    }
                    pVar3.e(D02, 1);
                    p pVar4 = jybVar.X;
                    if (i7 != 0) {
                        D0 = i7;
                    }
                    pVar4.e(D0, 0);
                }
            }
            int i8 = jybVar.n;
            if (i8 == 1 || i8 == 3) {
                int i9 = jybVar.F;
                if (i9 != 0) {
                    qvbVar.e = i9;
                } else {
                    qvbVar.e = 0;
                }
                int i10 = jybVar.G;
                if (i10 != 0) {
                    qvbVar.f = i10;
                } else {
                    qvbVar.f = 0;
                }
                int i11 = jybVar.H;
                if (i11 != 0) {
                    qvbVar.g = i11;
                } else {
                    qvbVar.g = 0;
                }
                int i12 = jybVar.I;
                if (i12 != 0) {
                    qvbVar.h = i12;
                } else {
                    qvbVar.h = 0;
                    i12 = 0;
                }
                if (i8 == 3) {
                    jybVar.X.e(i12, 3);
                    jybVar.X.e(qvbVar.g, 2);
                    jybVar.X.e(qvbVar.f, 1);
                    p pVar5 = jybVar.X;
                    int i13 = qvbVar.e;
                    if (i13 == 0) {
                        i13 = qvbVar.c;
                    }
                    pVar5.e(i13, 0);
                }
            }
            svb.t1(false, false);
            jybVar.w0.m1();
            return;
        }
        int i14 = jybVar.Z;
        if (i14 != -1 && i14 != i2) {
            runnable.run();
        }
        jybVar.Y = i;
        jybVar.Z = i2;
        if (z) {
            runnable.run();
        } else if (!jybVar.b0) {
            jybVar.b0 = true;
            jybVar.fragmentView.postDelayed(runnable, 16L);
        }
    }

    @Override
    public final int d(int i) {
        qvb qvbVar;
        jyb jybVar = this.a;
        if (jybVar.n == 3) {
            rvb rvbVar = jybVar.g0;
            if (rvbVar.T && i == 0 && (qvbVar = (qvb) rvbVar.b0.get(svb.n)) != null) {
                return qvbVar.e;
            }
            return 0;
        }
        return 0;
    }
}
