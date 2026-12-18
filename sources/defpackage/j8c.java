package defpackage;

import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.q;
public final class j8c implements xp2 {
    public final f9c a;

    public j8c(f9c f9cVar) {
        this.a = f9cVar;
    }

    @Override
    public final void a(boolean z) {
        int i;
        int i2;
        f9c f9cVar = this.a;
        h6c h6cVar = f9cVar.w;
        if (z) {
            if (h6cVar.r == null) {
                f9cVar.finishFragment();
                i2 = ((e) f9cVar).currentAccount;
                ep7.s1(i2).K4(h6cVar.b, h6cVar);
                v18.e().k(v18.x4, h6cVar.b, h6cVar);
                return;
            }
            StringBuilder sb = new StringBuilder("https://");
            i = ((e) f9cVar).currentAccount;
            sb.append(ep7.s1(i).S2);
            sb.append("/addtheme/");
            sb.append(h6cVar.r.slug);
            String sb2 = sb.toString();
            f9cVar.showDialog(new tva(f9cVar.getParentActivity(), null, sb2, false, sb2, false, null));
            return;
        }
        ek.T(f9cVar, 1, null, null);
    }

    @Override
    public final void b() {
        f9c f9cVar = this.a;
        if (f9cVar.getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(f9cVar.getParentActivity());
            String M0 = on6.M0(2131751443, null);
            ee eeVar = alertDialog$Builder.a;
            eeVar.V = M0;
            eeVar.X = on6.M0(2131751444, null);
            alertDialog$Builder.j(on6.M0(2131751557, null), new t6c(this, (byte) 1));
            alertDialog$Builder.g(on6.M0(2131752564, null), null);
            f9cVar.showDialog(eeVar);
            TextView textView = (TextView) eeVar.d(-1);
            if (textView != null) {
                m7c.X(textView, j6c.k7, f9cVar.a);
            }
        }
    }

    @Override
    public final void c(int i, int i2, boolean z) {
        f9c f9cVar = this.a;
        if (f9cVar.b == 2) {
            f9cVar.n1(i, i2, true);
            return;
        }
        Runnable runnable = f9cVar.d0;
        h6c h6cVar = f9cVar.w;
        if (i2 == -1) {
            int i3 = f9cVar.n;
            if (i3 == 1 || i3 == 2) {
                long j = f9cVar.N;
                if (j != 0) {
                    h6cVar.j = j;
                } else {
                    h6cVar.j = 0L;
                }
                long j2 = f9cVar.O;
                if (j2 != 0) {
                    h6cVar.k = j2;
                } else {
                    h6cVar.k = 0L;
                }
                long j3 = f9cVar.P;
                if (j3 != 0) {
                    h6cVar.l = j3;
                } else {
                    h6cVar.l = 0L;
                }
                long j4 = f9cVar.Q;
                if (j4 != 0) {
                    h6cVar.m = j4;
                } else {
                    h6cVar.m = 0L;
                }
                h6cVar.n = f9cVar.T;
                if (i3 == 2) {
                    int B0 = j6c.B0(j6c.ye);
                    int B02 = j6c.B0(j6c.ze);
                    int B03 = j6c.B0(j6c.Ae);
                    int B04 = j6c.B0(j6c.Be);
                    int i4 = (int) h6cVar.k;
                    int i5 = (int) h6cVar.l;
                    int i6 = (int) h6cVar.m;
                    int i7 = (int) h6cVar.j;
                    q qVar = f9cVar.a0;
                    if (i6 != 0) {
                        B04 = i6;
                    }
                    qVar.e(B04, 3);
                    q qVar2 = f9cVar.a0;
                    if (i5 != 0) {
                        B03 = i5;
                    }
                    qVar2.e(B03, 2);
                    q qVar3 = f9cVar.a0;
                    if (i4 != 0) {
                        B02 = i4;
                    }
                    qVar3.e(B02, 1);
                    q qVar4 = f9cVar.a0;
                    if (i7 != 0) {
                        B0 = i7;
                    }
                    qVar4.e(B0, 0);
                }
            }
            int i8 = f9cVar.n;
            if (i8 == 1 || i8 == 3) {
                int i9 = f9cVar.I;
                if (i9 != 0) {
                    h6cVar.e = i9;
                } else {
                    h6cVar.e = 0;
                }
                int i10 = f9cVar.J;
                if (i10 != 0) {
                    h6cVar.f = i10;
                } else {
                    h6cVar.f = 0;
                }
                int i11 = f9cVar.K;
                if (i11 != 0) {
                    h6cVar.g = i11;
                } else {
                    h6cVar.g = 0;
                }
                int i12 = f9cVar.L;
                if (i12 != 0) {
                    h6cVar.h = i12;
                } else {
                    h6cVar.h = 0;
                    i12 = 0;
                }
                if (i8 == 3) {
                    f9cVar.a0.e(i12, 3);
                    f9cVar.a0.e(h6cVar.g, 2);
                    f9cVar.a0.e(h6cVar.f, 1);
                    q qVar5 = f9cVar.a0;
                    int i13 = h6cVar.e;
                    if (i13 == 0) {
                        i13 = h6cVar.c;
                    }
                    qVar5.e(i13, 0);
                }
            }
            j6c.r1(false, false);
            f9cVar.z0.m1();
            return;
        }
        int i14 = f9cVar.c0;
        if (i14 != -1 && i14 != i2) {
            runnable.run();
        }
        f9cVar.b0 = i;
        f9cVar.c0 = i2;
        if (z) {
            runnable.run();
        } else if (!f9cVar.e0) {
            f9cVar.e0 = true;
            f9cVar.fragmentView.postDelayed(runnable, 16L);
        }
    }

    @Override
    public final int d(int i) {
        h6c h6cVar;
        f9c f9cVar = this.a;
        if (f9cVar.n == 3) {
            i6c i6cVar = f9cVar.j0;
            if (i6cVar.W && i == 0 && (h6cVar = (h6c) i6cVar.e0.get(j6c.n)) != null) {
                return h6cVar.e;
            }
            return 0;
        }
        return 0;
    }
}
