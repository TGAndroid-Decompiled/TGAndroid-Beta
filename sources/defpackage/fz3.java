package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public class fz3 extends sy0 implements ss7 {
    public static int B1 = 1;
    public final ArrayList A1;
    public String k1;
    public int l1;
    public final dy3 m1;
    public final ey3 n1;
    public final tr1 o1;
    public final ez3 p1;
    public float q1;
    public final boolean r1;
    public final boolean s1;
    public boolean t1;
    public int u1;
    public tw4 v1;
    public float w1;
    public ujf x1;
    public f51 y1;
    public zjf z1;

    public fz3(wue wueVar, Context context, boolean z, boolean z2) {
        super(1, wueVar, context, true);
        int i;
        this.k1 = null;
        this.l1 = -1;
        this.m1 = new TLRPC.Document();
        this.n1 = new TLRPC.Document();
        this.q1 = -1.0f;
        this.A1 = new ArrayList();
        this.r1 = z;
        this.s1 = z2;
        this.I = true;
        E(ave.u0(ave.b5, wueVar));
        this.u1 = this.I0;
        this.w = true;
        v0(false);
        this.b = new gy3(this, context);
        tr1 tr1Var = new tr1((byte) 2, context, this);
        this.o1 = tr1Var;
        if (z) {
            i = 0;
        } else {
            i = B1;
        }
        tr1Var.b = i;
        tr1Var.setAdapter(new fy3(this, z, context));
        this.b.addView(tr1Var, g2i.e(-1, -1, 87));
        new d16(this.b, false, new cy3(this, (byte) 0));
        if (!z) {
            ez3 ez3Var = new ez3(context);
            this.p1 = ez3Var;
            ez3Var.K = new cy3(this, (byte) 1);
            ez3Var.J = tr1Var.b;
            ez3Var.invalidate();
            this.b.addView(ez3Var, g2i.e(-1, -2, 87));
        }
        ws7.f(this.a).b(this, ws7.z0);
        ws7.f(this.a).b(this, ws7.D0);
        boolean z3 = qe4.j;
        if (!z) {
            cw6.e0(this.a).E(5);
            cw6.e0(this.a).z();
            cw6.e0(this.a).Z0(true, true, false, 0);
        }
        cw6.e0(this.a).E(0);
        cw6.e0(this.a).Z0(false, true, false, 0);
        cw6.e0(this.a).Z0(false, true, false, 2);
        cw6.e0(this.a).Z0(false, true, false, 7);
    }

    public boolean A0(Runnable runnable) {
        return true;
    }

    public final void B0() {
        View[] viewPages;
        yy3 yy3Var;
        this.d = false;
        this.c.animate().translationY(0.0f).setDuration(250L).setInterpolator(kb.w).start();
        for (View view : this.o1.getViewPages()) {
            if (view instanceof uy3) {
                yy3 yy3Var2 = ((uy3) view).f;
                if (yy3Var2 != null) {
                    pm.x1(yy3Var2.e);
                }
            } else if ((view instanceof oy3) && (yy3Var = ((oy3) view).d) != null) {
                pm.x1(yy3Var.e);
            }
        }
    }

    public final void C0(int i) {
        if (y0(Integer.valueOf(i))) {
            if ((i != 1 || A0(new w03(this, i, (byte) 5))) && ((Boolean) this.z1.a(Integer.valueOf(i))).booleanValue()) {
                dismiss();
            }
        }
    }

    public final void D0() {
        boolean z;
        ArrayList arrayList = this.A1;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            dz3 dz3Var = (dz3) obj;
            boolean z0 = dz3Var.f.z0(6);
            ArrayList arrayList2 = dz3Var.c;
            int size2 = arrayList2.size();
            int i2 = -1;
            int i3 = 0;
            while (true) {
                z = true;
                if (i3 >= arrayList2.size()) {
                    break;
                }
                byte b = ((zy3) arrayList2.get(i3)).a;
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
                    arrayList2.add(size2, new az3(dz3Var, 6, 2131231196, rf6.M0(2131743857, null)));
                } else {
                    arrayList2.remove(i2);
                }
                dz3Var.requestLayout();
                dz3Var.invalidate();
            }
        }
    }

    public final void E0(zjf zjfVar) {
        View[] viewPages;
        this.z1 = zjfVar;
        for (View view : this.o1.getViewPages()) {
            if (view instanceof uy3) {
                ty3 ty3Var = ((uy3) view).c;
                if (ty3Var.L == null) {
                    ty3Var.D(null);
                }
            }
        }
    }

    @Override
    public final int K() {
        if (this.b.getMeasuredHeight() <= 0) {
            return pm.q.y;
        }
        return (int) (this.b.getMeasuredHeight() - this.o1.getY());
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        View[] viewPages;
        int i3 = ws7.z0;
        int i4 = ws7.D0;
        if (i == i3 || i == i4) {
            for (View view : this.o1.getViewPages()) {
                if (view instanceof uy3) {
                    uy3 uy3Var = (uy3) view;
                    if (i == i4 || ((uy3Var.a == 0 && ((Integer) objArr[0]).intValue() == 5) || (uy3Var.a == 1 && ((Integer) objArr[0]).intValue() == 0))) {
                        ty3 ty3Var = uy3Var.c;
                        if (ty3Var.L == null) {
                            ty3Var.D(null);
                        }
                    }
                }
            }
        }
    }

    @Override
    public final void dismiss() {
        ws7.f(this.a).n(this, ws7.z0);
        ws7.f(this.a).n(this, ws7.D0);
        B0();
        super.dismiss();
        boolean z = qe4.j;
    }

    @Override
    public final void l0() {
        int u0;
        super.l0();
        try {
            if (this.H0 < 0 && this.I0 == this.u1 && (u0 = ave.u0(ave.b5, this.K0)) != this.I0) {
                this.I0 = u0;
                this.u1 = u0;
                t0(u0);
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    public boolean y0(Integer num) {
        return true;
    }

    @Override
    public final boolean z() {
        if (this.o1.getTranslationY() >= ((int) this.q1)) {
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
