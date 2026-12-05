package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
public final class ck4 extends sd9 {
    public final Context c;
    public final ek4 d;

    public ck4(ek4 ek4Var, Context context) {
        this.d = ek4Var;
        this.c = context;
    }

    @Override
    public final boolean D(ue9 ue9Var) {
        return false;
    }

    @Override
    public final int b() {
        ek4 ek4Var = this.d;
        ArrayList arrayList = ek4Var.f;
        if (arrayList.isEmpty()) {
            return 0;
        }
        return ((int) Math.ceil(arrayList.size() / ek4Var.s)) + (!ek4Var.O ? 1 : 0);
    }

    @Override
    public final int d(int i) {
        ek4 ek4Var = this.d;
        if (i < ((int) Math.ceil(ek4Var.f.size() / ek4Var.s))) {
            return 0;
        }
        return 1;
    }

    @Override
    public final void t(ue9 ue9Var, int i) {
        boolean z;
        boolean z2;
        ek4 ek4Var = this.d;
        wj4 wj4Var = ek4Var.T;
        ArrayList arrayList = ek4Var.f;
        int i2 = ue9Var.f;
        View view = ue9Var.a;
        boolean z3 = true;
        if (i2 == 0) {
            gqa gqaVar = (gqa) view;
            gqaVar.setItemsCount(ek4Var.s);
            if (i == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            gqaVar.setIsFirst(z2);
            int i3 = 0;
            while (true) {
                byte b = ek4Var.s;
                if (i3 < b) {
                    int i4 = (b * i) + i3;
                    if (i4 < arrayList.size()) {
                        e97 e97Var = (e97) arrayList.get(i4);
                        gqaVar.c(i3, arrayList.indexOf(e97Var), e97Var);
                        if (ek4Var.p0.A0()) {
                            int f1 = e97Var.f1();
                            wj4Var.a = e97.B0(e97Var.k);
                            wj4Var.b = f1;
                            gqaVar.b(i3, ek4Var.p0.f(wj4Var), true);
                        } else {
                            gqaVar.b(i3, false, true);
                        }
                    } else {
                        gqaVar.c(i3, i4, null);
                    }
                    i3++;
                } else {
                    gqaVar.requestLayout();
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
            e97 e97Var2 = (e97) arrayList.get(i);
            if (mh3Var.getMessage() == null || mh3Var.getMessage().f1() != e97Var2.f1()) {
                z3 = false;
            }
            mh3Var.P = ek4Var.q0;
            mh3Var.e0(e97.B0(e97Var2.k), e97Var2, e97Var2.k.date, false, false);
            if (ek4Var.p0.A0()) {
                int f12 = e97Var2.f1();
                wj4Var.a = e97.B0(e97Var2.k);
                wj4Var.b = f12;
                mh3Var.d0(ek4Var.p0.f(wj4Var), z3);
                return;
            }
            mh3Var.d0(false, z3);
        } else if (i2 == 1) {
            byte b2 = ek4Var.s;
            ((vn4) view).w = b2 - ((((int) Math.ceil(arrayList.size() / ek4Var.s)) * b2) - arrayList.size());
        }
    }

    @Override
    public final ue9 x(ViewGroup viewGroup, int i) {
        rj4 rj4Var;
        Context context = this.c;
        if (i != 0) {
            if (i != 2) {
                rj4Var = new rj4((byte) 1, context, this);
                rj4Var.setIsSingleCell(true);
                rj4Var.setViewType(2);
            } else {
                ?? q95Var = new q95(context, null);
                q95Var.setBackgroundColor(lvb.w0(null, lvb.e7, false) & (-218103809));
                rj4Var = q95Var;
            }
        } else {
            ?? frameLayout = new FrameLayout(context);
            Paint paint = new Paint();
            frameLayout.n = paint;
            frameLayout.s = nic.t0;
            frameLayout.r = true;
            paint.setColor(lvb.w0(null, lvb.Ci, false));
            frameLayout.b = new e97[6];
            frameLayout.a = new cqa[6];
            frameLayout.c = new int[6];
            for (int i2 = 0; i2 < 6; i2++) {
                frameLayout.a[i2] = new cqa(frameLayout, context);
                frameLayout.addView(frameLayout.a[i2]);
                frameLayout.a[i2].setVisibility(4);
                frameLayout.a[i2].setTag(Integer.valueOf(i2));
                frameLayout.a[i2].setOnClickListener(new au8(frameLayout, (byte) 28));
                frameLayout.a[i2].setOnLongClickListener(new mt(frameLayout, (byte) 17));
            }
            frameLayout.setDelegate(new ap3(this));
            rj4Var = frameLayout;
        }
        return wx6.h(rj4Var, rj4Var, -1, -2);
    }
}
