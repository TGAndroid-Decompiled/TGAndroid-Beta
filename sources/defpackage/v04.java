package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public class v04 extends dz0 implements uv7 {
    public static int B1 = 1;
    public final ArrayList A1;
    public String k1;
    public int l1;
    public final tz3 m1;
    public final uz3 n1;
    public final ms1 o1;
    public final u04 p1;
    public float q1;
    public final boolean r1;
    public final boolean s1;
    public boolean t1;
    public int u1;
    public iz4 v1;
    public float w1;
    public z7f x1;
    public q51 y1;
    public e8f z1;

    public v04(wie wieVar, Context context, boolean z, boolean z2) {
        super(1, wieVar, context, true);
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
        E(aje.u0(aje.b5, wieVar));
        this.u1 = this.I0;
        this.w = true;
        w0(false);
        this.b = new wz3(this, context);
        ms1 ms1Var = new ms1((byte) 2, context, this);
        this.o1 = ms1Var;
        if (z) {
            i = 0;
        } else {
            i = B1;
        }
        ms1Var.b = i;
        ms1Var.setAdapter(new vz3(this, z, context));
        this.b.addView(ms1Var, nqh.e(-1, -1, 87));
        new n46(this.b, false, new sz3(this, (byte) 0));
        if (!z) {
            u04 u04Var = new u04(context);
            this.p1 = u04Var;
            u04Var.K = new sz3(this, (byte) 1);
            u04Var.J = ms1Var.b;
            u04Var.invalidate();
            this.b.addView(u04Var, nqh.e(-1, -2, 87));
        }
        yv7.f(this.a).b(this, yv7.z0);
        yv7.f(this.a).b(this, yv7.D0);
        boolean z3 = tg4.j;
        if (!z) {
            sy6.e0(this.a).E(5);
            sy6.e0(this.a).z();
            sy6.e0(this.a).Z0(true, true, false, 0);
        }
        sy6.e0(this.a).E(0);
        sy6.e0(this.a).Z0(false, true, false, 0);
        sy6.e0(this.a).Z0(false, true, false, 2);
        sy6.e0(this.a).Z0(false, true, false, 7);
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
        o04 o04Var;
        this.d = false;
        this.c.animate().translationY(0.0f).setDuration(250L).setInterpolator(ib.w).start();
        for (View view : this.o1.getViewPages()) {
            if (view instanceof k04) {
                o04 o04Var2 = ((k04) view).f;
                if (o04Var2 != null) {
                    nm.x1(o04Var2.e);
                }
            } else if ((view instanceof e04) && (o04Var = ((e04) view).d) != null) {
                nm.x1(o04Var.e);
            }
        }
    }

    public final void D0(int i) {
        if (z0(Integer.valueOf(i))) {
            if ((i != 1 || B0(new k23(this, i, (byte) 5))) && ((Boolean) this.z1.a(Integer.valueOf(i))).booleanValue()) {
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
            t04 t04Var = (t04) obj;
            boolean A0 = t04Var.f.A0(6);
            ArrayList arrayList2 = t04Var.c;
            int size2 = arrayList2.size();
            int i2 = -1;
            int i3 = 0;
            while (true) {
                z = true;
                if (i3 >= arrayList2.size()) {
                    break;
                }
                byte b = ((p04) arrayList2.get(i3)).a;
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
                    arrayList2.add(size2, new q04(t04Var, 6, 2131231196, ki6.M0(2131743893, null)));
                } else {
                    arrayList2.remove(i2);
                }
                t04Var.requestLayout();
                t04Var.invalidate();
            }
        }
    }

    public final void F0(e8f e8fVar) {
        View[] viewPages;
        this.z1 = e8fVar;
        for (View view : this.o1.getViewPages()) {
            if (view instanceof k04) {
                j04 j04Var = ((k04) view).c;
                if (j04Var.L == null) {
                    j04Var.D(null);
                }
            }
        }
    }

    @Override
    public final int L() {
        if (this.b.getMeasuredHeight() <= 0) {
            return nm.q.y;
        }
        return (int) (this.b.getMeasuredHeight() - this.o1.getY());
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        View[] viewPages;
        int i3 = yv7.z0;
        int i4 = yv7.D0;
        if (i == i3 || i == i4) {
            for (View view : this.o1.getViewPages()) {
                if (view instanceof k04) {
                    k04 k04Var = (k04) view;
                    if (i == i4 || ((k04Var.a == 0 && ((Integer) objArr[0]).intValue() == 5) || (k04Var.a == 1 && ((Integer) objArr[0]).intValue() == 0))) {
                        j04 j04Var = k04Var.c;
                        if (j04Var.L == null) {
                            j04Var.D(null);
                        }
                    }
                }
            }
        }
    }

    @Override
    public final void dismiss() {
        yv7.f(this.a).n(this, yv7.z0);
        yv7.f(this.a).n(this, yv7.D0);
        C0();
        super.dismiss();
        boolean z = tg4.j;
    }

    @Override
    public final void m0() {
        int u0;
        super.m0();
        try {
            if (this.H0 < 0 && this.I0 == this.u1 && (u0 = aje.u0(aje.b5, this.K0)) != this.I0) {
                this.I0 = u0;
                this.u1 = u0;
                u0(u0);
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override
    public final boolean z() {
        if (this.o1.getTranslationY() >= ((int) this.q1)) {
            return true;
        }
        return false;
    }

    public boolean z0(Integer num) {
        return true;
    }
}
