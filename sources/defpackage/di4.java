package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
public final class di4 extends t99 {
    public final Context c;
    public final fi4 d;

    public di4(fi4 fi4Var, Context context) {
        this.d = fi4Var;
        this.c = context;
    }

    @Override
    public final boolean D(xa9 xa9Var) {
        return false;
    }

    @Override
    public final int b() {
        fi4 fi4Var = this.d;
        ArrayList arrayList = fi4Var.f;
        if (arrayList.isEmpty()) {
            return 0;
        }
        return ((int) Math.ceil(arrayList.size() / fi4Var.s)) + (!fi4Var.O ? 1 : 0);
    }

    @Override
    public final int d(int i) {
        fi4 fi4Var = this.d;
        if (i < ((int) Math.ceil(fi4Var.f.size() / fi4Var.s))) {
            return 0;
        }
        return 1;
    }

    @Override
    public final void t(xa9 xa9Var, int i) {
        boolean z;
        boolean z2;
        fi4 fi4Var = this.d;
        wh4 wh4Var = fi4Var.T;
        ArrayList arrayList = fi4Var.f;
        int i2 = xa9Var.f;
        View view = xa9Var.a;
        boolean z3 = true;
        if (i2 == 0) {
            ema emaVar = (ema) view;
            emaVar.setItemsCount(fi4Var.s);
            if (i == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            emaVar.setIsFirst(z2);
            int i3 = 0;
            while (true) {
                byte b = fi4Var.s;
                if (i3 < b) {
                    int i4 = (b * i) + i3;
                    if (i4 < arrayList.size()) {
                        s67 s67Var = (s67) arrayList.get(i4);
                        emaVar.c(i3, arrayList.indexOf(s67Var), s67Var);
                        if (fi4Var.p0.u()) {
                            int e1 = s67Var.e1();
                            wh4Var.a = s67.B0(s67Var.k);
                            wh4Var.b = e1;
                            emaVar.b(i3, fi4Var.p0.d(wh4Var), true);
                        } else {
                            emaVar.b(i3, false, true);
                        }
                    } else {
                        emaVar.c(i3, i4, null);
                    }
                    i3++;
                } else {
                    emaVar.requestLayout();
                    return;
                }
            }
        } else if (i2 == 3) {
            xg3 xg3Var = (xg3) view;
            if (i != b() - 1) {
                z = true;
            } else {
                z = false;
            }
            xg3Var.t2 = z;
            s67 s67Var2 = (s67) arrayList.get(i);
            if (xg3Var.getMessage() == null || xg3Var.getMessage().e1() != s67Var2.e1()) {
                z3 = false;
            }
            xg3Var.P = fi4Var.q0;
            xg3Var.f0(s67.B0(s67Var2.k), s67Var2, s67Var2.k.date, false, false);
            if (fi4Var.p0.u()) {
                int e12 = s67Var2.e1();
                wh4Var.a = s67.B0(s67Var2.k);
                wh4Var.b = e12;
                xg3Var.e0(fi4Var.p0.d(wh4Var), z3);
                return;
            }
            xg3Var.e0(false, z3);
        } else if (i2 == 1) {
            byte b2 = fi4Var.s;
            ((xl4) view).w = b2 - ((((int) Math.ceil(arrayList.size() / fi4Var.s)) * b2) - arrayList.size());
        }
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        rh4 rh4Var;
        Context context = this.c;
        if (i != 0) {
            if (i != 2) {
                rh4Var = new rh4((byte) 1, context, this);
                rh4Var.setIsSingleCell(true);
                rh4Var.setViewType(2);
            } else {
                ?? h75Var = new h75(context, null);
                h75Var.setBackgroundColor(brb.w0(null, brb.e7, false) & (-218103809));
                rh4Var = h75Var;
            }
        } else {
            ?? frameLayout = new FrameLayout(context);
            Paint paint = new Paint();
            frameLayout.n = paint;
            frameLayout.s = aec.t0;
            frameLayout.r = true;
            paint.setColor(brb.w0(null, brb.Ci, false));
            frameLayout.b = new s67[6];
            frameLayout.a = new bma[6];
            frameLayout.c = new int[6];
            for (int i2 = 0; i2 < 6; i2++) {
                frameLayout.a[i2] = new bma(frameLayout, context);
                frameLayout.addView(frameLayout.a[i2]);
                frameLayout.a[i2].setVisibility(4);
                frameLayout.a[i2].setTag(Integer.valueOf(i2));
                frameLayout.a[i2].setOnClickListener(new ama(frameLayout, (byte) 0));
                frameLayout.a[i2].setOnLongClickListener(new zt(frameLayout, (byte) 17));
            }
            frameLayout.setDelegate(new ci4(this, (byte) 0));
            rh4Var = frameLayout;
        }
        return ow6.h(rh4Var, rh4Var, -1, -2);
    }
}
