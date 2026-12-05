package defpackage;

import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.p;
public final class gxb implements yn2 {
    public final cyb a;

    public gxb(cyb cybVar) {
        this.a = cybVar;
    }

    @Override
    public final void a(boolean z) {
        int i;
        int i2;
        cyb cybVar = this.a;
        jvb jvbVar = cybVar.w;
        if (z) {
            if (jvbVar.r == null) {
                cybVar.finishFragment();
                i2 = ((e) cybVar).currentAccount;
                kh7.s1(i2).K4(jvbVar.b, jvbVar);
                rt7.e().k(rt7.x4, jvbVar.b, jvbVar);
                return;
            }
            StringBuilder sb = new StringBuilder("https://");
            i = ((e) cybVar).currentAccount;
            sb.append(kh7.s1(i).P2);
            sb.append("/addtheme/");
            sb.append(jvbVar.r.slug);
            String sb2 = sb.toString();
            cybVar.showDialog(new fla(cybVar.getParentActivity(), null, sb2, false, sb2, false, null));
            return;
        }
        rj.T(cybVar, 1, null, null);
    }

    @Override
    public final void b() {
        cyb cybVar = this.a;
        if (cybVar.getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(cybVar.getParentActivity());
            String M0 = ag6.M0(2131751441, null);
            qd qdVar = alertDialog$Builder.a;
            qdVar.S = M0;
            qdVar.U = ag6.M0(2131751442, null);
            alertDialog$Builder.j(ag6.M0(2131751555, null), new eqa(this, (byte) 28));
            alertDialog$Builder.g(ag6.M0(2131752562, null), null);
            cybVar.showDialog(qdVar);
            TextView textView = (TextView) qdVar.c(-1);
            if (textView != null) {
                jwb.X(textView, lvb.q7, cybVar.a);
            }
        }
    }

    @Override
    public final void c(int i, int i2, boolean z) {
        cyb cybVar = this.a;
        if (cybVar.b == 2) {
            cybVar.f1(i, i2, true);
            return;
        }
        Runnable runnable = cybVar.a0;
        jvb jvbVar = cybVar.w;
        if (i2 == -1) {
            int i3 = cybVar.n;
            if (i3 == 1 || i3 == 2) {
                long j = cybVar.K;
                if (j != 0) {
                    jvbVar.j = j;
                } else {
                    jvbVar.j = 0L;
                }
                long j2 = cybVar.L;
                if (j2 != 0) {
                    jvbVar.k = j2;
                } else {
                    jvbVar.k = 0L;
                }
                long j3 = cybVar.M;
                if (j3 != 0) {
                    jvbVar.l = j3;
                } else {
                    jvbVar.l = 0L;
                }
                long j4 = cybVar.N;
                if (j4 != 0) {
                    jvbVar.m = j4;
                } else {
                    jvbVar.m = 0L;
                }
                jvbVar.n = cybVar.Q;
                if (i3 == 2) {
                    int C0 = lvb.C0(lvb.Ee);
                    int C02 = lvb.C0(lvb.Fe);
                    int C03 = lvb.C0(lvb.Ge);
                    int C04 = lvb.C0(lvb.He);
                    int i4 = (int) jvbVar.k;
                    int i5 = (int) jvbVar.l;
                    int i6 = (int) jvbVar.m;
                    int i7 = (int) jvbVar.j;
                    p pVar = cybVar.X;
                    if (i6 != 0) {
                        C04 = i6;
                    }
                    pVar.e(C04, 3);
                    p pVar2 = cybVar.X;
                    if (i5 != 0) {
                        C03 = i5;
                    }
                    pVar2.e(C03, 2);
                    p pVar3 = cybVar.X;
                    if (i4 != 0) {
                        C02 = i4;
                    }
                    pVar3.e(C02, 1);
                    p pVar4 = cybVar.X;
                    if (i7 != 0) {
                        C0 = i7;
                    }
                    pVar4.e(C0, 0);
                }
            }
            int i8 = cybVar.n;
            if (i8 == 1 || i8 == 3) {
                int i9 = cybVar.F;
                if (i9 != 0) {
                    jvbVar.e = i9;
                } else {
                    jvbVar.e = 0;
                }
                int i10 = cybVar.G;
                if (i10 != 0) {
                    jvbVar.f = i10;
                } else {
                    jvbVar.f = 0;
                }
                int i11 = cybVar.H;
                if (i11 != 0) {
                    jvbVar.g = i11;
                } else {
                    jvbVar.g = 0;
                }
                int i12 = cybVar.I;
                if (i12 != 0) {
                    jvbVar.h = i12;
                } else {
                    jvbVar.h = 0;
                    i12 = 0;
                }
                if (i8 == 3) {
                    cybVar.X.e(i12, 3);
                    cybVar.X.e(jvbVar.g, 2);
                    cybVar.X.e(jvbVar.f, 1);
                    p pVar5 = cybVar.X;
                    int i13 = jvbVar.e;
                    if (i13 == 0) {
                        i13 = jvbVar.c;
                    }
                    pVar5.e(i13, 0);
                }
            }
            lvb.r1(false, false);
            cybVar.w0.l1();
            return;
        }
        int i14 = cybVar.Z;
        if (i14 != -1 && i14 != i2) {
            runnable.run();
        }
        cybVar.Y = i;
        cybVar.Z = i2;
        if (z) {
            runnable.run();
        } else if (!cybVar.b0) {
            cybVar.b0 = true;
            cybVar.fragmentView.postDelayed(runnable, 16L);
        }
    }

    @Override
    public final int d(int i) {
        jvb jvbVar;
        cyb cybVar = this.a;
        if (cybVar.n == 3) {
            kvb kvbVar = cybVar.g0;
            if (kvbVar.T && i == 0 && (jvbVar = (jvb) kvbVar.b0.get(lvb.n)) != null) {
                return jvbVar.e;
            }
            return 0;
        }
        return 0;
    }
}
