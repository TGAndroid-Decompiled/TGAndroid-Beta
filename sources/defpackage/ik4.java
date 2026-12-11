package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
public final class ik4 extends xe9 {
    public final Context c;
    public final kk4 d;

    public ik4(kk4 kk4Var, Context context) {
        this.d = kk4Var;
        this.c = context;
    }

    @Override
    public final boolean D(zf9 zf9Var) {
        return false;
    }

    @Override
    public final int b() {
        kk4 kk4Var = this.d;
        ArrayList arrayList = kk4Var.f;
        if (arrayList.isEmpty()) {
            return 0;
        }
        return ((int) Math.ceil(arrayList.size() / kk4Var.s)) + (!kk4Var.O ? 1 : 0);
    }

    @Override
    public final int d(int i) {
        kk4 kk4Var = this.d;
        if (i < ((int) Math.ceil(kk4Var.f.size() / kk4Var.s))) {
            return 0;
        }
        return 1;
    }

    @Override
    public final void t(zf9 zf9Var, int i) {
        boolean z;
        boolean z2;
        kk4 kk4Var = this.d;
        ck4 ck4Var = kk4Var.T;
        ArrayList arrayList = kk4Var.f;
        int i2 = zf9Var.f;
        View view = zf9Var.a;
        boolean z3 = true;
        if (i2 == 0) {
            ira iraVar = (ira) view;
            iraVar.setItemsCount(kk4Var.s);
            if (i == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            iraVar.setIsFirst(z2);
            int i3 = 0;
            while (true) {
                byte b = kk4Var.s;
                if (i3 < b) {
                    int i4 = (b * i) + i3;
                    if (i4 < arrayList.size()) {
                        ca7 ca7Var = (ca7) arrayList.get(i4);
                        iraVar.c(i3, arrayList.indexOf(ca7Var), ca7Var);
                        if (kk4Var.p0.U()) {
                            int f1 = ca7Var.f1();
                            ck4Var.a = ca7.B0(ca7Var.k);
                            ck4Var.b = f1;
                            iraVar.b(i3, kk4Var.p0.e(ck4Var), true);
                        } else {
                            iraVar.b(i3, false, true);
                        }
                    } else {
                        iraVar.c(i3, i4, null);
                    }
                    i3++;
                } else {
                    iraVar.requestLayout();
                    return;
                }
            }
        } else if (i2 == 3) {
            xh3 xh3Var = (xh3) view;
            if (i != b() - 1) {
                z = true;
            } else {
                z = false;
            }
            xh3Var.s2 = z;
            ca7 ca7Var2 = (ca7) arrayList.get(i);
            if (xh3Var.getMessage() == null || xh3Var.getMessage().f1() != ca7Var2.f1()) {
                z3 = false;
            }
            xh3Var.O = kk4Var.q0;
            xh3Var.d0(ca7.B0(ca7Var2.k), ca7Var2, ca7Var2.k.date, false, false);
            if (kk4Var.p0.U()) {
                int f12 = ca7Var2.f1();
                ck4Var.a = ca7.B0(ca7Var2.k);
                ck4Var.b = f12;
                xh3Var.c0(kk4Var.p0.e(ck4Var), z3);
                return;
            }
            xh3Var.c0(false, z3);
        } else if (i2 == 1) {
            byte b2 = kk4Var.s;
            ((ao4) view).w = b2 - ((((int) Math.ceil(arrayList.size() / kk4Var.s)) * b2) - arrayList.size());
        }
    }

    @Override
    public final zf9 x(ViewGroup viewGroup, int i) {
        xj4 xj4Var;
        Context context = this.c;
        if (i != 0) {
            if (i != 2) {
                xj4Var = new xj4((byte) 1, context, this);
                xj4Var.setIsSingleCell(true);
                xj4Var.setViewType(2);
            } else {
                ?? ab5Var = new ab5(context, null);
                ab5Var.setBackgroundColor(jwb.x0(null, jwb.e7, false) & (-218103809));
                xj4Var = ab5Var;
            }
        } else {
            ?? frameLayout = new FrameLayout(context);
            Paint paint = new Paint();
            frameLayout.n = paint;
            frameLayout.s = djc.t0;
            frameLayout.r = true;
            paint.setColor(jwb.x0(null, jwb.Ai, false));
            frameLayout.b = new ca7[6];
            frameLayout.a = new fra[6];
            frameLayout.c = new int[6];
            for (int i2 = 0; i2 < 6; i2++) {
                frameLayout.a[i2] = new fra(frameLayout, context);
                frameLayout.addView(frameLayout.a[i2]);
                frameLayout.a[i2].setVisibility(4);
                frameLayout.a[i2].setTag(Integer.valueOf(i2));
                frameLayout.a[i2].setOnClickListener(new opa(frameLayout, (byte) 2));
                frameLayout.a[i2].setOnLongClickListener(new xt(frameLayout, (byte) 17));
            }
            frameLayout.setDelegate(new w64(this, (byte) 2));
            xj4Var = frameLayout;
        }
        return xz6.h(xj4Var, xj4Var, -1, -2);
    }
}
