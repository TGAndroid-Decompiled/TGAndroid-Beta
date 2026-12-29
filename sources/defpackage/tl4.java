package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
public final class tl4 extends bh9 {
    public final Context c;
    public final vl4 d;

    public tl4(vl4 vl4Var, Context context) {
        this.d = vl4Var;
        this.c = context;
    }

    @Override
    public final boolean D(ci9 ci9Var) {
        return false;
    }

    @Override
    public final int b() {
        vl4 vl4Var = this.d;
        ArrayList arrayList = vl4Var.f;
        if (arrayList.isEmpty()) {
            return 0;
        }
        return ((int) Math.ceil(arrayList.size() / vl4Var.s)) + (!vl4Var.R ? 1 : 0);
    }

    @Override
    public final int d(int i) {
        vl4 vl4Var = this.d;
        if (i < ((int) Math.ceil(vl4Var.f.size() / vl4Var.s))) {
            return 0;
        }
        return 1;
    }

    @Override
    public final void t(ci9 ci9Var, int i) {
        boolean z;
        boolean z2;
        vl4 vl4Var = this.d;
        ol4 ol4Var = vl4Var.W;
        ArrayList arrayList = vl4Var.f;
        int i2 = ci9Var.f;
        View view = ci9Var.a;
        boolean z3 = true;
        if (i2 == 0) {
            rsa rsaVar = (rsa) view;
            rsaVar.setItemsCount(vl4Var.s);
            if (i == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            rsaVar.setIsFirst(z2);
            int i3 = 0;
            while (true) {
                byte b = vl4Var.s;
                if (i3 < b) {
                    int i4 = (b * i) + i3;
                    if (i4 < arrayList.size()) {
                        dc7 dc7Var = (dc7) arrayList.get(i4);
                        rsaVar.c(i3, arrayList.indexOf(dc7Var), dc7Var);
                        if (vl4Var.s0.q()) {
                            int j1 = dc7Var.j1();
                            ol4Var.a = dc7.E0(dc7Var.k);
                            ol4Var.b = j1;
                            rsaVar.b(i3, vl4Var.s0.b(ol4Var), true);
                        } else {
                            rsaVar.b(i3, false, true);
                        }
                    } else {
                        rsaVar.c(i3, i4, null);
                    }
                    i3++;
                } else {
                    rsaVar.requestLayout();
                    return;
                }
            }
        } else if (i2 == 3) {
            yi3 yi3Var = (yi3) view;
            if (i != b() - 1) {
                z = true;
            } else {
                z = false;
            }
            yi3Var.w2 = z;
            dc7 dc7Var2 = (dc7) arrayList.get(i);
            if (yi3Var.getMessage() == null || yi3Var.getMessage().j1() != dc7Var2.j1()) {
                z3 = false;
            }
            yi3Var.R = vl4Var.t0;
            yi3Var.d0(dc7.E0(dc7Var2.k), dc7Var2, dc7Var2.k.date, false, false);
            if (vl4Var.s0.q()) {
                int j12 = dc7Var2.j1();
                ol4Var.a = dc7.E0(dc7Var2.k);
                ol4Var.b = j12;
                yi3Var.c0(vl4Var.s0.b(ol4Var), z3);
                return;
            }
            yi3Var.c0(false, z3);
        } else if (i2 == 1) {
            byte b2 = vl4Var.s;
            ((lp4) view).w = b2 - ((((int) Math.ceil(arrayList.size() / vl4Var.s)) * b2) - arrayList.size());
        }
    }

    @Override
    public final ci9 x(ViewGroup viewGroup, int i) {
        jl4 jl4Var;
        Context context = this.c;
        if (i != 0) {
            if (i != 2) {
                jl4Var = new jl4((byte) 1, context, this);
                jl4Var.setIsSingleCell(true);
                jl4Var.setViewType(2);
            } else {
                ?? kd5Var = new kd5(context, null);
                kd5Var.setBackgroundColor(yle.v0(null, yle.Y6, false) & (-218103809));
                jl4Var = kd5Var;
            }
        } else {
            ?? frameLayout = new FrameLayout(context);
            Paint paint = new Paint();
            frameLayout.n = paint;
            frameLayout.s = t9f.w0;
            frameLayout.r = true;
            paint.setColor(yle.v0(null, yle.ui, false));
            frameLayout.b = new dc7[6];
            frameLayout.a = new osa[6];
            frameLayout.c = new int[6];
            for (int i2 = 0; i2 < 6; i2++) {
                frameLayout.a[i2] = new osa(frameLayout, context);
                frameLayout.addView(frameLayout.a[i2]);
                frameLayout.a[i2].setVisibility(4);
                frameLayout.a[i2].setTag(Integer.valueOf(i2));
                frameLayout.a[i2].setOnClickListener(new yka(frameLayout, (byte) 4));
                frameLayout.a[i2].setOnLongClickListener(new ku(frameLayout, (byte) 18));
            }
            frameLayout.setDelegate(new nk4(this));
            jl4Var = frameLayout;
        }
        return zt6.i(jl4Var, jl4Var, -1, -2);
    }
}
