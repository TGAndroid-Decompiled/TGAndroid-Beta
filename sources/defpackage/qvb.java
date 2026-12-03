package defpackage;

import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.p;
public final class qvb implements yn2 {
    public final mwb a;

    public qvb(mwb mwbVar) {
        this.a = mwbVar;
    }

    @Override
    public final void a(boolean z) {
        int i;
        int i2;
        mwb mwbVar = this.a;
        utb utbVar = mwbVar.w;
        if (z) {
            if (utbVar.r == null) {
                mwbVar.finishFragment();
                i2 = ((e) mwbVar).currentAccount;
                yg7.s1(i2).I4(utbVar.b, utbVar);
                ds7.e().k(ds7.v4, utbVar.b, utbVar);
                return;
            }
            StringBuilder sb = new StringBuilder("https://");
            i = ((e) mwbVar).currentAccount;
            sb.append(yg7.s1(i).N2);
            sb.append("/addtheme/");
            sb.append(utbVar.r.slug);
            String sb2 = sb.toString();
            mwbVar.showDialog(new yja(mwbVar.getParentActivity(), null, sb2, false, sb2, false, null));
            return;
        }
        qj.T(mwbVar, 1, null, null);
    }

    @Override
    public final void b() {
        mwb mwbVar = this.a;
        if (mwbVar.getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(mwbVar.getParentActivity());
            String M0 = of6.M0(2131751441, null);
            pd pdVar = alertDialog$Builder.a;
            pdVar.S = M0;
            pdVar.U = of6.M0(2131751442, null);
            alertDialog$Builder.j(of6.M0(2131751555, null), new woa(this, (byte) 28));
            alertDialog$Builder.g(of6.M0(2131752562, null), null);
            mwbVar.showDialog(pdVar);
            TextView textView = (TextView) pdVar.c(-1);
            if (textView != null) {
                uub.X(textView, wtb.q7, mwbVar.a);
            }
        }
    }

    @Override
    public final void c(int i, int i2, boolean z) {
        mwb mwbVar = this.a;
        if (mwbVar.b == 2) {
            mwbVar.f1(i, i2, true);
            return;
        }
        Runnable runnable = mwbVar.a0;
        utb utbVar = mwbVar.w;
        if (i2 == -1) {
            int i3 = mwbVar.n;
            if (i3 == 1 || i3 == 2) {
                long j = mwbVar.K;
                if (j != 0) {
                    utbVar.j = j;
                } else {
                    utbVar.j = 0L;
                }
                long j2 = mwbVar.L;
                if (j2 != 0) {
                    utbVar.k = j2;
                } else {
                    utbVar.k = 0L;
                }
                long j3 = mwbVar.M;
                if (j3 != 0) {
                    utbVar.l = j3;
                } else {
                    utbVar.l = 0L;
                }
                long j4 = mwbVar.N;
                if (j4 != 0) {
                    utbVar.m = j4;
                } else {
                    utbVar.m = 0L;
                }
                utbVar.n = mwbVar.Q;
                if (i3 == 2) {
                    int C0 = wtb.C0(wtb.Ee);
                    int C02 = wtb.C0(wtb.Fe);
                    int C03 = wtb.C0(wtb.Ge);
                    int C04 = wtb.C0(wtb.He);
                    int i4 = (int) utbVar.k;
                    int i5 = (int) utbVar.l;
                    int i6 = (int) utbVar.m;
                    int i7 = (int) utbVar.j;
                    p pVar = mwbVar.X;
                    if (i6 != 0) {
                        C04 = i6;
                    }
                    pVar.e(C04, 3);
                    p pVar2 = mwbVar.X;
                    if (i5 != 0) {
                        C03 = i5;
                    }
                    pVar2.e(C03, 2);
                    p pVar3 = mwbVar.X;
                    if (i4 != 0) {
                        C02 = i4;
                    }
                    pVar3.e(C02, 1);
                    p pVar4 = mwbVar.X;
                    if (i7 != 0) {
                        C0 = i7;
                    }
                    pVar4.e(C0, 0);
                }
            }
            int i8 = mwbVar.n;
            if (i8 == 1 || i8 == 3) {
                int i9 = mwbVar.F;
                if (i9 != 0) {
                    utbVar.e = i9;
                } else {
                    utbVar.e = 0;
                }
                int i10 = mwbVar.G;
                if (i10 != 0) {
                    utbVar.f = i10;
                } else {
                    utbVar.f = 0;
                }
                int i11 = mwbVar.H;
                if (i11 != 0) {
                    utbVar.g = i11;
                } else {
                    utbVar.g = 0;
                }
                int i12 = mwbVar.I;
                if (i12 != 0) {
                    utbVar.h = i12;
                } else {
                    utbVar.h = 0;
                    i12 = 0;
                }
                if (i8 == 3) {
                    mwbVar.X.e(i12, 3);
                    mwbVar.X.e(utbVar.g, 2);
                    mwbVar.X.e(utbVar.f, 1);
                    p pVar5 = mwbVar.X;
                    int i13 = utbVar.e;
                    if (i13 == 0) {
                        i13 = utbVar.c;
                    }
                    pVar5.e(i13, 0);
                }
            }
            wtb.r1(false, false);
            mwbVar.w0.m1();
            return;
        }
        int i14 = mwbVar.Z;
        if (i14 != -1 && i14 != i2) {
            runnable.run();
        }
        mwbVar.Y = i;
        mwbVar.Z = i2;
        if (z) {
            runnable.run();
        } else if (!mwbVar.b0) {
            mwbVar.b0 = true;
            mwbVar.fragmentView.postDelayed(runnable, 16L);
        }
    }

    @Override
    public final int d(int i) {
        utb utbVar;
        mwb mwbVar = this.a;
        if (mwbVar.n == 3) {
            vtb vtbVar = mwbVar.g0;
            if (vtbVar.T && i == 0 && (utbVar = (utb) vtbVar.b0.get(wtb.n)) != null) {
                return utbVar.e;
            }
            return 0;
        }
        return 0;
    }
}
