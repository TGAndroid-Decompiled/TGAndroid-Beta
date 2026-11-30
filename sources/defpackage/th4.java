package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
public final class th4 extends k99 {
    public final Context c;
    public final vh4 d;

    public th4(vh4 vh4Var, Context context) {
        this.d = vh4Var;
        this.c = context;
    }

    @Override
    public final boolean D(na9 na9Var) {
        return false;
    }

    @Override
    public final int b() {
        vh4 vh4Var = this.d;
        ArrayList arrayList = vh4Var.f;
        if (arrayList.isEmpty()) {
            return 0;
        }
        return ((int) Math.ceil(arrayList.size() / vh4Var.s)) + (!vh4Var.O ? 1 : 0);
    }

    @Override
    public final int d(int i) {
        vh4 vh4Var = this.d;
        if (i < ((int) Math.ceil(vh4Var.f.size() / vh4Var.s))) {
            return 0;
        }
        return 1;
    }

    @Override
    public final void t(na9 na9Var, int i) {
        boolean z;
        boolean z2;
        vh4 vh4Var = this.d;
        nh4 nh4Var = vh4Var.T;
        ArrayList arrayList = vh4Var.f;
        int i2 = na9Var.f;
        View view = na9Var.a;
        boolean z3 = true;
        if (i2 == 0) {
            wla wlaVar = (wla) view;
            wlaVar.setItemsCount(vh4Var.s);
            if (i == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            wlaVar.setIsFirst(z2);
            int i3 = 0;
            while (true) {
                byte b = vh4Var.s;
                if (i3 < b) {
                    int i4 = (b * i) + i3;
                    if (i4 < arrayList.size()) {
                        y57 y57Var = (y57) arrayList.get(i4);
                        wlaVar.c(i3, arrayList.indexOf(y57Var), y57Var);
                        if (vh4Var.p0.u()) {
                            int e1 = y57Var.e1();
                            nh4Var.a = y57.B0(y57Var.k);
                            nh4Var.b = e1;
                            wlaVar.b(i3, vh4Var.p0.d(nh4Var), true);
                        } else {
                            wlaVar.b(i3, false, true);
                        }
                    } else {
                        wlaVar.c(i3, i4, null);
                    }
                    i3++;
                } else {
                    wlaVar.requestLayout();
                    return;
                }
            }
        } else if (i2 == 3) {
            xf3 xf3Var = (xf3) view;
            if (i != b() - 1) {
                z = true;
            } else {
                z = false;
            }
            xf3Var.t2 = z;
            y57 y57Var2 = (y57) arrayList.get(i);
            if (xf3Var.getMessage() == null || xf3Var.getMessage().e1() != y57Var2.e1()) {
                z3 = false;
            }
            xf3Var.P = vh4Var.q0;
            xf3Var.e0(y57.B0(y57Var2.k), y57Var2, y57Var2.k.date, false, false);
            if (vh4Var.p0.u()) {
                int e12 = y57Var2.e1();
                nh4Var.a = y57.B0(y57Var2.k);
                nh4Var.b = e12;
                xf3Var.d0(vh4Var.p0.d(nh4Var), z3);
                return;
            }
            xf3Var.d0(false, z3);
        } else if (i2 == 1) {
            byte b2 = vh4Var.s;
            ((pl4) view).w = b2 - ((((int) Math.ceil(arrayList.size() / vh4Var.s)) * b2) - arrayList.size());
        }
    }

    @Override
    public final na9 x(ViewGroup viewGroup, int i) {
        ih4 ih4Var;
        Context context = this.c;
        if (i != 0) {
            if (i != 2) {
                ih4Var = new ih4((byte) 1, context, this);
                ih4Var.setIsSingleCell(true);
                ih4Var.setViewType(2);
            } else {
                ?? m65Var = new m65(context, null);
                m65Var.setBackgroundColor(pqb.w0(null, pqb.e7, false) & (-218103809));
                ih4Var = m65Var;
            }
        } else {
            ?? frameLayout = new FrameLayout(context);
            Paint paint = new Paint();
            frameLayout.n = paint;
            frameLayout.s = pdc.t0;
            frameLayout.r = true;
            paint.setColor(pqb.w0(null, pqb.Ci, false));
            frameLayout.b = new y57[6];
            frameLayout.a = new tla[6];
            frameLayout.c = new int[6];
            for (int i2 = 0; i2 < 6; i2++) {
                frameLayout.a[i2] = new tla(frameLayout, context);
                frameLayout.addView(frameLayout.a[i2]);
                frameLayout.a[i2].setVisibility(4);
                frameLayout.a[i2].setTag(Integer.valueOf(i2));
                frameLayout.a[i2].setOnClickListener(new up8(frameLayout, (byte) 27));
                frameLayout.a[i2].setOnLongClickListener(new ys(frameLayout, (byte) 17));
            }
            frameLayout.setDelegate(new t05(this));
            ih4Var = frameLayout;
        }
        return uv6.h(ih4Var, ih4Var, -1, -2);
    }
}
