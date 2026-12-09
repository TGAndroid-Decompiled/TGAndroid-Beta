package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public class mz3 extends vy0 implements zu7 {
    public static int y1 = 1;
    public String h1;
    public int i1;
    public final jy3 j1;
    public final ky3 k1;
    public final ts1 l1;
    public final lz3 m1;
    public float n1;
    public final boolean o1;
    public final boolean p1;
    public boolean q1;
    public int r1;
    public sx4 s1;
    public float t1;
    public clc u1;
    public i51 v1;
    public hlc w1;
    public final ArrayList x1;

    public mz3(iwb iwbVar, Context context, boolean z, boolean z2) {
        super(1, iwbVar, context, true);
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
        H(nwb.w0(nwb.h5, iwbVar));
        this.r1 = this.F0;
        this.w = true;
        v0(false);
        this.b = new my3(this, context);
        ts1 ts1Var = new ts1((byte) 2, context, this);
        this.l1 = ts1Var;
        if (z) {
            i = 0;
        } else {
            i = y1;
        }
        ts1Var.b = i;
        ts1Var.setAdapter(new ly3(this, z, context));
        this.b.addView(ts1Var, k1f.e(-1, -1, 87));
        new h36(this.b, false, new iy3(this, (byte) 0));
        if (!z) {
            lz3 lz3Var = new lz3(context);
            this.m1 = lz3Var;
            lz3Var.H = new iy3(this, (byte) 1);
            lz3Var.G = ts1Var.b;
            lz3Var.invalidate();
            this.b.addView(lz3Var, k1f.e(-1, -2, 87));
        }
        dv7.f(this.a).b(this, dv7.z0);
        dv7.f(this.a).b(this, dv7.D0);
        boolean z3 = mf4.j;
        if (!z) {
            dy6.d0(this.a).D(5);
            dy6.d0(this.a).y();
            dy6.d0(this.a).Y0(true, true, false, 0);
        }
        dy6.d0(this.a).D(0);
        dy6.d0(this.a).Y0(false, true, false, 0);
        dy6.d0(this.a).Y0(false, true, false, 2);
        dy6.d0(this.a).Y0(false, true, false, 7);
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
        fz3 fz3Var;
        this.d = false;
        this.c.animate().translationY(0.0f).setDuration(250L).setInterpolator(kb.w).start();
        for (View view : this.l1.getViewPages()) {
            if (view instanceof bz3) {
                fz3 fz3Var2 = ((bz3) view).f;
                if (fz3Var2 != null) {
                    bm.w1(fz3Var2.e);
                }
            } else if ((view instanceof vy3) && (fz3Var = ((vy3) view).d) != null) {
                bm.w1(fz3Var.e);
            }
        }
    }

    public final void C0(int i) {
        if (y0(Integer.valueOf(i))) {
            if ((i != 1 || A0(new v23(this, i, (byte) 5))) && ((Boolean) this.w1.a(Integer.valueOf(i))).booleanValue()) {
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
            kz3 kz3Var = (kz3) obj;
            boolean z0 = kz3Var.f.z0(6);
            ArrayList arrayList2 = kz3Var.c;
            int size2 = arrayList2.size();
            int i2 = -1;
            int i3 = 0;
            while (true) {
                z = true;
                if (i3 >= arrayList2.size()) {
                    break;
                }
                byte b = ((gz3) arrayList2.get(i3)).a;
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
                    arrayList2.add(size2, new hz3(kz3Var, 6, 2131231193, kh6.M0(2131744030, null)));
                } else {
                    arrayList2.remove(i2);
                }
                kz3Var.requestLayout();
                kz3Var.invalidate();
            }
        }
    }

    public final void E0(hlc hlcVar) {
        View[] viewPages;
        this.w1 = hlcVar;
        for (View view : this.l1.getViewPages()) {
            if (view instanceof bz3) {
                az3 az3Var = ((bz3) view).c;
                if (az3Var.I == null) {
                    az3Var.D(null);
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
        int i3 = dv7.z0;
        int i4 = dv7.D0;
        if (i == i3 || i == i4) {
            for (View view : this.l1.getViewPages()) {
                if (view instanceof bz3) {
                    bz3 bz3Var = (bz3) view;
                    if (i == i4 || ((bz3Var.a == 0 && ((Integer) objArr[0]).intValue() == 5) || (bz3Var.a == 1 && ((Integer) objArr[0]).intValue() == 0))) {
                        az3 az3Var = bz3Var.c;
                        if (az3Var.I == null) {
                            az3Var.D(null);
                        }
                    }
                }
            }
        }
    }

    @Override
    public final void dismiss() {
        dv7.f(this.a).n(this, dv7.z0);
        dv7.f(this.a).n(this, dv7.D0);
        B0();
        super.dismiss();
        boolean z = mf4.j;
    }

    @Override
    public final void l0() {
        int w0;
        super.l0();
        try {
            if (this.E0 < 0 && this.F0 == this.r1 && (w0 = nwb.w0(nwb.h5, this.H0)) != this.F0) {
                this.F0 = w0;
                this.r1 = w0;
                t0(w0);
            }
        } catch (Exception e) {
            mf4.g(e, true);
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
