package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public class kz3 extends vy0 implements nu7 {
    public static int y1 = 1;
    public String h1;
    public int i1;
    public final hy3 j1;
    public final iy3 k1;
    public final rs1 l1;
    public final jz3 m1;
    public float n1;
    public final boolean o1;
    public final boolean p1;
    public boolean q1;
    public int r1;
    public qx4 s1;
    public float t1;
    public tkc u1;
    public i51 v1;
    public ykc w1;
    public final ArrayList x1;

    public kz3(ewb ewbVar, Context context, boolean z, boolean z2) {
        super(1, ewbVar, context, true);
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
        G(jwb.w0(jwb.h5, ewbVar));
        this.r1 = this.F0;
        this.w = true;
        v0(false);
        this.b = new ky3(this, context);
        rs1 rs1Var = new rs1((byte) 2, context, this);
        this.l1 = rs1Var;
        if (z) {
            i = 0;
        } else {
            i = y1;
        }
        rs1Var.b = i;
        rs1Var.setAdapter(new jy3(this, z, context));
        this.b.addView(rs1Var, b1f.e(-1, -1, 87));
        new f36(this.b, false, new gy3(this, (byte) 0));
        if (!z) {
            jz3 jz3Var = new jz3(context);
            this.m1 = jz3Var;
            jz3Var.H = new gy3(this, (byte) 1);
            jz3Var.G = rs1Var.b;
            jz3Var.invalidate();
            this.b.addView(jz3Var, b1f.e(-1, -2, 87));
        }
        ru7.f(this.a).b(this, ru7.z0);
        ru7.f(this.a).b(this, ru7.D0);
        boolean z3 = lf4.j;
        if (!z) {
            rx6.d0(this.a).D(5);
            rx6.d0(this.a).y();
            rx6.d0(this.a).Y0(true, true, false, 0);
        }
        rx6.d0(this.a).D(0);
        rx6.d0(this.a).Y0(false, true, false, 0);
        rx6.d0(this.a).Y0(false, true, false, 2);
        rx6.d0(this.a).Y0(false, true, false, 7);
    }

    @Override
    public final boolean A() {
        if (this.l1.getTranslationY() >= ((int) this.n1)) {
            return true;
        }
        return false;
    }

    public boolean A0(Runnable runnable) {
        return true;
    }

    public final void B0() {
        View[] viewPages;
        dz3 dz3Var;
        this.d = false;
        this.c.animate().translationY(0.0f).setDuration(250L).setInterpolator(jb.w).start();
        for (View view : this.l1.getViewPages()) {
            if (view instanceof zy3) {
                dz3 dz3Var2 = ((zy3) view).f;
                if (dz3Var2 != null) {
                    am.w1(dz3Var2.e);
                }
            } else if ((view instanceof ty3) && (dz3Var = ((ty3) view).d) != null) {
                am.w1(dz3Var.e);
            }
        }
    }

    public final void C0(int i) {
        if (y0(Integer.valueOf(i))) {
            if ((i != 1 || A0(new t23(this, i, (byte) 5))) && ((Boolean) this.w1.a(Integer.valueOf(i))).booleanValue()) {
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
            iz3 iz3Var = (iz3) obj;
            boolean z0 = iz3Var.f.z0(6);
            ArrayList arrayList2 = iz3Var.c;
            int size2 = arrayList2.size();
            int i2 = -1;
            int i3 = 0;
            while (true) {
                z = true;
                if (i3 >= arrayList2.size()) {
                    break;
                }
                byte b = ((ez3) arrayList2.get(i3)).a;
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
                    arrayList2.add(size2, new fz3(iz3Var, 6, 2131231193, jh6.M0(2131744016, null)));
                } else {
                    arrayList2.remove(i2);
                }
                iz3Var.requestLayout();
                iz3Var.invalidate();
            }
        }
    }

    public final void E0(ykc ykcVar) {
        View[] viewPages;
        this.w1 = ykcVar;
        for (View view : this.l1.getViewPages()) {
            if (view instanceof zy3) {
                yy3 yy3Var = ((zy3) view).c;
                if (yy3Var.I == null) {
                    yy3Var.D(null);
                }
            }
        }
    }

    @Override
    public final int L() {
        if (this.b.getMeasuredHeight() <= 0) {
            return am.q.y;
        }
        return (int) (this.b.getMeasuredHeight() - this.l1.getY());
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        View[] viewPages;
        int i3 = ru7.z0;
        int i4 = ru7.D0;
        if (i == i3 || i == i4) {
            for (View view : this.l1.getViewPages()) {
                if (view instanceof zy3) {
                    zy3 zy3Var = (zy3) view;
                    if (i == i4 || ((zy3Var.a == 0 && ((Integer) objArr[0]).intValue() == 5) || (zy3Var.a == 1 && ((Integer) objArr[0]).intValue() == 0))) {
                        yy3 yy3Var = zy3Var.c;
                        if (yy3Var.I == null) {
                            yy3Var.D(null);
                        }
                    }
                }
            }
        }
    }

    @Override
    public final void dismiss() {
        ru7.f(this.a).n(this, ru7.z0);
        ru7.f(this.a).n(this, ru7.D0);
        B0();
        super.dismiss();
        boolean z = lf4.j;
    }

    @Override
    public final void l0() {
        int w0;
        super.l0();
        try {
            if (this.E0 < 0 && this.F0 == this.r1 && (w0 = jwb.w0(jwb.h5, this.H0)) != this.F0) {
                this.F0 = w0;
                this.r1 = w0;
                t0(w0);
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    public boolean y0(Integer num) {
        return true;
    }

    public boolean z0(Integer num) {
        if (num.intValue() != 6) {
            return true;
        }
        return false;
    }
}
