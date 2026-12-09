package defpackage;

import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.p;
public final class hyb implements ho2 {
    public final dzb a;

    public hyb(dzb dzbVar) {
        this.a = dzbVar;
    }

    @Override
    public final void a(boolean z) {
        int i;
        int i2;
        dzb dzbVar = this.a;
        lwb lwbVar = dzbVar.w;
        if (z) {
            if (lwbVar.r == null) {
                dzbVar.finishFragment();
                i2 = ((e) dzbVar).currentAccount;
                xi7.s1(i2).K4(lwbVar.b, lwbVar);
                dv7.e().k(dv7.x4, lwbVar.b, lwbVar);
                return;
            }
            StringBuilder sb = new StringBuilder("https://");
            i = ((e) dzbVar).currentAccount;
            sb.append(xi7.s1(i).P2);
            sb.append("/addtheme/");
            sb.append(lwbVar.r.slug);
            String sb2 = sb.toString();
            dzbVar.showDialog(new nma(dzbVar.getParentActivity(), null, sb2, false, sb2, false, null));
            return;
        }
        dk.T(dzbVar, 1, null, null);
    }

    @Override
    public final void b() {
        dzb dzbVar = this.a;
        if (dzbVar.getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(dzbVar.getParentActivity());
            String M0 = kh6.M0(2131751442, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = kh6.M0(2131751443, null);
            alertDialog$Builder.j(kh6.M0(2131751556, null), new hoa(this, (byte) 29));
            alertDialog$Builder.g(kh6.M0(2131752563, null), null);
            dzbVar.showDialog(deVar);
            TextView textView = (TextView) deVar.d(-1);
            if (textView != null) {
                lxb.X(textView, nwb.q7, dzbVar.a);
            }
        }
    }

    @Override
    public final void c(int i, int i2, boolean z) {
        dzb dzbVar = this.a;
        if (dzbVar.b == 2) {
            dzbVar.f1(i, i2, true);
            return;
        }
        Runnable runnable = dzbVar.a0;
        lwb lwbVar = dzbVar.w;
        if (i2 == -1) {
            int i3 = dzbVar.n;
            if (i3 == 1 || i3 == 2) {
                long j = dzbVar.K;
                if (j != 0) {
                    lwbVar.j = j;
                } else {
                    lwbVar.j = 0L;
                }
                long j2 = dzbVar.L;
                if (j2 != 0) {
                    lwbVar.k = j2;
                } else {
                    lwbVar.k = 0L;
                }
                long j3 = dzbVar.M;
                if (j3 != 0) {
                    lwbVar.l = j3;
                } else {
                    lwbVar.l = 0L;
                }
                long j4 = dzbVar.N;
                if (j4 != 0) {
                    lwbVar.m = j4;
                } else {
                    lwbVar.m = 0L;
                }
                lwbVar.n = dzbVar.Q;
                if (i3 == 2) {
                    int D0 = nwb.D0(nwb.Ee);
                    int D02 = nwb.D0(nwb.Fe);
                    int D03 = nwb.D0(nwb.Ge);
                    int D04 = nwb.D0(nwb.He);
                    int i4 = (int) lwbVar.k;
                    int i5 = (int) lwbVar.l;
                    int i6 = (int) lwbVar.m;
                    int i7 = (int) lwbVar.j;
                    p pVar = dzbVar.X;
                    if (i6 != 0) {
                        D04 = i6;
                    }
                    pVar.e(D04, 3);
                    p pVar2 = dzbVar.X;
                    if (i5 != 0) {
                        D03 = i5;
                    }
                    pVar2.e(D03, 2);
                    p pVar3 = dzbVar.X;
                    if (i4 != 0) {
                        D02 = i4;
                    }
                    pVar3.e(D02, 1);
                    p pVar4 = dzbVar.X;
                    if (i7 != 0) {
                        D0 = i7;
                    }
                    pVar4.e(D0, 0);
                }
            }
            int i8 = dzbVar.n;
            if (i8 == 1 || i8 == 3) {
                int i9 = dzbVar.F;
                if (i9 != 0) {
                    lwbVar.e = i9;
                } else {
                    lwbVar.e = 0;
                }
                int i10 = dzbVar.G;
                if (i10 != 0) {
                    lwbVar.f = i10;
                } else {
                    lwbVar.f = 0;
                }
                int i11 = dzbVar.H;
                if (i11 != 0) {
                    lwbVar.g = i11;
                } else {
                    lwbVar.g = 0;
                }
                int i12 = dzbVar.I;
                if (i12 != 0) {
                    lwbVar.h = i12;
                } else {
                    lwbVar.h = 0;
                    i12 = 0;
                }
                if (i8 == 3) {
                    dzbVar.X.e(i12, 3);
                    dzbVar.X.e(lwbVar.g, 2);
                    dzbVar.X.e(lwbVar.f, 1);
                    p pVar5 = dzbVar.X;
                    int i13 = lwbVar.e;
                    if (i13 == 0) {
                        i13 = lwbVar.c;
                    }
                    pVar5.e(i13, 0);
                }
            }
            nwb.t1(false, false);
            dzbVar.w0.m1();
            return;
        }
        int i14 = dzbVar.Z;
        if (i14 != -1 && i14 != i2) {
            runnable.run();
        }
        dzbVar.Y = i;
        dzbVar.Z = i2;
        if (z) {
            runnable.run();
        } else if (!dzbVar.b0) {
            dzbVar.b0 = true;
            dzbVar.fragmentView.postDelayed(runnable, 16L);
        }
    }

    @Override
    public final int d(int i) {
        lwb lwbVar;
        dzb dzbVar = this.a;
        if (dzbVar.n == 3) {
            mwb mwbVar = dzbVar.g0;
            if (mwbVar.T && i == 0 && (lwbVar = (lwb) mwbVar.b0.get(nwb.n)) != null) {
                return lwbVar.e;
            }
            return 0;
        }
        return 0;
    }
}
