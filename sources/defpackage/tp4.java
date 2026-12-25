package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
public final class tp4 extends tn9 {
    public final Context c;
    public final vp4 d;

    public tp4(vp4 vp4Var, Context context) {
        this.d = vp4Var;
        this.c = context;
    }

    @Override
    public final boolean D(vo9 vo9Var) {
        return false;
    }

    @Override
    public final int b() {
        vp4 vp4Var = this.d;
        ArrayList arrayList = vp4Var.f;
        if (arrayList.isEmpty()) {
            return 0;
        }
        return ((int) Math.ceil(arrayList.size() / vp4Var.s)) + (!vp4Var.R ? 1 : 0);
    }

    @Override
    public final int d(int i) {
        vp4 vp4Var = this.d;
        if (i < ((int) Math.ceil(vp4Var.f.size() / vp4Var.s))) {
            return 0;
        }
        return 1;
    }

    @Override
    public final void t(vo9 vo9Var, int i) {
        boolean z;
        boolean z2;
        vp4 vp4Var = this.d;
        mp4 mp4Var = vp4Var.W;
        ArrayList arrayList = vp4Var.f;
        int i2 = vo9Var.f;
        View view = vo9Var.a;
        boolean z3 = true;
        if (i2 == 0) {
            e1b e1bVar = (e1b) view;
            e1bVar.setItemsCount(vp4Var.s);
            if (i == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            e1bVar.setIsFirst(z2);
            int i3 = 0;
            while (true) {
                byte b = vp4Var.s;
                if (i3 < b) {
                    int i4 = (b * i) + i3;
                    if (i4 < arrayList.size()) {
                        qh7 qh7Var = (qh7) arrayList.get(i4);
                        e1bVar.c(i3, arrayList.indexOf(qh7Var), qh7Var);
                        if (vp4Var.s0.r()) {
                            int i1 = qh7Var.i1();
                            mp4Var.a = qh7.E0(qh7Var.k);
                            mp4Var.b = i1;
                            e1bVar.b(i3, vp4Var.s0.b(mp4Var), true);
                        } else {
                            e1bVar.b(i3, false, true);
                        }
                    } else {
                        e1bVar.c(i3, i4, null);
                    }
                    i3++;
                } else {
                    e1bVar.requestLayout();
                    return;
                }
            }
        } else if (i2 == 3) {
            am3 am3Var = (am3) view;
            if (i != b() - 1) {
                z = true;
            } else {
                z = false;
            }
            am3Var.v2 = z;
            qh7 qh7Var2 = (qh7) arrayList.get(i);
            if (am3Var.getMessage() == null || am3Var.getMessage().i1() != qh7Var2.i1()) {
                z3 = false;
            }
            am3Var.R = vp4Var.t0;
            am3Var.b0(qh7.E0(qh7Var2.k), qh7Var2, qh7Var2.k.date, false, false);
            if (vp4Var.s0.r()) {
                int i12 = qh7Var2.i1();
                mp4Var.a = qh7.E0(qh7Var2.k);
                mp4Var.b = i12;
                am3Var.a0(vp4Var.s0.b(mp4Var), z3);
                return;
            }
            am3Var.a0(false, z3);
        } else if (i2 == 1) {
            byte b2 = vp4Var.s;
            ((nt4) view).w = b2 - ((((int) Math.ceil(arrayList.size() / vp4Var.s)) * b2) - arrayList.size());
        }
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        hp4 hp4Var;
        Context context = this.c;
        if (i != 0) {
            if (i != 2) {
                hp4Var = new hp4((byte) 1, context, this);
                hp4Var.setIsSingleCell(true);
                hp4Var.setViewType(2);
            } else {
                ?? rh5Var = new rh5(context, null);
                rh5Var.setBackgroundColor(d7c.v0(null, d7c.Y6, false) & (-218103809));
                hp4Var = rh5Var;
            }
        } else {
            ?? frameLayout = new FrameLayout(context);
            Paint paint = new Paint();
            frameLayout.n = paint;
            frameLayout.s = yuc.w0;
            frameLayout.r = true;
            paint.setColor(d7c.v0(null, d7c.ui, false));
            frameLayout.b = new qh7[6];
            frameLayout.a = new b1b[6];
            frameLayout.c = new int[6];
            for (int i2 = 0; i2 < 6; i2++) {
                frameLayout.a[i2] = new b1b(frameLayout, context);
                frameLayout.addView(frameLayout.a[i2]);
                frameLayout.a[i2].setVisibility(4);
                frameLayout.a[i2].setTag(Integer.valueOf(i2));
                frameLayout.a[i2].setOnClickListener(new usa(frameLayout, (byte) 4));
                frameLayout.a[i2].setOnLongClickListener(new av(frameLayout, (byte) 18));
            }
            frameLayout.setDelegate(new sp4(this, (byte) 0));
            hp4Var = frameLayout;
        }
        return jz6.h(hp4Var, hp4Var, -1, -2);
    }
}
