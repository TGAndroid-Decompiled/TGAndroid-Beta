package defpackage;

import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.q;
public final class ntd implements sq2 {
    public final jud a;

    public ntd(jud judVar) {
        this.a = judVar;
    }

    @Override
    public final void a(boolean z) {
        int i;
        int i2;
        jud judVar = this.a;
        mrd mrdVar = judVar.w;
        if (z) {
            if (mrdVar.r == null) {
                judVar.finishFragment();
                i2 = ((e) judVar).currentAccount;
                kq7.w1(i2).Q4(mrdVar.b, mrdVar);
                e38.e().k(e38.B4, mrdVar.b, mrdVar);
                return;
            }
            StringBuilder sb = new StringBuilder("https://");
            i = ((e) judVar).currentAccount;
            sb.append(kq7.w1(i).S2);
            sb.append("/addtheme/");
            sb.append(mrdVar.r.slug);
            String sb2 = sb.toString();
            judVar.showDialog(new bxa(judVar.getParentActivity(), null, sb2, false, sb2, false, null));
            return;
        }
        dl.T(judVar, 1, null, null);
    }

    @Override
    public final void b() {
        jud judVar = this.a;
        if (judVar.getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(judVar.getParentActivity());
            String M0 = qo6.M0(2131751407, null);
            df dfVar = alertDialog$Builder.a;
            dfVar.V = M0;
            dfVar.X = qo6.M0(2131751408, null);
            alertDialog$Builder.j(qo6.M0(2131751521, null), new ryb(this, (byte) 6));
            alertDialog$Builder.g(qo6.M0(2131752532, null), null);
            judVar.showDialog(dfVar);
            TextView textView = (TextView) dfVar.d(-1);
            if (textView != null) {
                qsd.X(textView, ord.k7, judVar.a);
            }
        }
    }

    @Override
    public final void c(int i, int i2, boolean z) {
        jud judVar = this.a;
        if (judVar.b == 2) {
            judVar.n1(i, i2, true);
            return;
        }
        Runnable runnable = judVar.d0;
        mrd mrdVar = judVar.w;
        if (i2 == -1) {
            int i3 = judVar.n;
            if (i3 == 1 || i3 == 2) {
                long j = judVar.N;
                if (j != 0) {
                    mrdVar.j = j;
                } else {
                    mrdVar.j = 0L;
                }
                long j2 = judVar.O;
                if (j2 != 0) {
                    mrdVar.k = j2;
                } else {
                    mrdVar.k = 0L;
                }
                long j3 = judVar.P;
                if (j3 != 0) {
                    mrdVar.l = j3;
                } else {
                    mrdVar.l = 0L;
                }
                long j4 = judVar.Q;
                if (j4 != 0) {
                    mrdVar.m = j4;
                } else {
                    mrdVar.m = 0L;
                }
                mrdVar.n = judVar.T;
                if (i3 == 2) {
                    int C0 = ord.C0(ord.ye);
                    int C02 = ord.C0(ord.ze);
                    int C03 = ord.C0(ord.Ae);
                    int C04 = ord.C0(ord.Be);
                    int i4 = (int) mrdVar.k;
                    int i5 = (int) mrdVar.l;
                    int i6 = (int) mrdVar.m;
                    int i7 = (int) mrdVar.j;
                    q qVar = judVar.a0;
                    if (i6 != 0) {
                        C04 = i6;
                    }
                    qVar.e(C04, 3);
                    q qVar2 = judVar.a0;
                    if (i5 != 0) {
                        C03 = i5;
                    }
                    qVar2.e(C03, 2);
                    q qVar3 = judVar.a0;
                    if (i4 != 0) {
                        C02 = i4;
                    }
                    qVar3.e(C02, 1);
                    q qVar4 = judVar.a0;
                    if (i7 != 0) {
                        C0 = i7;
                    }
                    qVar4.e(C0, 0);
                }
            }
            int i8 = judVar.n;
            if (i8 == 1 || i8 == 3) {
                int i9 = judVar.I;
                if (i9 != 0) {
                    mrdVar.e = i9;
                } else {
                    mrdVar.e = 0;
                }
                int i10 = judVar.J;
                if (i10 != 0) {
                    mrdVar.f = i10;
                } else {
                    mrdVar.f = 0;
                }
                int i11 = judVar.K;
                if (i11 != 0) {
                    mrdVar.g = i11;
                } else {
                    mrdVar.g = 0;
                }
                int i12 = judVar.L;
                if (i12 != 0) {
                    mrdVar.h = i12;
                } else {
                    mrdVar.h = 0;
                    i12 = 0;
                }
                if (i8 == 3) {
                    judVar.a0.e(i12, 3);
                    judVar.a0.e(mrdVar.g, 2);
                    judVar.a0.e(mrdVar.f, 1);
                    q qVar5 = judVar.a0;
                    int i13 = mrdVar.e;
                    if (i13 == 0) {
                        i13 = mrdVar.c;
                    }
                    qVar5.e(i13, 0);
                }
            }
            ord.s1(false, false);
            judVar.z0.n1();
            return;
        }
        int i14 = judVar.c0;
        if (i14 != -1 && i14 != i2) {
            runnable.run();
        }
        judVar.b0 = i;
        judVar.c0 = i2;
        if (z) {
            runnable.run();
        } else if (!judVar.e0) {
            judVar.e0 = true;
            judVar.fragmentView.postDelayed(runnable, 16L);
        }
    }

    @Override
    public final int d(int i) {
        mrd mrdVar;
        jud judVar = this.a;
        if (judVar.n == 3) {
            nrd nrdVar = judVar.j0;
            if (nrdVar.W && i == 0 && (mrdVar = (mrd) nrdVar.e0.get(ord.n)) != null) {
                return mrdVar.e;
            }
            return 0;
        }
        return 0;
    }
}
