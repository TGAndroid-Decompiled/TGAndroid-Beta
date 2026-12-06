package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
public final class ek4 extends be9 {
    public final Context c;
    public final gk4 d;

    public ek4(gk4 gk4Var, Context context) {
        this.d = gk4Var;
        this.c = context;
    }

    @Override
    public final boolean D(ef9 ef9Var) {
        return false;
    }

    @Override
    public final int b() {
        gk4 gk4Var = this.d;
        ArrayList arrayList = gk4Var.f;
        if (arrayList.isEmpty()) {
            return 0;
        }
        return ((int) Math.ceil(arrayList.size() / gk4Var.s)) + (!gk4Var.O ? 1 : 0);
    }

    @Override
    public final int d(int i) {
        gk4 gk4Var = this.d;
        if (i < ((int) Math.ceil(gk4Var.f.size() / gk4Var.s))) {
            return 0;
        }
        return 1;
    }

    @Override
    public final void t(ef9 ef9Var, int i) {
        boolean z;
        boolean z2;
        gk4 gk4Var = this.d;
        yj4 yj4Var = gk4Var.T;
        ArrayList arrayList = gk4Var.f;
        int i2 = ef9Var.f;
        View view = ef9Var.a;
        boolean z3 = true;
        if (i2 == 0) {
            tqa tqaVar = (tqa) view;
            tqaVar.setItemsCount(gk4Var.s);
            if (i == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            tqaVar.setIsFirst(z2);
            int i3 = 0;
            while (true) {
                byte b = gk4Var.s;
                if (i3 < b) {
                    int i4 = (b * i) + i3;
                    if (i4 < arrayList.size()) {
                        k97 k97Var = (k97) arrayList.get(i4);
                        tqaVar.c(i3, arrayList.indexOf(k97Var), k97Var);
                        if (gk4Var.p0.v()) {
                            int f1 = k97Var.f1();
                            yj4Var.a = k97.B0(k97Var.k);
                            yj4Var.b = f1;
                            tqaVar.b(i3, gk4Var.p0.e(yj4Var), true);
                        } else {
                            tqaVar.b(i3, false, true);
                        }
                    } else {
                        tqaVar.c(i3, i4, null);
                    }
                    i3++;
                } else {
                    tqaVar.requestLayout();
                    return;
                }
            }
        } else if (i2 == 3) {
            sh3 sh3Var = (sh3) view;
            if (i != b() - 1) {
                z = true;
            } else {
                z = false;
            }
            sh3Var.s2 = z;
            k97 k97Var2 = (k97) arrayList.get(i);
            if (sh3Var.getMessage() == null || sh3Var.getMessage().f1() != k97Var2.f1()) {
                z3 = false;
            }
            sh3Var.O = gk4Var.q0;
            sh3Var.e0(k97.B0(k97Var2.k), k97Var2, k97Var2.k.date, false, false);
            if (gk4Var.p0.v()) {
                int f12 = k97Var2.f1();
                yj4Var.a = k97.B0(k97Var2.k);
                yj4Var.b = f12;
                sh3Var.d0(gk4Var.p0.e(yj4Var), z3);
                return;
            }
            sh3Var.d0(false, z3);
        } else if (i2 == 1) {
            byte b2 = gk4Var.s;
            ((wn4) view).w = b2 - ((((int) Math.ceil(arrayList.size() / gk4Var.s)) * b2) - arrayList.size());
        }
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        tj4 tj4Var;
        Context context = this.c;
        if (i != 0) {
            if (i != 2) {
                tj4Var = new tj4((byte) 1, context, this);
                tj4Var.setIsSingleCell(true);
                tj4Var.setViewType(2);
            } else {
                ?? w95Var = new w95(context, null);
                w95Var.setBackgroundColor(svb.x0(null, svb.e7, false) & (-218103809));
                tj4Var = w95Var;
            }
        } else {
            ?? frameLayout = new FrameLayout(context);
            Paint paint = new Paint();
            frameLayout.n = paint;
            frameLayout.s = uic.t0;
            frameLayout.r = true;
            paint.setColor(svb.x0(null, svb.Ai, false));
            frameLayout.b = new k97[6];
            frameLayout.a = new pqa[6];
            frameLayout.c = new int[6];
            for (int i2 = 0; i2 < 6; i2++) {
                frameLayout.a[i2] = new pqa(frameLayout, context);
                frameLayout.addView(frameLayout.a[i2]);
                frameLayout.a[i2].setVisibility(4);
                frameLayout.a[i2].setTag(Integer.valueOf(i2));
                frameLayout.a[i2].setOnClickListener(new gu8(frameLayout, (byte) 28));
                frameLayout.a[i2].setOnLongClickListener(new rt(frameLayout, (byte) 17));
            }
            frameLayout.setDelegate(new in6(this));
            tj4Var = frameLayout;
        }
        return ez6.h(tj4Var, tj4Var, -1, -2);
    }
}
