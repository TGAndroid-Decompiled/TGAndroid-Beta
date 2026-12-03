package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public class dz3 extends ly0 implements as7 {
    public static int y1 = 1;
    public String h1;
    public int i1;
    public final ay3 j1;
    public final by3 k1;
    public final js1 l1;
    public final cz3 m1;
    public float n1;
    public final boolean o1;
    public final boolean p1;
    public boolean q1;
    public int r1;
    public ax4 s1;
    public float t1;
    public mic u1;
    public y41 v1;
    public ric w1;
    public final ArrayList x1;

    public dz3(stb stbVar, Context context, boolean z, boolean z2) {
        super(1, stbVar, context, true);
        int i;
        this.h1 = null;
        this.i1 = -1;
        this.j1 = new TLRPC.Document();
        this.k1 = new TLRPC.Document();
        this.n1 = -1.0f;
        this.x1 = new ArrayList();
        this.o1 = z;
        this.p1 = z2;
        this.F = true;
        H(wtb.v0(wtb.h5, stbVar));
        this.r1 = this.F0;
        this.w = true;
        v0(false);
        this.b = new dy3(this, context);
        js1 js1Var = new js1((byte) 2, context, this);
        this.l1 = js1Var;
        if (z) {
            i = 0;
        } else {
            i = y1;
        }
        js1Var.b = i;
        js1Var.setAdapter(new cy3(this, z, context));
        this.b.addView(js1Var, sye.e(-1, -1, 87));
        new o16(this.b, false, new zx3(this, (byte) 0));
        if (!z) {
            cz3 cz3Var = new cz3(context);
            this.m1 = cz3Var;
            cz3Var.H = new zx3(this, (byte) 1);
            cz3Var.G = js1Var.b;
            cz3Var.invalidate();
            this.b.addView(cz3Var, sye.e(-1, -2, 87));
        }
        es7.f(this.a).b(this, es7.x0);
        es7.f(this.a).b(this, es7.B0);
        boolean z3 = ve4.j;
        if (!z) {
            iw6.d0(this.a).D(5);
            iw6.d0(this.a).y();
            iw6.d0(this.a).Y0(true, true, false, 0);
        }
        iw6.d0(this.a).D(0);
        iw6.d0(this.a).Y0(false, true, false, 0);
        iw6.d0(this.a).Y0(false, true, false, 2);
        iw6.d0(this.a).Y0(false, true, false, 7);
    }

    public boolean A0(Runnable runnable) {
        return true;
    }

    public final void B0() {
        View[] viewPages;
        wy3 wy3Var;
        this.d = false;
        this.c.animate().translationY(0.0f).setDuration(250L).setInterpolator(hb.w).start();
        for (View view : this.l1.getViewPages()) {
            if (view instanceof sy3) {
                wy3 wy3Var2 = ((sy3) view).f;
                if (wy3Var2 != null) {
                    pl.v1(wy3Var2.e);
                }
            } else if ((view instanceof my3) && (wy3Var = ((my3) view).d) != null) {
                pl.v1(wy3Var.e);
            }
        }
    }

    public final void C0(int i) {
        if (y0(Integer.valueOf(i))) {
            if ((i != 1 || A0(new fn3(this, i, (byte) 4))) && ((Boolean) this.w1.a(Integer.valueOf(i))).booleanValue()) {
                dismiss();
            }
        }
    }

    public final void D0() {
        boolean z;
        ArrayList arrayList = this.x1;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            bz3 bz3Var = (bz3) obj;
            boolean z0 = bz3Var.f.z0(6);
            ArrayList arrayList2 = bz3Var.c;
            int size2 = arrayList2.size();
            int i2 = -1;
            int i3 = 0;
            while (true) {
                z = true;
                if (i3 >= arrayList2.size()) {
                    break;
                }
                byte b = ((xy3) arrayList2.get(i3)).a;
                if (b == 6) {
                    i2 = i3;
                }
                if (size2 == arrayList2.size() && (b == 1 || b == 2 || b == 3)) {
                    size2 = i3;
                }
                i3++;
            }
            if (i2 < 0) {
                z = false;
            }
            if (z0 != z) {
                if (z0) {
                    arrayList2.add(size2, new yy3(bz3Var, 6, 2131231193, qf6.M0(2131744080, null)));
                } else {
                    arrayList2.remove(i2);
                }
                bz3Var.requestLayout();
                bz3Var.invalidate();
            }
        }
    }

    public final void E0(ric ricVar) {
        View[] viewPages;
        this.w1 = ricVar;
        for (View view : this.l1.getViewPages()) {
            if (view instanceof sy3) {
                ry3 ry3Var = ((sy3) view).c;
                if (ry3Var.I == null) {
                    ry3Var.D(null);
                }
            }
        }
    }

    @Override
    public final int L() {
        if (this.b.getMeasuredHeight() <= 0) {
            return pl.q.y;
        }
        return (int) (this.b.getMeasuredHeight() - this.l1.getY());
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        View[] viewPages;
        int i3 = es7.x0;
        int i4 = es7.B0;
        if (i == i3 || i == i4) {
            for (View view : this.l1.getViewPages()) {
                if (view instanceof sy3) {
                    sy3 sy3Var = (sy3) view;
                    if (i == i4 || ((sy3Var.a == 0 && ((Integer) objArr[0]).intValue() == 5) || (sy3Var.a == 1 && ((Integer) objArr[0]).intValue() == 0))) {
                        ry3 ry3Var = sy3Var.c;
                        if (ry3Var.I == null) {
                            ry3Var.D(null);
                        }
                    }
                }
            }
        }
    }

    @Override
    public final void dismiss() {
        es7.f(this.a).n(this, es7.x0);
        es7.f(this.a).n(this, es7.B0);
        B0();
        super.dismiss();
        boolean z = ve4.j;
    }

    @Override
    public final void l0() {
        int v0;
        super.l0();
        try {
            if (this.E0 < 0 && this.F0 == this.r1 && (v0 = wtb.v0(wtb.h5, this.H0)) != this.F0) {
                this.F0 = v0;
                this.r1 = v0;
                t0(v0);
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    public boolean y0(Integer num) {
        return true;
    }

    @Override
    public final boolean z() {
        if (this.l1.getTranslationY() >= ((int) this.n1)) {
            return true;
        }
        return false;
    }

    public boolean z0(Integer num) {
        if (num.intValue() != 6) {
            return true;
        }
        return false;
    }
}
