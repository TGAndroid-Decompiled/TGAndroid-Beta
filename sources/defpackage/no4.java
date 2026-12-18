package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
public final class no4 extends an9 {
    public final Context c;
    public final po4 d;

    public no4(po4 po4Var, Context context) {
        this.d = po4Var;
        this.c = context;
    }

    @Override
    public final boolean D(co9 co9Var) {
        return false;
    }

    @Override
    public final int b() {
        po4 po4Var = this.d;
        ArrayList arrayList = po4Var.f;
        if (arrayList.isEmpty()) {
            return 0;
        }
        return ((int) Math.ceil(arrayList.size() / po4Var.s)) + (!po4Var.R ? 1 : 0);
    }

    @Override
    public final int d(int i) {
        po4 po4Var = this.d;
        if (i < ((int) Math.ceil(po4Var.f.size() / po4Var.s))) {
            return 0;
        }
        return 1;
    }

    @Override
    public final void t(co9 co9Var, int i) {
        boolean z;
        boolean z2;
        po4 po4Var = this.d;
        ho4 ho4Var = po4Var.W;
        ArrayList arrayList = po4Var.f;
        int i2 = co9Var.f;
        View view = co9Var.a;
        boolean z3 = true;
        if (i2 == 0) {
            q0b q0bVar = (q0b) view;
            q0bVar.setItemsCount(po4Var.s);
            if (i == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            q0bVar.setIsFirst(z2);
            int i3 = 0;
            while (true) {
                byte b = po4Var.s;
                if (i3 < b) {
                    int i4 = (b * i) + i3;
                    if (i4 < arrayList.size()) {
                        ug7 ug7Var = (ug7) arrayList.get(i4);
                        q0bVar.c(i3, arrayList.indexOf(ug7Var), ug7Var);
                        if (po4Var.s0.k()) {
                            int f1 = ug7Var.f1();
                            ho4Var.a = ug7.B0(ug7Var.k);
                            ho4Var.b = f1;
                            q0bVar.b(i3, po4Var.s0.b(ho4Var), true);
                        } else {
                            q0bVar.b(i3, false, true);
                        }
                    } else {
                        q0bVar.c(i3, i4, null);
                    }
                    i3++;
                } else {
                    q0bVar.requestLayout();
                    return;
                }
            }
        } else if (i2 == 3) {
            yk3 yk3Var = (yk3) view;
            if (i != b() - 1) {
                z = true;
            } else {
                z = false;
            }
            yk3Var.v2 = z;
            ug7 ug7Var2 = (ug7) arrayList.get(i);
            if (yk3Var.getMessage() == null || yk3Var.getMessage().f1() != ug7Var2.f1()) {
                z3 = false;
            }
            yk3Var.R = po4Var.t0;
            yk3Var.c0(ug7.B0(ug7Var2.k), ug7Var2, ug7Var2.k.date, false, false);
            if (po4Var.s0.k()) {
                int f12 = ug7Var2.f1();
                ho4Var.a = ug7.B0(ug7Var2.k);
                ho4Var.b = f12;
                yk3Var.b0(po4Var.s0.b(ho4Var), z3);
                return;
            }
            yk3Var.b0(false, z3);
        } else if (i2 == 1) {
            byte b2 = po4Var.s;
            ((js4) view).w = b2 - ((((int) Math.ceil(arrayList.size() / po4Var.s)) * b2) - arrayList.size());
        }
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        co4 co4Var;
        Context context = this.c;
        if (i != 0) {
            if (i != 2) {
                co4Var = new co4((byte) 1, context, this);
                co4Var.setIsSingleCell(true);
                co4Var.setViewType(2);
            } else {
                ?? og5Var = new og5(context, null);
                og5Var.setBackgroundColor(j6c.v0(null, j6c.Y6, false) & (-218103809));
                co4Var = og5Var;
            }
        } else {
            ?? frameLayout = new FrameLayout(context);
            Paint paint = new Paint();
            frameLayout.n = paint;
            frameLayout.s = ztc.w0;
            frameLayout.r = true;
            paint.setColor(j6c.v0(null, j6c.ui, false));
            frameLayout.b = new ug7[6];
            frameLayout.a = new n0b[6];
            frameLayout.c = new int[6];
            for (int i2 = 0; i2 < 6; i2++) {
                frameLayout.a[i2] = new n0b(frameLayout, context);
                frameLayout.addView(frameLayout.a[i2]);
                frameLayout.a[i2].setVisibility(4);
                frameLayout.a[i2].setTag(Integer.valueOf(i2));
                frameLayout.a[i2].setOnClickListener(new wya(frameLayout, (byte) 2));
                frameLayout.a[i2].setOnLongClickListener(new au(frameLayout, (byte) 18));
            }
            frameLayout.setDelegate(new ha5(this));
            co4Var = frameLayout;
        }
        return ny6.g(co4Var, co4Var, -1, -2);
    }
}
