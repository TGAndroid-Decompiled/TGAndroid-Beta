package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public class b44 extends h01 implements r28 {
    public static int B1 = 1;
    public final ArrayList A1;
    public String k1;
    public int l1;
    public final y24 m1;
    public final z24 n1;
    public final eu1 o1;
    public final a44 p1;
    public float q1;
    public final boolean r1;
    public final boolean s1;
    public boolean t1;
    public int u1;
    public m35 v1;
    public float w1;
    public ywc x1;
    public x61 y1;
    public dxc z1;

    public b44(z6c z6cVar, Context context, boolean z, boolean z2) {
        super(1, z6cVar, context, true);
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
        F(d7c.u0(d7c.b5, z6cVar));
        this.u1 = this.I0;
        this.w = true;
        w0(false);
        this.b = new b34(this, context);
        eu1 eu1Var = new eu1((byte) 2, context, this);
        this.o1 = eu1Var;
        if (z) {
            i = 0;
        } else {
            i = B1;
        }
        eu1Var.b = i;
        eu1Var.setAdapter(new a34(this, z, context));
        this.b.addView(eu1Var, eff.e(-1, -1, 87));
        new pa6(this.b, false, new x24(this, (byte) 0));
        if (!z) {
            a44 a44Var = new a44(context);
            this.p1 = a44Var;
            a44Var.K = new x24(this, (byte) 1);
            a44Var.J = eu1Var.b;
            a44Var.invalidate();
            this.b.addView(a44Var, eff.e(-1, -2, 87));
        }
        v28.f(this.a).b(this, v28.z0);
        v28.f(this.a).b(this, v28.D0);
        boolean z3 = rk4.j;
        if (!z) {
            i57.e0(this.a).E(5);
            i57.e0(this.a).z();
            i57.e0(this.a).Z0(true, true, false, 0);
        }
        i57.e0(this.a).E(0);
        i57.e0(this.a).Z0(false, true, false, 0);
        i57.e0(this.a).Z0(false, true, false, 2);
        i57.e0(this.a).Z0(false, true, false, 7);
    }

    @Override
    public final boolean A() {
        if (this.o1.getTranslationY() >= ((int) this.q1)) {
            return true;
        }
        return false;
    }

    public boolean A0(Integer num) {
        if (num.intValue() != 6) {
            return true;
        }
        return false;
    }

    public boolean B0(Runnable runnable) {
        return true;
    }

    public final void C0() {
        View[] viewPages;
        u34 u34Var;
        this.d = false;
        this.c.animate().translationY(0.0f).setDuration(250L).setInterpolator(kb.w).start();
        for (View view : this.o1.getViewPages()) {
            if (view instanceof q34) {
                u34 u34Var2 = ((q34) view).f;
                if (u34Var2 != null) {
                    cn.x1(u34Var2.e);
                }
            } else if ((view instanceof k34) && (u34Var = ((k34) view).d) != null) {
                cn.x1(u34Var.e);
            }
        }
    }

    public final void D0(int i) {
        if (z0(Integer.valueOf(i))) {
            if ((i != 1 || B0(new l53(this, i, (byte) 5))) && ((Boolean) this.z1.a(Integer.valueOf(i))).booleanValue()) {
                dismiss();
            }
        }
    }

    public final void E0() {
        boolean z;
        ArrayList arrayList = this.A1;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            z34 z34Var = (z34) obj;
            boolean A0 = z34Var.f.A0(6);
            ArrayList arrayList2 = z34Var.c;
            int size2 = arrayList2.size();
            int i2 = -1;
            int i3 = 0;
            while (true) {
                z = true;
                if (i3 >= arrayList2.size()) {
                    break;
                }
                byte b = ((v34) arrayList2.get(i3)).a;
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
            if (A0 != z) {
                if (A0) {
                    arrayList2.add(size2, new w34(z34Var, 6, 2131231196, uo6.M0(2131743893, null)));
                } else {
                    arrayList2.remove(i2);
                }
                z34Var.requestLayout();
                z34Var.invalidate();
            }
        }
    }

    public final void F0(dxc dxcVar) {
        View[] viewPages;
        this.z1 = dxcVar;
        for (View view : this.o1.getViewPages()) {
            if (view instanceof q34) {
                p34 p34Var = ((q34) view).c;
                if (p34Var.L == null) {
                    p34Var.D(null);
                }
            }
        }
    }

    @Override
    public final int L() {
        if (this.b.getMeasuredHeight() <= 0) {
            return cn.q.y;
        }
        return (int) (this.b.getMeasuredHeight() - this.o1.getY());
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        View[] viewPages;
        int i3 = v28.z0;
        int i4 = v28.D0;
        if (i == i3 || i == i4) {
            for (View view : this.o1.getViewPages()) {
                if (view instanceof q34) {
                    q34 q34Var = (q34) view;
                    if (i == i4 || ((q34Var.a == 0 && ((Integer) objArr[0]).intValue() == 5) || (q34Var.a == 1 && ((Integer) objArr[0]).intValue() == 0))) {
                        p34 p34Var = q34Var.c;
                        if (p34Var.L == null) {
                            p34Var.D(null);
                        }
                    }
                }
            }
        }
    }

    @Override
    public final void dismiss() {
        v28.f(this.a).n(this, v28.z0);
        v28.f(this.a).n(this, v28.D0);
        C0();
        super.dismiss();
        boolean z = rk4.j;
    }

    @Override
    public final void l0() {
        int u0;
        super.l0();
        try {
            if (this.H0 < 0 && this.I0 == this.u1 && (u0 = d7c.u0(d7c.b5, this.K0)) != this.I0) {
                this.I0 = u0;
                this.u1 = u0;
                t0(u0);
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    public boolean z0(Integer num) {
        return true;
    }
}
