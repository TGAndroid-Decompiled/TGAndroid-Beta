package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
public final class tk4 extends ai9 {
    public final Context c;
    public final vk4 d;

    public tk4(vk4 vk4Var, Context context) {
        this.d = vk4Var;
        this.c = context;
    }

    @Override
    public final boolean D(cj9 cj9Var) {
        return false;
    }

    @Override
    public final int b() {
        vk4 vk4Var = this.d;
        ArrayList arrayList = vk4Var.f;
        if (arrayList.isEmpty()) {
            return 0;
        }
        return ((int) Math.ceil(arrayList.size() / vk4Var.s)) + (!vk4Var.O ? 1 : 0);
    }

    @Override
    public final int d(int i) {
        vk4 vk4Var = this.d;
        if (i < ((int) Math.ceil(vk4Var.f.size() / vk4Var.s))) {
            return 0;
        }
        return 1;
    }

    @Override
    public final void t(cj9 cj9Var, int i) {
        boolean z;
        boolean z2;
        vk4 vk4Var = this.d;
        nk4 nk4Var = vk4Var.T;
        ArrayList arrayList = vk4Var.f;
        int i2 = cj9Var.f;
        View view = cj9Var.a;
        boolean z3 = true;
        if (i2 == 0) {
            oua ouaVar = (oua) view;
            ouaVar.setItemsCount(vk4Var.s);
            if (i == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            ouaVar.setIsFirst(z2);
            int i3 = 0;
            while (true) {
                byte b = vk4Var.s;
                if (i3 < b) {
                    int i4 = (b * i) + i3;
                    if (i4 < arrayList.size()) {
                        fc7 fc7Var = (fc7) arrayList.get(i4);
                        ouaVar.c(i3, arrayList.indexOf(fc7Var), fc7Var);
                        if (vk4Var.p0.m()) {
                            int i1 = fc7Var.i1();
                            nk4Var.a = fc7.E0(fc7Var.k);
                            nk4Var.b = i1;
                            ouaVar.b(i3, vk4Var.p0.b(nk4Var), true);
                        } else {
                            ouaVar.b(i3, false, true);
                        }
                    } else {
                        ouaVar.c(i3, i4, null);
                    }
                    i3++;
                } else {
                    ouaVar.requestLayout();
                    return;
                }
            }
        } else if (i2 == 3) {
            ii3 ii3Var = (ii3) view;
            if (i != b() - 1) {
                z = true;
            } else {
                z = false;
            }
            ii3Var.s2 = z;
            fc7 fc7Var2 = (fc7) arrayList.get(i);
            if (ii3Var.getMessage() == null || ii3Var.getMessage().i1() != fc7Var2.i1()) {
                z3 = false;
            }
            ii3Var.O = vk4Var.q0;
            ii3Var.c0(fc7.E0(fc7Var2.k), fc7Var2, fc7Var2.k.date, false, false);
            if (vk4Var.p0.m()) {
                int i12 = fc7Var2.i1();
                nk4Var.a = fc7.E0(fc7Var2.k);
                nk4Var.b = i12;
                ii3Var.b0(vk4Var.p0.b(nk4Var), z3);
                return;
            }
            ii3Var.b0(false, z3);
        } else if (i2 == 1) {
            byte b2 = vk4Var.s;
            ((po4) view).w = b2 - ((((int) Math.ceil(arrayList.size() / vk4Var.s)) * b2) - arrayList.size());
        }
    }

    @Override
    public final cj9 x(ViewGroup viewGroup, int i) {
        ik4 ik4Var;
        Context context = this.c;
        if (i != 0) {
            if (i != 2) {
                ik4Var = new ik4((byte) 1, context, this);
                ik4Var.setIsSingleCell(true);
                ik4Var.setViewType(2);
            } else {
                ?? ec5Var = new ec5(context, null);
                ec5Var.setBackgroundColor(p0c.v0(null, p0c.Y6, false) & (-218103809));
                ik4Var = ec5Var;
            }
        } else {
            ?? frameLayout = new FrameLayout(context);
            Paint paint = new Paint();
            frameLayout.n = paint;
            frameLayout.s = znc.t0;
            frameLayout.r = true;
            paint.setColor(p0c.v0(null, p0c.ui, false));
            frameLayout.b = new fc7[6];
            frameLayout.a = new lua[6];
            frameLayout.c = new int[6];
            for (int i2 = 0; i2 < 6; i2++) {
                frameLayout.a[i2] = new lua(frameLayout, context);
                frameLayout.addView(frameLayout.a[i2]);
                frameLayout.a[i2].setVisibility(4);
                frameLayout.a[i2].setTag(Integer.valueOf(i2));
                frameLayout.a[i2].setOnClickListener(new wsa(frameLayout, (byte) 2));
                frameLayout.a[i2].setOnLongClickListener(new yt(frameLayout, (byte) 17));
            }
            frameLayout.setDelegate(new d65(this));
            ik4Var = frameLayout;
        }
        return j47.h(ik4Var, ik4Var, -1, -2);
    }
}
