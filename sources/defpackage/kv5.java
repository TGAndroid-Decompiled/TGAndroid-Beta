package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
public final class kv5 extends qa9 {
    public ArrayList c = new ArrayList();
    public ArrayList d = new ArrayList();
    public final jz9 e;
    public int f;
    public Runnable h;
    public final ov5 n;

    public kv5(ov5 ov5Var) {
        this.n = ov5Var;
        jz9 jz9Var = new jz9(false);
        this.e = jz9Var;
        jz9Var.a = new n25(this, (byte) 14);
    }

    @Override
    public final boolean D(ub9 ub9Var) {
        if (ub9Var.f == 1) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        int size = this.c.size();
        jz9 jz9Var = this.e;
        int size2 = jz9Var.d.size();
        int size3 = jz9Var.e.size();
        int i = size + size2;
        if (size3 != 0) {
            i += size3 + 1;
        }
        int i2 = i + 2;
        this.f = i2;
        return i2;
    }

    @Override
    public final int d(int i) {
        if (i == 0) {
            return 2;
        }
        if (i == this.f - 1) {
            return 4;
        }
        if (i - 1 != this.e.d.size() + this.c.size()) {
            return 1;
        }
        return 0;
    }

    @Override
    public final void t(defpackage.ub9 r12, int r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kv5.t(ub9, int):void");
    }

    @Override
    public final ub9 x(ViewGroup viewGroup, int i) {
        View view;
        int i2;
        Context context = viewGroup.getContext();
        if (i != 1) {
            if (i != 2) {
                if (i != 4) {
                    ?? frameLayout = new FrameLayout(context);
                    vsb.h(xrb.e7, null, frameLayout);
                    Drawable drawable = frameLayout.getResources().getDrawable(2131232742);
                    frameLayout.a = drawable;
                    vsb.x(frameLayout, drawable, xrb.Qi, null, PorterDuff.Mode.MULTIPLY);
                    TextView textView = new TextView(frameLayout.getContext());
                    frameLayout.b = textView;
                    ls2.s(textView, 1, 14.0f);
                    vsb.X(textView, xrb.Ri, null);
                    int i3 = 3;
                    if (xd6.a0) {
                        i2 = 5;
                    } else {
                        i2 = 3;
                    }
                    textView.setGravity(i2 | 16);
                    if (xd6.a0) {
                        i3 = 5;
                    }
                    frameLayout.addView(textView, rwe.d(-1, -1.0f, i3 | 48, 16.0f, 0.0f, 16.0f, 0.0f));
                    view = frameLayout;
                } else {
                    view = new View(context);
                }
            } else {
                view = new tb((byte) 18, context, this);
            }
        } else {
            view = new df5(context, 1, 0, false);
        }
        return new ub9(view);
    }
}
