package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
public final class sj4 extends lc9 {
    public final Context c;
    public final uj4 d;

    public sj4(uj4 uj4Var, Context context) {
        this.d = uj4Var;
        this.c = context;
    }

    @Override
    public final boolean D(pd9 pd9Var) {
        return false;
    }

    @Override
    public final int b() {
        uj4 uj4Var = this.d;
        ArrayList arrayList = uj4Var.f;
        if (arrayList.isEmpty()) {
            return 0;
        }
        return ((int) Math.ceil(arrayList.size() / uj4Var.s)) + (!uj4Var.O ? 1 : 0);
    }

    @Override
    public final int d(int i) {
        uj4 uj4Var = this.d;
        if (i < ((int) Math.ceil(uj4Var.f.size() / uj4Var.s))) {
            return 0;
        }
        return 1;
    }

    @Override
    public final void t(pd9 pd9Var, int i) {
        boolean z;
        boolean z2;
        uj4 uj4Var = this.d;
        mj4 mj4Var = uj4Var.T;
        ArrayList arrayList = uj4Var.f;
        int i2 = pd9Var.f;
        View view = pd9Var.a;
        boolean z3 = true;
        if (i2 == 0) {
            zoa zoaVar = (zoa) view;
            zoaVar.setItemsCount(uj4Var.s);
            if (i == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            zoaVar.setIsFirst(z2);
            int i3 = 0;
            while (true) {
                byte b = uj4Var.s;
                if (i3 < b) {
                    int i4 = (b * i) + i3;
                    if (i4 < arrayList.size()) {
                        t87 t87Var = (t87) arrayList.get(i4);
                        zoaVar.c(i3, arrayList.indexOf(t87Var), t87Var);
                        if (uj4Var.p0.x0()) {
                            int e1 = t87Var.e1();
                            mj4Var.a = t87.B0(t87Var.k);
                            mj4Var.b = e1;
                            zoaVar.b(i3, uj4Var.p0.f(mj4Var), true);
                        } else {
                            zoaVar.b(i3, false, true);
                        }
                    } else {
                        zoaVar.c(i3, i4, null);
                    }
                    i3++;
                } else {
                    zoaVar.requestLayout();
                    return;
                }
            }
        } else if (i2 == 3) {
            mh3 mh3Var = (mh3) view;
            if (i != b() - 1) {
                z = true;
            } else {
                z = false;
            }
            mh3Var.t2 = z;
            t87 t87Var2 = (t87) arrayList.get(i);
            if (mh3Var.getMessage() == null || mh3Var.getMessage().e1() != t87Var2.e1()) {
                z3 = false;
            }
            mh3Var.P = uj4Var.q0;
            mh3Var.f0(t87.B0(t87Var2.k), t87Var2, t87Var2.k.date, false, false);
            if (uj4Var.p0.x0()) {
                int e12 = t87Var2.e1();
                mj4Var.a = t87.B0(t87Var2.k);
                mj4Var.b = e12;
                mh3Var.e0(uj4Var.p0.f(mj4Var), z3);
                return;
            }
            mh3Var.e0(false, z3);
        } else if (i2 == 1) {
            byte b2 = uj4Var.s;
            ((ln4) view).w = b2 - ((((int) Math.ceil(arrayList.size() / uj4Var.s)) * b2) - arrayList.size());
        }
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        hj4 hj4Var;
        Context context = this.c;
        if (i != 0) {
            if (i != 2) {
                hj4Var = new hj4((byte) 1, context, this);
                hj4Var.setIsSingleCell(true);
                hj4Var.setViewType(2);
            } else {
                ?? h95Var = new h95(context, null);
                h95Var.setBackgroundColor(xtb.w0(null, xtb.e7, false) & (-218103809));
                hj4Var = h95Var;
            }
        } else {
            ?? frameLayout = new FrameLayout(context);
            Paint paint = new Paint();
            frameLayout.n = paint;
            frameLayout.s = ygc.t0;
            frameLayout.r = true;
            paint.setColor(xtb.w0(null, xtb.Ci, false));
            frameLayout.b = new t87[6];
            frameLayout.a = new voa[6];
            frameLayout.c = new int[6];
            for (int i2 = 0; i2 < 6; i2++) {
                frameLayout.a[i2] = new voa(frameLayout, context);
                frameLayout.addView(frameLayout.a[i2]);
                frameLayout.a[i2].setVisibility(4);
                frameLayout.a[i2].setTag(Integer.valueOf(i2));
                frameLayout.a[i2].setOnClickListener(new xs8(frameLayout, (byte) 27));
                frameLayout.a[i2].setOnLongClickListener(new lt(frameLayout, (byte) 17));
            }
            frameLayout.setDelegate(new zo3(this, (byte) 2));
            hj4Var = frameLayout;
        }
        return ny6.h(hj4Var, hj4Var, -1, -2);
    }
}
