package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public class v24 extends jz0 implements r18 {
    public static int B1 = 1;
    public final ArrayList A1;
    public String k1;
    public int l1;
    public final s14 m1;
    public final t14 n1;
    public final jt1 o1;
    public final u24 p1;
    public float q1;
    public final boolean r1;
    public final boolean s1;
    public boolean t1;
    public int u1;
    public k25 v1;
    public float w1;
    public uvc x1;
    public z51 y1;
    public zvc z1;

    public v24(f6c f6cVar, Context context, boolean z, boolean z2) {
        super(1, f6cVar, context, true);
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
        E(j6c.u0(j6c.b5, f6cVar));
        this.u1 = this.I0;
        this.w = true;
        u0(false);
        this.b = new v14(this, context);
        jt1 jt1Var = new jt1((byte) 2, context, this);
        this.o1 = jt1Var;
        if (z) {
            i = 0;
        } else {
            i = B1;
        }
        jt1Var.b = i;
        jt1Var.setAdapter(new u14(this, z, context));
        this.b.addView(jt1Var, zdf.e(-1, -1, 87));
        new k96(this.b, false, new r14(this, (byte) 0));
        if (!z) {
            u24 u24Var = new u24(context);
            this.p1 = u24Var;
            u24Var.K = new r14(this, (byte) 1);
            u24Var.J = jt1Var.b;
            u24Var.invalidate();
            this.b.addView(u24Var, zdf.e(-1, -2, 87));
        }
        v18.f(this.a).b(this, v18.z0);
        v18.f(this.a).b(this, v18.D0);
        boolean z3 = pj4.j;
        if (!z) {
            l47.d0(this.a).D(5);
            l47.d0(this.a).y();
            l47.d0(this.a).Y0(true, true, false, 0);
        }
        l47.d0(this.a).D(0);
        l47.d0(this.a).Y0(false, true, false, 0);
        l47.d0(this.a).Y0(false, true, false, 2);
        l47.d0(this.a).Y0(false, true, false, 7);
    }

    public boolean A0(Runnable runnable) {
        return true;
    }

    public final void B0() {
        View[] viewPages;
        o24 o24Var;
        this.d = false;
        this.c.animate().translationY(0.0f).setDuration(250L).setInterpolator(kb.w).start();
        for (View view : this.o1.getViewPages()) {
            if (view instanceof k24) {
                o24 o24Var2 = ((k24) view).f;
                if (o24Var2 != null) {
                    cm.w1(o24Var2.e);
                }
            } else if ((view instanceof e24) && (o24Var = ((e24) view).d) != null) {
                cm.w1(o24Var.e);
            }
        }
    }

    public final void C0(int i) {
        if (x0(Integer.valueOf(i))) {
            if ((i != 1 || A0(new k43(this, i, (byte) 5))) && ((Boolean) this.z1.a(Integer.valueOf(i))).booleanValue()) {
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
            t24 t24Var = (t24) obj;
            boolean y0 = t24Var.f.y0(6);
            ArrayList arrayList2 = t24Var.c;
            int size2 = arrayList2.size();
            int i2 = -1;
            int i3 = 0;
            while (true) {
                z = true;
                if (i3 >= arrayList2.size()) {
                    break;
                }
                byte b = ((p24) arrayList2.get(i3)).a;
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
            if (y0 != z) {
                if (y0) {
                    arrayList2.add(size2, new q24(t24Var, 6, 2131231195, on6.M0(2131743964, null)));
                } else {
                    arrayList2.remove(i2);
                }
                t24Var.requestLayout();
                t24Var.invalidate();
            }
        }
    }

    public final void E0(zvc zvcVar) {
        View[] viewPages;
        this.z1 = zvcVar;
        for (View view : this.o1.getViewPages()) {
            if (view instanceof k24) {
                j24 j24Var = ((k24) view).c;
                if (j24Var.L == null) {
                    j24Var.D(null);
                }
            }
        }
    }

    @Override
    public final int J() {
        if (this.b.getMeasuredHeight() <= 0) {
            return cm.q.y;
        }
        return (int) (this.b.getMeasuredHeight() - this.o1.getY());
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        View[] viewPages;
        int i3 = v18.z0;
        int i4 = v18.D0;
        if (i == i3 || i == i4) {
            for (View view : this.o1.getViewPages()) {
                if (view instanceof k24) {
                    k24 k24Var = (k24) view;
                    if (i == i4 || ((k24Var.a == 0 && ((Integer) objArr[0]).intValue() == 5) || (k24Var.a == 1 && ((Integer) objArr[0]).intValue() == 0))) {
                        j24 j24Var = k24Var.c;
                        if (j24Var.L == null) {
                            j24Var.D(null);
                        }
                    }
                }
            }
        }
    }

    @Override
    public final void dismiss() {
        v18.f(this.a).n(this, v18.z0);
        v18.f(this.a).n(this, v18.D0);
        B0();
        super.dismiss();
        boolean z = pj4.j;
    }

    @Override
    public final void k0() {
        int u0;
        super.k0();
        try {
            if (this.H0 < 0 && this.I0 == this.u1 && (u0 = j6c.u0(j6c.b5, this.K0)) != this.I0) {
                this.I0 = u0;
                this.u1 = u0;
                s0(u0);
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    public boolean x0(Integer num) {
        return true;
    }

    public boolean y0(Integer num) {
        if (num.intValue() != 6) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean z() {
        if (this.o1.getTranslationY() >= ((int) this.q1)) {
            return true;
        }
        return false;
    }
}
