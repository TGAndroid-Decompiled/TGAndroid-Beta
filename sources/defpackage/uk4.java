package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
public final class uk4 extends zf9 {
    public final Context c;
    public final wk4 d;

    public uk4(wk4 wk4Var, Context context) {
        this.d = wk4Var;
        this.c = context;
    }

    @Override
    public final boolean D(bh9 bh9Var) {
        return false;
    }

    @Override
    public final int b() {
        wk4 wk4Var = this.d;
        ArrayList arrayList = wk4Var.f;
        if (arrayList.isEmpty()) {
            return 0;
        }
        return ((int) Math.ceil(arrayList.size() / wk4Var.s)) + (!wk4Var.O ? 1 : 0);
    }

    @Override
    public final int d(int i) {
        wk4 wk4Var = this.d;
        if (i < ((int) Math.ceil(wk4Var.f.size() / wk4Var.s))) {
            return 0;
        }
        return 1;
    }

    @Override
    public final void t(bh9 bh9Var, int i) {
        boolean z;
        boolean z2;
        wk4 wk4Var = this.d;
        ok4 ok4Var = wk4Var.T;
        ArrayList arrayList = wk4Var.f;
        int i2 = bh9Var.f;
        View view = bh9Var.a;
        boolean z3 = true;
        if (i2 == 0) {
            rsa rsaVar = (rsa) view;
            rsaVar.setItemsCount(wk4Var.s);
            if (i == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            rsaVar.setIsFirst(z2);
            int i3 = 0;
            while (true) {
                byte b = wk4Var.s;
                if (i3 < b) {
                    int i4 = (b * i) + i3;
                    if (i4 < arrayList.size()) {
                        xa7 xa7Var = (xa7) arrayList.get(i4);
                        rsaVar.c(i3, arrayList.indexOf(xa7Var), xa7Var);
                        if (wk4Var.p0.u()) {
                            int f1 = xa7Var.f1();
                            ok4Var.a = xa7.B0(xa7Var.k);
                            ok4Var.b = f1;
                            rsaVar.b(i3, wk4Var.p0.b(ok4Var), true);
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
            ji3 ji3Var = (ji3) view;
            if (i != b() - 1) {
                z = true;
            } else {
                z = false;
            }
            ji3Var.s2 = z;
            xa7 xa7Var2 = (xa7) arrayList.get(i);
            if (ji3Var.getMessage() == null || ji3Var.getMessage().f1() != xa7Var2.f1()) {
                z3 = false;
            }
            ji3Var.O = wk4Var.q0;
            ji3Var.d0(xa7.B0(xa7Var2.k), xa7Var2, xa7Var2.k.date, false, false);
            if (wk4Var.p0.u()) {
                int f12 = xa7Var2.f1();
                ok4Var.a = xa7.B0(xa7Var2.k);
                ok4Var.b = f12;
                ji3Var.c0(wk4Var.p0.b(ok4Var), z3);
                return;
            }
            ji3Var.c0(false, z3);
        } else if (i2 == 1) {
            byte b2 = wk4Var.s;
            ((oo4) view).w = b2 - ((((int) Math.ceil(arrayList.size() / wk4Var.s)) * b2) - arrayList.size());
        }
    }

    @Override
    public final bh9 x(ViewGroup viewGroup, int i) {
        jk4 jk4Var;
        Context context = this.c;
        if (i != 0) {
            if (i != 2) {
                jk4Var = new jk4((byte) 1, context, this);
                jk4Var.setIsSingleCell(true);
                jk4Var.setViewType(2);
            } else {
                ?? sb5Var = new sb5(context, null);
                sb5Var.setBackgroundColor(vxb.v0(null, vxb.Y6, false) & (-218103809));
                jk4Var = sb5Var;
            }
        } else {
            ?? frameLayout = new FrameLayout(context);
            Paint paint = new Paint();
            frameLayout.n = paint;
            frameLayout.s = wkc.t0;
            frameLayout.r = true;
            paint.setColor(vxb.v0(null, vxb.ui, false));
            frameLayout.b = new xa7[6];
            frameLayout.a = new osa[6];
            frameLayout.c = new int[6];
            for (int i2 = 0; i2 < 6; i2++) {
                frameLayout.a[i2] = new osa(frameLayout, context);
                frameLayout.addView(frameLayout.a[i2]);
                frameLayout.a[i2].setVisibility(4);
                frameLayout.a[i2].setTag(Integer.valueOf(i2));
                frameLayout.a[i2].setOnClickListener(new jra(frameLayout, (byte) 1));
                frameLayout.a[i2].setOnLongClickListener(new yt(frameLayout, (byte) 17));
            }
            frameLayout.setDelegate(new pd3(this, (byte) 5));
            jk4Var = frameLayout;
        }
        return a37.h(jk4Var, jk4Var, -1, -2);
    }
}
