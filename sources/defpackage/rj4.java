package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
public final class rj4 extends kc9 {
    public final Context c;
    public final tj4 d;

    public rj4(tj4 tj4Var, Context context) {
        this.d = tj4Var;
        this.c = context;
    }

    @Override
    public final boolean D(od9 od9Var) {
        return false;
    }

    @Override
    public final int b() {
        tj4 tj4Var = this.d;
        ArrayList arrayList = tj4Var.f;
        if (arrayList.isEmpty()) {
            return 0;
        }
        return ((int) Math.ceil(arrayList.size() / tj4Var.s)) + (!tj4Var.O ? 1 : 0);
    }

    @Override
    public final int d(int i) {
        tj4 tj4Var = this.d;
        if (i < ((int) Math.ceil(tj4Var.f.size() / tj4Var.s))) {
            return 0;
        }
        return 1;
    }

    @Override
    public final void t(od9 od9Var, int i) {
        boolean z;
        boolean z2;
        tj4 tj4Var = this.d;
        lj4 lj4Var = tj4Var.T;
        ArrayList arrayList = tj4Var.f;
        int i2 = od9Var.f;
        View view = od9Var.a;
        boolean z3 = true;
        if (i2 == 0) {
            yoa yoaVar = (yoa) view;
            yoaVar.setItemsCount(tj4Var.s);
            if (i == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            yoaVar.setIsFirst(z2);
            int i3 = 0;
            while (true) {
                byte b = tj4Var.s;
                if (i3 < b) {
                    int i4 = (b * i) + i3;
                    if (i4 < arrayList.size()) {
                        s87 s87Var = (s87) arrayList.get(i4);
                        yoaVar.c(i3, arrayList.indexOf(s87Var), s87Var);
                        if (tj4Var.p0.x0()) {
                            int e1 = s87Var.e1();
                            lj4Var.a = s87.B0(s87Var.k);
                            lj4Var.b = e1;
                            yoaVar.b(i3, tj4Var.p0.f(lj4Var), true);
                        } else {
                            yoaVar.b(i3, false, true);
                        }
                    } else {
                        yoaVar.c(i3, i4, null);
                    }
                    i3++;
                } else {
                    yoaVar.requestLayout();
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
            s87 s87Var2 = (s87) arrayList.get(i);
            if (mh3Var.getMessage() == null || mh3Var.getMessage().e1() != s87Var2.e1()) {
                z3 = false;
            }
            mh3Var.P = tj4Var.q0;
            mh3Var.f0(s87.B0(s87Var2.k), s87Var2, s87Var2.k.date, false, false);
            if (tj4Var.p0.x0()) {
                int e12 = s87Var2.e1();
                lj4Var.a = s87.B0(s87Var2.k);
                lj4Var.b = e12;
                mh3Var.e0(tj4Var.p0.f(lj4Var), z3);
                return;
            }
            mh3Var.e0(false, z3);
        } else if (i2 == 1) {
            byte b2 = tj4Var.s;
            ((kn4) view).w = b2 - ((((int) Math.ceil(arrayList.size() / tj4Var.s)) * b2) - arrayList.size());
        }
    }

    @Override
    public final od9 x(ViewGroup viewGroup, int i) {
        gj4 gj4Var;
        Context context = this.c;
        if (i != 0) {
            if (i != 2) {
                gj4Var = new gj4((byte) 1, context, this);
                gj4Var.setIsSingleCell(true);
                gj4Var.setViewType(2);
            } else {
                ?? g95Var = new g95(context, null);
                g95Var.setBackgroundColor(wtb.w0(null, wtb.e7, false) & (-218103809));
                gj4Var = g95Var;
            }
        } else {
            ?? frameLayout = new FrameLayout(context);
            Paint paint = new Paint();
            frameLayout.n = paint;
            frameLayout.s = xgc.t0;
            frameLayout.r = true;
            paint.setColor(wtb.w0(null, wtb.Ci, false));
            frameLayout.b = new s87[6];
            frameLayout.a = new uoa[6];
            frameLayout.c = new int[6];
            for (int i2 = 0; i2 < 6; i2++) {
                frameLayout.a[i2] = new uoa(frameLayout, context);
                frameLayout.addView(frameLayout.a[i2]);
                frameLayout.a[i2].setVisibility(4);
                frameLayout.a[i2].setTag(Integer.valueOf(i2));
                frameLayout.a[i2].setOnClickListener(new ws8(frameLayout, (byte) 27));
                frameLayout.a[i2].setOnLongClickListener(new lt(frameLayout, (byte) 17));
            }
            frameLayout.setDelegate(new zo3(this, (byte) 2));
            gj4Var = frameLayout;
        }
        return my6.h(gj4Var, gj4Var, -1, -2);
    }
}
