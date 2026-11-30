package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public class ix3 extends nx0 implements ap7 {
    public static int C1 = 1;
    public hfc A1;
    public final ArrayList B1;
    public String l1;
    public int m1;
    public final ew3 n1;
    public final fw3 o1;
    public final kr1 p1;
    public final hx3 q1;
    public float r1;
    public final boolean s1;
    public final boolean t1;
    public boolean u1;
    public int v1;
    public vu4 w1;
    public float x1;
    public cfc y1;
    public a41 z1;

    public ix3(kqb kqbVar, Context context, boolean z, boolean z2) {
        super(1, kqbVar, context, true);
        int i;
        this.l1 = null;
        this.m1 = -1;
        this.n1 = new TLRPC.Document();
        this.o1 = new TLRPC.Document();
        this.r1 = -1.0f;
        this.B1 = new ArrayList();
        this.s1 = z;
        this.t1 = z2;
        this.G = true;
        K(pqb.v0(pqb.h5, kqbVar));
        this.v1 = this.H0;
        this.x = true;
        A0(false);
        this.b = new hw3(this, context);
        kr1 kr1Var = new kr1((byte) 2, context, this);
        this.p1 = kr1Var;
        if (z) {
            i = 0;
        } else {
            i = C1;
        }
        kr1Var.b = i;
        kr1Var.setAdapter(new gw3(this, z, context));
        this.b.addView(kr1Var, que.e(-1, -1, 87));
        new sy5(this.b, false, new dw3(this, (byte) 0));
        if (!z) {
            hx3 hx3Var = new hx3(context);
            this.q1 = hx3Var;
            hx3Var.H = new dw3(this, (byte) 1);
            hx3Var.G = kr1Var.b;
            hx3Var.invalidate();
            this.b.addView(hx3Var, que.e(-1, -2, 87));
        }
        ep7.f(this.a).b(this, ep7.x0);
        ep7.f(this.a).b(this, ep7.B0);
        boolean z3 = yc4.j;
        if (!z) {
            ot6.d0(this.a).D(5);
            ot6.d0(this.a).y();
            ot6.d0(this.a).Y0(true, true, false, 0);
        }
        ot6.d0(this.a).D(0);
        ot6.d0(this.a).Y0(false, true, false, 0);
        ot6.d0(this.a).Y0(false, true, false, 2);
        ot6.d0(this.a).Y0(false, true, false, 7);
    }

    @Override
    public final boolean D() {
        if (this.p1.getTranslationY() >= ((int) this.r1)) {
            return true;
        }
        return false;
    }

    public boolean E0(Integer num) {
        return true;
    }

    public boolean F0(Integer num) {
        if (num.intValue() != 6) {
            return true;
        }
        return false;
    }

    public boolean G0(Runnable runnable) {
        return true;
    }

    public final void H0() {
        View[] viewPages;
        bx3 bx3Var;
        this.d = false;
        this.c.animate().translationY(0.0f).setDuration(250L).setInterpolator(gb.w).start();
        for (View view : this.p1.getViewPages()) {
            if (view instanceof xw3) {
                bx3 bx3Var2 = ((xw3) view).f;
                if (bx3Var2 != null) {
                    gl.u1(bx3Var2.e);
                }
            } else if ((view instanceof qw3) && (bx3Var = ((qw3) view).d) != null) {
                gl.u1(bx3Var.e);
            }
        }
    }

    public final void I0(int i) {
        if (E0(Integer.valueOf(i))) {
            if ((i != 1 || G0(new rl3(this, i, (byte) 3))) && ((Boolean) this.A1.a(Integer.valueOf(i))).booleanValue()) {
                dismiss();
            }
        }
    }

    public final void J0() {
        boolean z;
        ArrayList arrayList = this.B1;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            gx3 gx3Var = (gx3) obj;
            boolean F0 = gx3Var.f.F0(6);
            ArrayList arrayList2 = gx3Var.c;
            int size2 = arrayList2.size();
            int i2 = -1;
            int i3 = 0;
            while (true) {
                z = true;
                if (i3 >= arrayList2.size()) {
                    break;
                }
                byte b = ((cx3) arrayList2.get(i3)).a;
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
            if (F0 != z) {
                if (F0) {
                    arrayList2.add(size2, new dx3(gx3Var, 6, 2131231193, sc6.M0(2131744089, null)));
                } else {
                    arrayList2.remove(i2);
                }
                gx3Var.requestLayout();
                gx3Var.invalidate();
            }
        }
    }

    public final void K0(hfc hfcVar) {
        View[] viewPages;
        this.A1 = hfcVar;
        for (View view : this.p1.getViewPages()) {
            if (view instanceof xw3) {
                ww3 ww3Var = ((xw3) view).c;
                if (ww3Var.I == null) {
                    ww3Var.D(null);
                }
            }
        }
    }

    @Override
    public final int P() {
        if (this.b.getMeasuredHeight() <= 0) {
            return gl.q.y;
        }
        return (int) (this.b.getMeasuredHeight() - this.p1.getY());
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        View[] viewPages;
        int i3 = ep7.x0;
        int i4 = ep7.B0;
        if (i == i3 || i == i4) {
            for (View view : this.p1.getViewPages()) {
                if (view instanceof xw3) {
                    xw3 xw3Var = (xw3) view;
                    if (i == i4 || ((xw3Var.a == 0 && ((Integer) objArr[0]).intValue() == 5) || (xw3Var.a == 1 && ((Integer) objArr[0]).intValue() == 0))) {
                        ww3 ww3Var = xw3Var.c;
                        if (ww3Var.I == null) {
                            ww3Var.D(null);
                        }
                    }
                }
            }
        }
    }

    @Override
    public final void dismiss() {
        ep7.f(this.a).n(this, ep7.x0);
        ep7.f(this.a).n(this, ep7.B0);
        H0();
        super.dismiss();
        boolean z = yc4.j;
    }

    @Override
    public final void p0() {
        int v0;
        super.p0();
        try {
            if (this.G0 < 0 && this.H0 == this.v1 && (v0 = pqb.v0(pqb.h5, this.J0)) != this.H0) {
                this.H0 = v0;
                this.v1 = v0;
                y0(v0);
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }
}
