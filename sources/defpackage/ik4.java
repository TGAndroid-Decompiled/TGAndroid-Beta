package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
public final class ik4 extends gf9 {
    public final Context c;
    public final kk4 d;

    public ik4(kk4 kk4Var, Context context) {
        this.d = kk4Var;
        this.c = context;
    }

    @Override
    public final boolean D(ig9 ig9Var) {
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
    public final void t(ig9 ig9Var, int i) {
        boolean z;
        boolean z2;
        kk4 kk4Var = this.d;
        ck4 ck4Var = kk4Var.T;
        ArrayList arrayList = kk4Var.f;
        int i2 = ig9Var.f;
        View view = ig9Var.a;
        boolean z3 = true;
        if (i2 == 0) {
            pra praVar = (pra) view;
            praVar.setItemsCount(kk4Var.s);
            if (i == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            praVar.setIsFirst(z2);
            int i3 = 0;
            while (true) {
                byte b = kk4Var.s;
                if (i3 < b) {
                    int i4 = (b * i) + i3;
                    if (i4 < arrayList.size()) {
                        pa7 pa7Var = (pa7) arrayList.get(i4);
                        praVar.c(i3, arrayList.indexOf(pa7Var), pa7Var);
                        if (kk4Var.p0.x()) {
                            int f1 = pa7Var.f1();
                            ck4Var.a = pa7.B0(pa7Var.k);
                            ck4Var.b = f1;
                            praVar.b(i3, kk4Var.p0.e(ck4Var), true);
                        } else {
                            praVar.b(i3, false, true);
                        }
                    } else {
                        praVar.c(i3, i4, null);
                    }
                    i3++;
                } else {
                    praVar.requestLayout();
                    return;
                }
            }
        } else if (i2 == 3) {
            yh3 yh3Var = (yh3) view;
            if (i != b() - 1) {
                z = true;
            } else {
                z = false;
            }
            yh3Var.s2 = z;
            pa7 pa7Var2 = (pa7) arrayList.get(i);
            if (yh3Var.getMessage() == null || yh3Var.getMessage().f1() != pa7Var2.f1()) {
                z3 = false;
            }
            yh3Var.O = kk4Var.q0;
            yh3Var.d0(pa7.B0(pa7Var2.k), pa7Var2, pa7Var2.k.date, false, false);
            if (kk4Var.p0.x()) {
                int f12 = pa7Var2.f1();
                ck4Var.a = pa7.B0(pa7Var2.k);
                ck4Var.b = f12;
                yh3Var.c0(kk4Var.p0.e(ck4Var), z3);
                return;
            }
            yh3Var.c0(false, z3);
        } else if (i2 == 1) {
            byte b2 = kk4Var.s;
            ((bo4) view).w = b2 - ((((int) Math.ceil(arrayList.size() / kk4Var.s)) * b2) - arrayList.size());
        }
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
        xj4 xj4Var;
        Context context = this.c;
        if (i != 0) {
            if (i != 2) {
                xj4Var = new xj4((byte) 1, context, this);
                xj4Var.setIsSingleCell(true);
                xj4Var.setViewType(2);
            } else {
                ?? bb5Var = new bb5(context, null);
                bb5Var.setBackgroundColor(nwb.x0(null, nwb.e7, false) & (-218103809));
                xj4Var = bb5Var;
            }
        } else {
            ?? frameLayout = new FrameLayout(context);
            Paint paint = new Paint();
            frameLayout.n = paint;
            frameLayout.s = njc.t0;
            frameLayout.r = true;
            paint.setColor(nwb.x0(null, nwb.Ai, false));
            frameLayout.b = new pa7[6];
            frameLayout.a = new mra[6];
            frameLayout.c = new int[6];
            for (int i2 = 0; i2 < 6; i2++) {
                frameLayout.a[i2] = new mra(frameLayout, context);
                frameLayout.addView(frameLayout.a[i2]);
                frameLayout.a[i2].setVisibility(4);
                frameLayout.a[i2].setTag(Integer.valueOf(i2));
                frameLayout.a[i2].setOnClickListener(new lra(frameLayout, (byte) 0));
                frameLayout.a[i2].setOnLongClickListener(new xt(frameLayout, (byte) 17));
            }
            frameLayout.setDelegate(new oo6(this));
            xj4Var = frameLayout;
        }
        return j07.h(xj4Var, xj4Var, -1, -2);
    }
}
