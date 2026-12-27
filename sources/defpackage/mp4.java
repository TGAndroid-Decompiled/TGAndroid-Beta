package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
public final class mp4 extends no9 {
    public final Context c;
    public final op4 d;

    public mp4(op4 op4Var, Context context) {
        this.d = op4Var;
        this.c = context;
    }

    @Override
    public final boolean D(pp9 pp9Var) {
        return false;
    }

    @Override
    public final int b() {
        op4 op4Var = this.d;
        ArrayList arrayList = op4Var.f;
        if (arrayList.isEmpty()) {
            return 0;
        }
        return ((int) Math.ceil(arrayList.size() / op4Var.s)) + (!op4Var.R ? 1 : 0);
    }

    @Override
    public final int d(int i) {
        op4 op4Var = this.d;
        if (i < ((int) Math.ceil(op4Var.f.size() / op4Var.s))) {
            return 0;
        }
        return 1;
    }

    @Override
    public final void t(pp9 pp9Var, int i) {
        boolean z;
        boolean z2;
        op4 op4Var = this.d;
        gp4 gp4Var = op4Var.W;
        ArrayList arrayList = op4Var.f;
        int i2 = pp9Var.f;
        View view = pp9Var.a;
        boolean z3 = true;
        if (i2 == 0) {
            w1b w1bVar = (w1b) view;
            w1bVar.setItemsCount(op4Var.s);
            if (i == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            w1bVar.setIsFirst(z2);
            int i3 = 0;
            while (true) {
                byte b = op4Var.s;
                if (i3 < b) {
                    int i4 = (b * i) + i3;
                    if (i4 < arrayList.size()) {
                        vh7 vh7Var = (vh7) arrayList.get(i4);
                        w1bVar.c(i3, arrayList.indexOf(vh7Var), vh7Var);
                        if (op4Var.s0.z()) {
                            int i1 = vh7Var.i1();
                            gp4Var.a = vh7.E0(vh7Var.k);
                            gp4Var.b = i1;
                            w1bVar.b(i3, op4Var.s0.b(gp4Var), true);
                        } else {
                            w1bVar.b(i3, false, true);
                        }
                    } else {
                        w1bVar.c(i3, i4, null);
                    }
                    i3++;
                } else {
                    w1bVar.requestLayout();
                    return;
                }
            }
        } else if (i2 == 3) {
            vl3 vl3Var = (vl3) view;
            if (i != b() - 1) {
                z = true;
            } else {
                z = false;
            }
            vl3Var.w2 = z;
            vh7 vh7Var2 = (vh7) arrayList.get(i);
            if (vl3Var.getMessage() == null || vl3Var.getMessage().i1() != vh7Var2.i1()) {
                z3 = false;
            }
            vl3Var.R = op4Var.t0;
            vl3Var.b0(vh7.E0(vh7Var2.k), vh7Var2, vh7Var2.k.date, false, false);
            if (op4Var.s0.z()) {
                int i12 = vh7Var2.i1();
                gp4Var.a = vh7.E0(vh7Var2.k);
                gp4Var.b = i12;
                vl3Var.a0(op4Var.s0.b(gp4Var), z3);
                return;
            }
            vl3Var.a0(false, z3);
        } else if (i2 == 1) {
            byte b2 = op4Var.s;
            ((it4) view).w = b2 - ((((int) Math.ceil(arrayList.size() / op4Var.s)) * b2) - arrayList.size());
        }
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        ap4 ap4Var;
        Context context = this.c;
        if (i != 0) {
            if (i != 2) {
                ap4Var = new ap4((byte) 1, context, this);
                ap4Var.setIsSingleCell(true);
                ap4Var.setViewType(2);
            } else {
                ?? mh5Var = new mh5(context, null);
                mh5Var.setBackgroundColor(ord.v0(null, ord.Y6, false) & (-218103809));
                ap4Var = mh5Var;
            }
        } else {
            ?? frameLayout = new FrameLayout(context);
            Paint paint = new Paint();
            frameLayout.n = paint;
            frameLayout.s = mfe.w0;
            frameLayout.r = true;
            paint.setColor(ord.v0(null, ord.ui, false));
            frameLayout.b = new vh7[6];
            frameLayout.a = new t1b[6];
            frameLayout.c = new int[6];
            for (int i2 = 0; i2 < 6; i2++) {
                frameLayout.a[i2] = new t1b(frameLayout, context);
                frameLayout.addView(frameLayout.a[i2]);
                frameLayout.a[i2].setVisibility(4);
                frameLayout.a[i2].setTag(Integer.valueOf(i2));
                frameLayout.a[i2].setOnClickListener(new nta(frameLayout, (byte) 4));
                frameLayout.a[i2].setOnLongClickListener(new yu(frameLayout, (byte) 18));
            }
            frameLayout.setDelegate(new xv6(this));
            ap4Var = frameLayout;
        }
        return qz6.h(ap4Var, ap4Var, -1, -2);
    }
}
