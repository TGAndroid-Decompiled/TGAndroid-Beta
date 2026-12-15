package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public class a04 extends vy0 implements nv7 {
    public static int y1 = 1;
    public String h1;
    public int i1;
    public final xy3 j1;
    public final yy3 k1;
    public final rs1 l1;
    public final zz3 m1;
    public float n1;
    public final boolean o1;
    public final boolean p1;
    public boolean q1;
    public int r1;
    public gy4 s1;
    public float t1;
    public tmc u1;
    public i51 v1;
    public ymc w1;
    public final ArrayList x1;

    public a04(yxb yxbVar, Context context, boolean z, boolean z2) {
        super(1, yxbVar, context, true);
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
        H(cyb.u0(cyb.b5, yxbVar));
        this.r1 = this.F0;
        this.w = true;
        v0(false);
        this.b = new az3(this, context);
        rs1 rs1Var = new rs1((byte) 2, context, this);
        this.l1 = rs1Var;
        if (z) {
            i = 0;
        } else {
            i = y1;
        }
        rs1Var.b = i;
        rs1Var.setAdapter(new zy3(this, z, context));
        this.b.addView(rs1Var, h3f.e(-1, -1, 87));
        new d46(this.b, false, new wy3(this, (byte) 0));
        if (!z) {
            zz3 zz3Var = new zz3(context);
            this.m1 = zz3Var;
            zz3Var.H = new wy3(this, (byte) 1);
            zz3Var.G = rs1Var.b;
            zz3Var.invalidate();
            this.b.addView(zz3Var, h3f.e(-1, -2, 87));
        }
        rv7.f(this.a).b(this, rv7.z0);
        rv7.f(this.a).b(this, rv7.D0);
        boolean z3 = bg4.j;
        if (!z) {
            py6.d0(this.a).D(5);
            py6.d0(this.a).y();
            py6.d0(this.a).Y0(true, true, false, 0);
        }
        py6.d0(this.a).D(0);
        py6.d0(this.a).Y0(false, true, false, 0);
        py6.d0(this.a).Y0(false, true, false, 2);
        py6.d0(this.a).Y0(false, true, false, 7);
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
        tz3 tz3Var;
        this.d = false;
        this.c.animate().translationY(0.0f).setDuration(250L).setInterpolator(kb.w).start();
        for (View view : this.l1.getViewPages()) {
            if (view instanceof pz3) {
                tz3 tz3Var2 = ((pz3) view).f;
                if (tz3Var2 != null) {
                    bm.w1(tz3Var2.e);
                }
            } else if ((view instanceof jz3) && (tz3Var = ((jz3) view).d) != null) {
                bm.w1(tz3Var.e);
            }
        }
    }

    public final void C0(int i) {
        if (y0(Integer.valueOf(i))) {
            if ((i != 1 || A0(new f33(this, i, (byte) 5))) && ((Boolean) this.w1.a(Integer.valueOf(i))).booleanValue()) {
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
            yz3 yz3Var = (yz3) obj;
            boolean z0 = yz3Var.f.z0(6);
            ArrayList arrayList2 = yz3Var.c;
            int size2 = arrayList2.size();
            int i2 = -1;
            int i3 = 0;
            while (true) {
                z = true;
                if (i3 >= arrayList2.size()) {
                    break;
                }
                byte b = ((uz3) arrayList2.get(i3)).a;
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
                    arrayList2.add(size2, new vz3(yz3Var, 6, 2131231193, hi6.M0(2131744000, null)));
                } else {
                    arrayList2.remove(i2);
                }
                yz3Var.requestLayout();
                yz3Var.invalidate();
            }
        }
    }

    public final void E0(ymc ymcVar) {
        View[] viewPages;
        this.w1 = ymcVar;
        for (View view : this.l1.getViewPages()) {
            if (view instanceof pz3) {
                oz3 oz3Var = ((pz3) view).c;
                if (oz3Var.I == null) {
                    oz3Var.D(null);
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
        int i3 = rv7.z0;
        int i4 = rv7.D0;
        if (i == i3 || i == i4) {
            for (View view : this.l1.getViewPages()) {
                if (view instanceof pz3) {
                    pz3 pz3Var = (pz3) view;
                    if (i == i4 || ((pz3Var.a == 0 && ((Integer) objArr[0]).intValue() == 5) || (pz3Var.a == 1 && ((Integer) objArr[0]).intValue() == 0))) {
                        oz3 oz3Var = pz3Var.c;
                        if (oz3Var.I == null) {
                            oz3Var.D(null);
                        }
                    }
                }
            }
        }
    }

    @Override
    public final void dismiss() {
        rv7.f(this.a).n(this, rv7.z0);
        rv7.f(this.a).n(this, rv7.D0);
        B0();
        super.dismiss();
        boolean z = bg4.j;
    }

    @Override
    public final void l0() {
        int u0;
        super.l0();
        try {
            if (this.E0 < 0 && this.F0 == this.r1 && (u0 = cyb.u0(cyb.b5, this.H0)) != this.F0) {
                this.F0 = u0;
                this.r1 = u0;
                t0(u0);
            }
        } catch (Exception e) {
            bg4.g(e, true);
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
