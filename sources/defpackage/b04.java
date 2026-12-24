package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public class b04 extends ry0 implements tw7 {
    public static int y1 = 1;
    public String h1;
    public int i1;
    public final yy3 j1;
    public final zy3 k1;
    public final ks1 l1;
    public final a04 m1;
    public float n1;
    public final boolean o1;
    public final boolean p1;
    public boolean q1;
    public int r1;
    public ny4 s1;
    public float t1;
    public ypc u1;
    public f51 v1;
    public dqc w1;
    public final ArrayList x1;

    public b04(k0c k0cVar, Context context, boolean z, boolean z2) {
        super(1, k0cVar, context, true);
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
        G(p0c.u0(p0c.b5, k0cVar));
        this.r1 = this.F0;
        this.w = true;
        w0(false);
        this.b = new bz3(this, context);
        ks1 ks1Var = new ks1((byte) 2, context, this);
        this.l1 = ks1Var;
        if (z) {
            i = 0;
        } else {
            i = y1;
        }
        ks1Var.b = i;
        ks1Var.setAdapter(new az3(this, z, context));
        this.b.addView(ks1Var, n6f.e(-1, -1, 87));
        new r46(this.b, false, new xy3(this, (byte) 0));
        if (!z) {
            a04 a04Var = new a04(context);
            this.m1 = a04Var;
            a04Var.H = new xy3(this, (byte) 1);
            a04Var.G = ks1Var.b;
            a04Var.invalidate();
            this.b.addView(a04Var, n6f.e(-1, -2, 87));
        }
        xw7.f(this.a).b(this, xw7.z0);
        xw7.f(this.a).b(this, xw7.D0);
        boolean z3 = zf4.j;
        if (!z) {
            uz6.e0(this.a).E(5);
            uz6.e0(this.a).z();
            uz6.e0(this.a).Z0(true, true, false, 0);
        }
        uz6.e0(this.a).E(0);
        uz6.e0(this.a).Z0(false, true, false, 0);
        uz6.e0(this.a).Z0(false, true, false, 2);
        uz6.e0(this.a).Z0(false, true, false, 7);
    }

    @Override
    public final boolean A() {
        if (this.l1.getTranslationY() >= ((int) this.n1)) {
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
        uz3 uz3Var;
        this.d = false;
        this.c.animate().translationY(0.0f).setDuration(250L).setInterpolator(kb.w).start();
        for (View view : this.l1.getViewPages()) {
            if (view instanceof qz3) {
                uz3 uz3Var2 = ((qz3) view).f;
                if (uz3Var2 != null) {
                    bm.x1(uz3Var2.e);
                }
            } else if ((view instanceof jz3) && (uz3Var = ((jz3) view).d) != null) {
                bm.x1(uz3Var.e);
            }
        }
    }

    public final void D0(int i) {
        if (z0(Integer.valueOf(i))) {
            if ((i != 1 || B0(new d33(this, i, (byte) 5))) && ((Boolean) this.w1.a(Integer.valueOf(i))).booleanValue()) {
                dismiss();
            }
        }
    }

    public final void E0() {
        boolean z;
        ArrayList arrayList = this.x1;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            zz3 zz3Var = (zz3) obj;
            boolean A0 = zz3Var.f.A0(6);
            ArrayList arrayList2 = zz3Var.c;
            int size2 = arrayList2.size();
            int i2 = -1;
            int i3 = 0;
            while (true) {
                z = true;
                if (i3 >= arrayList2.size()) {
                    break;
                }
                byte b = ((vz3) arrayList2.get(i3)).a;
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
                    arrayList2.add(size2, new wz3(zz3Var, 6, 2131231195, wi6.M0(2131743921, null)));
                } else {
                    arrayList2.remove(i2);
                }
                zz3Var.requestLayout();
                zz3Var.invalidate();
            }
        }
    }

    public final void F0(dqc dqcVar) {
        View[] viewPages;
        this.w1 = dqcVar;
        for (View view : this.l1.getViewPages()) {
            if (view instanceof qz3) {
                pz3 pz3Var = ((qz3) view).c;
                if (pz3Var.I == null) {
                    pz3Var.D(null);
                }
            }
        }
    }

    @Override
    public final int L() {
        if (this.b.getMeasuredHeight() <= 0) {
            return bm.q.y;
        }
        return (int) (this.b.getMeasuredHeight() - this.l1.getY());
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        View[] viewPages;
        int i3 = xw7.z0;
        int i4 = xw7.D0;
        if (i == i3 || i == i4) {
            for (View view : this.l1.getViewPages()) {
                if (view instanceof qz3) {
                    qz3 qz3Var = (qz3) view;
                    if (i == i4 || ((qz3Var.a == 0 && ((Integer) objArr[0]).intValue() == 5) || (qz3Var.a == 1 && ((Integer) objArr[0]).intValue() == 0))) {
                        pz3 pz3Var = qz3Var.c;
                        if (pz3Var.I == null) {
                            pz3Var.D(null);
                        }
                    }
                }
            }
        }
    }

    @Override
    public final void dismiss() {
        xw7.f(this.a).n(this, xw7.z0);
        xw7.f(this.a).n(this, xw7.D0);
        C0();
        super.dismiss();
        boolean z = zf4.j;
    }

    @Override
    public final void l0() {
        int u0;
        super.l0();
        try {
            if (this.E0 < 0 && this.F0 == this.r1 && (u0 = p0c.u0(p0c.b5, this.H0)) != this.F0) {
                this.F0 = u0;
                this.r1 = u0;
                u0(u0);
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    public boolean z0(Integer num) {
        return true;
    }
}
