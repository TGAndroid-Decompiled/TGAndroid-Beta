package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public class ez3 extends ly0 implements nt7 {
    public static int y1 = 1;
    public String h1;
    public int i1;
    public final by3 j1;
    public final cy3 k1;
    public final is1 l1;
    public final dz3 m1;
    public float n1;
    public final boolean o1;
    public final boolean p1;
    public boolean q1;
    public int r1;
    public ix4 s1;
    public float t1;
    public bkc u1;
    public y41 v1;
    public gkc w1;
    public final ArrayList x1;

    public ez3(hvb hvbVar, Context context, boolean z, boolean z2) {
        super(1, hvbVar, context, true);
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
        G(lvb.v0(lvb.h5, hvbVar));
        this.r1 = this.F0;
        this.w = true;
        v0(false);
        this.b = new ey3(this, context);
        is1 is1Var = new is1((byte) 2, context, this);
        this.l1 = is1Var;
        if (z) {
            i = 0;
        } else {
            i = y1;
        }
        is1Var.b = i;
        is1Var.setAdapter(new dy3(this, z, context));
        this.b.addView(is1Var, j0f.e(-1, -1, 87));
        new x16(this.b, false, new ay3(this, (byte) 0));
        if (!z) {
            dz3 dz3Var = new dz3(context);
            this.m1 = dz3Var;
            dz3Var.H = new ay3(this, (byte) 1);
            dz3Var.G = is1Var.b;
            dz3Var.invalidate();
            this.b.addView(dz3Var, j0f.e(-1, -2, 87));
        }
        rt7.f(this.a).b(this, rt7.z0);
        rt7.f(this.a).b(this, rt7.D0);
        boolean z3 = ef4.j;
        if (!z) {
            sw6.d0(this.a).D(5);
            sw6.d0(this.a).y();
            sw6.d0(this.a).Y0(true, true, false, 0);
        }
        sw6.d0(this.a).D(0);
        sw6.d0(this.a).Y0(false, true, false, 0);
        sw6.d0(this.a).Y0(false, true, false, 2);
        sw6.d0(this.a).Y0(false, true, false, 7);
    }

    public boolean A0(Runnable runnable) {
        return true;
    }

    public final void B0() {
        View[] viewPages;
        xy3 xy3Var;
        this.d = false;
        this.c.animate().translationY(0.0f).setDuration(250L).setInterpolator(hb.w).start();
        for (View view : this.l1.getViewPages()) {
            if (view instanceof ty3) {
                xy3 xy3Var2 = ((ty3) view).f;
                if (xy3Var2 != null) {
                    pl.v1(xy3Var2.e);
                }
            } else if ((view instanceof ny3) && (xy3Var = ((ny3) view).d) != null) {
                pl.v1(xy3Var.e);
            }
        }
    }

    public final void C0(int i) {
        if (y0(Integer.valueOf(i))) {
            if ((i != 1 || A0(new en3(this, i, (byte) 4))) && ((Boolean) this.w1.a(Integer.valueOf(i))).booleanValue()) {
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
            cz3 cz3Var = (cz3) obj;
            boolean z0 = cz3Var.f.z0(6);
            ArrayList arrayList2 = cz3Var.c;
            int size2 = arrayList2.size();
            int i2 = -1;
            int i3 = 0;
            while (true) {
                z = true;
                if (i3 >= arrayList2.size()) {
                    break;
                }
                byte b = ((yy3) arrayList2.get(i3)).a;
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
                    arrayList2.add(size2, new zy3(cz3Var, 6, 2131231193, ag6.M0(2131744038, null)));
                } else {
                    arrayList2.remove(i2);
                }
                cz3Var.requestLayout();
                cz3Var.invalidate();
            }
        }
    }

    public final void E0(gkc gkcVar) {
        View[] viewPages;
        this.w1 = gkcVar;
        for (View view : this.l1.getViewPages()) {
            if (view instanceof ty3) {
                sy3 sy3Var = ((ty3) view).c;
                if (sy3Var.I == null) {
                    sy3Var.D(null);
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
        int i3 = rt7.z0;
        int i4 = rt7.D0;
        if (i == i3 || i == i4) {
            for (View view : this.l1.getViewPages()) {
                if (view instanceof ty3) {
                    ty3 ty3Var = (ty3) view;
                    if (i == i4 || ((ty3Var.a == 0 && ((Integer) objArr[0]).intValue() == 5) || (ty3Var.a == 1 && ((Integer) objArr[0]).intValue() == 0))) {
                        sy3 sy3Var = ty3Var.c;
                        if (sy3Var.I == null) {
                            sy3Var.D(null);
                        }
                    }
                }
            }
        }
    }

    @Override
    public final void dismiss() {
        rt7.f(this.a).n(this, rt7.z0);
        rt7.f(this.a).n(this, rt7.D0);
        B0();
        super.dismiss();
        boolean z = ef4.j;
    }

    @Override
    public final void l0() {
        int v0;
        super.l0();
        try {
            if (this.E0 < 0 && this.F0 == this.r1 && (v0 = lvb.v0(lvb.h5, this.H0)) != this.F0) {
                this.F0 = v0;
                this.r1 = v0;
                t0(v0);
            }
        } catch (Exception e) {
            ef4.g(e, true);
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
