package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
public final class vp4 extends to9 {
    public final Context c;
    public final xp4 d;

    public vp4(xp4 xp4Var, Context context) {
        this.d = xp4Var;
        this.c = context;
    }

    @Override
    public final boolean D(vp9 vp9Var) {
        return false;
    }

    @Override
    public final int b() {
        xp4 xp4Var = this.d;
        ArrayList arrayList = xp4Var.f;
        if (arrayList.isEmpty()) {
            return 0;
        }
        return ((int) Math.ceil(arrayList.size() / xp4Var.s)) + (!xp4Var.R ? 1 : 0);
    }

    @Override
    public final int d(int i) {
        xp4 xp4Var = this.d;
        if (i < ((int) Math.ceil(xp4Var.f.size() / xp4Var.s))) {
            return 0;
        }
        return 1;
    }

    @Override
    public final void t(vp9 vp9Var, int i) {
        boolean z;
        boolean z2;
        xp4 xp4Var = this.d;
        op4 op4Var = xp4Var.W;
        ArrayList arrayList = xp4Var.f;
        int i2 = vp9Var.f;
        View view = vp9Var.a;
        boolean z3 = true;
        if (i2 == 0) {
            e2b e2bVar = (e2b) view;
            e2bVar.setItemsCount(xp4Var.s);
            if (i == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            e2bVar.setIsFirst(z2);
            int i3 = 0;
            while (true) {
                byte b = xp4Var.s;
                if (i3 < b) {
                    int i4 = (b * i) + i3;
                    if (i4 < arrayList.size()) {
                        fi7 fi7Var = (fi7) arrayList.get(i4);
                        e2bVar.c(i3, arrayList.indexOf(fi7Var), fi7Var);
                        if (xp4Var.s0.r()) {
                            int i1 = fi7Var.i1();
                            op4Var.a = fi7.E0(fi7Var.k);
                            op4Var.b = i1;
                            e2bVar.b(i3, xp4Var.s0.b(op4Var), true);
                        } else {
                            e2bVar.b(i3, false, true);
                        }
                    } else {
                        e2bVar.c(i3, i4, null);
                    }
                    i3++;
                } else {
                    e2bVar.requestLayout();
                    return;
                }
            }
        } else if (i2 == 3) {
            cm3 cm3Var = (cm3) view;
            if (i != b() - 1) {
                z = true;
            } else {
                z = false;
            }
            cm3Var.v2 = z;
            fi7 fi7Var2 = (fi7) arrayList.get(i);
            if (cm3Var.getMessage() == null || cm3Var.getMessage().i1() != fi7Var2.i1()) {
                z3 = false;
            }
            cm3Var.R = xp4Var.t0;
            cm3Var.b0(fi7.E0(fi7Var2.k), fi7Var2, fi7Var2.k.date, false, false);
            if (xp4Var.s0.r()) {
                int i12 = fi7Var2.i1();
                op4Var.a = fi7.E0(fi7Var2.k);
                op4Var.b = i12;
                cm3Var.a0(xp4Var.s0.b(op4Var), z3);
                return;
            }
            cm3Var.a0(false, z3);
        } else if (i2 == 1) {
            byte b2 = xp4Var.s;
            ((pt4) view).w = b2 - ((((int) Math.ceil(arrayList.size() / xp4Var.s)) * b2) - arrayList.size());
        }
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        jp4 jp4Var;
        Context context = this.c;
        if (i != 0) {
            if (i != 2) {
                jp4Var = new jp4((byte) 1, context, this);
                jp4Var.setIsSingleCell(true);
                jp4Var.setViewType(2);
            } else {
                ?? vh5Var = new vh5(context, null);
                vh5Var.setBackgroundColor(l8c.v0(null, l8c.Y6, false) & (-218103809));
                jp4Var = vh5Var;
            }
        } else {
            ?? frameLayout = new FrameLayout(context);
            Paint paint = new Paint();
            frameLayout.n = paint;
            frameLayout.s = hwc.w0;
            frameLayout.r = true;
            paint.setColor(l8c.v0(null, l8c.ui, false));
            frameLayout.b = new fi7[6];
            frameLayout.a = new b2b[6];
            frameLayout.c = new int[6];
            for (int i2 = 0; i2 < 6; i2++) {
                frameLayout.a[i2] = new b2b(frameLayout, context);
                frameLayout.addView(frameLayout.a[i2]);
                frameLayout.a[i2].setVisibility(4);
                frameLayout.a[i2].setTag(Integer.valueOf(i2));
                frameLayout.a[i2].setOnClickListener(new rxa(frameLayout, (byte) 3));
                frameLayout.a[i2].setOnLongClickListener(new av(frameLayout, (byte) 18));
            }
            frameLayout.setDelegate(new up4(this, (byte) 0));
            jp4Var = frameLayout;
        }
        return yz6.g(jp4Var, jp4Var, -1, -2);
    }
}
