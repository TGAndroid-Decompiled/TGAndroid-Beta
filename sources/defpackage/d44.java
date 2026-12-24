package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public class d44 extends i01 implements f38 {
    public static int B1 = 1;
    public final ArrayList A1;
    public String k1;
    public int l1;
    public final a34 m1;
    public final b34 n1;
    public final gu1 o1;
    public final c44 p1;
    public float q1;
    public final boolean r1;
    public final boolean s1;
    public boolean t1;
    public int u1;
    public o35 v1;
    public float w1;
    public gyc x1;
    public z61 y1;
    public lyc z1;

    public d44(h8c h8cVar, Context context, boolean z, boolean z2) {
        super(1, h8cVar, context, true);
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
        F(l8c.u0(l8c.b5, h8cVar));
        this.u1 = this.I0;
        this.w = true;
        w0(false);
        this.b = new d34(this, context);
        gu1 gu1Var = new gu1((byte) 2, context, this);
        this.o1 = gu1Var;
        if (z) {
            i = 0;
        } else {
            i = B1;
        }
        gu1Var.b = i;
        gu1Var.setAdapter(new c34(this, z, context));
        this.b.addView(gu1Var, mgf.e(-1, -1, 87));
        new sa6(this.b, false, new z24(this, (byte) 0));
        if (!z) {
            c44 c44Var = new c44(context);
            this.p1 = c44Var;
            c44Var.K = new z24(this, (byte) 1);
            c44Var.J = gu1Var.b;
            c44Var.invalidate();
            this.b.addView(c44Var, mgf.e(-1, -2, 87));
        }
        j38.f(this.a).b(this, j38.z0);
        j38.f(this.a).b(this, j38.D0);
        boolean z3 = tk4.j;
        if (!z) {
            x57.e0(this.a).E(5);
            x57.e0(this.a).z();
            x57.e0(this.a).Z0(true, true, false, 0);
        }
        x57.e0(this.a).E(0);
        x57.e0(this.a).Z0(false, true, false, 0);
        x57.e0(this.a).Z0(false, true, false, 2);
        x57.e0(this.a).Z0(false, true, false, 7);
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
        w34 w34Var;
        this.d = false;
        this.c.animate().translationY(0.0f).setDuration(250L).setInterpolator(kb.w).start();
        for (View view : this.o1.getViewPages()) {
            if (view instanceof s34) {
                w34 w34Var2 = ((s34) view).f;
                if (w34Var2 != null) {
                    cn.x1(w34Var2.e);
                }
            } else if ((view instanceof m34) && (w34Var = ((m34) view).d) != null) {
                cn.x1(w34Var.e);
            }
        }
    }

    public final void D0(int i) {
        if (z0(Integer.valueOf(i))) {
            if ((i != 1 || B0(new n53(this, i, (byte) 5))) && ((Boolean) this.z1.a(Integer.valueOf(i))).booleanValue()) {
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
            b44 b44Var = (b44) obj;
            boolean A0 = b44Var.f.A0(6);
            ArrayList arrayList2 = b44Var.c;
            int size2 = arrayList2.size();
            int i2 = -1;
            int i3 = 0;
            while (true) {
                z = true;
                if (i3 >= arrayList2.size()) {
                    break;
                }
                byte b = ((x34) arrayList2.get(i3)).a;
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
                    arrayList2.add(size2, new y34(b44Var, 6, 2131231196, xo6.M0(2131743890, null)));
                } else {
                    arrayList2.remove(i2);
                }
                b44Var.requestLayout();
                b44Var.invalidate();
            }
        }
    }

    public final void F0(lyc lycVar) {
        View[] viewPages;
        this.z1 = lycVar;
        for (View view : this.o1.getViewPages()) {
            if (view instanceof s34) {
                r34 r34Var = ((s34) view).c;
                if (r34Var.L == null) {
                    r34Var.D(null);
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
        int i3 = j38.z0;
        int i4 = j38.D0;
        if (i == i3 || i == i4) {
            for (View view : this.o1.getViewPages()) {
                if (view instanceof s34) {
                    s34 s34Var = (s34) view;
                    if (i == i4 || ((s34Var.a == 0 && ((Integer) objArr[0]).intValue() == 5) || (s34Var.a == 1 && ((Integer) objArr[0]).intValue() == 0))) {
                        r34 r34Var = s34Var.c;
                        if (r34Var.L == null) {
                            r34Var.D(null);
                        }
                    }
                }
            }
        }
    }

    @Override
    public final void dismiss() {
        j38.f(this.a).n(this, j38.z0);
        j38.f(this.a).n(this, j38.D0);
        C0();
        super.dismiss();
        boolean z = tk4.j;
    }

    @Override
    public final void l0() {
        int u0;
        super.l0();
        try {
            if (this.H0 < 0 && this.I0 == this.u1 && (u0 = l8c.u0(l8c.b5, this.K0)) != this.I0) {
                this.I0 = u0;
                this.u1 = u0;
                t0(u0);
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    public boolean z0(Integer num) {
        return true;
    }
}
