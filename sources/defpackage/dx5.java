package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
public final class dx5 extends lc9 {
    public ArrayList c = new ArrayList();
    public ArrayList d = new ArrayList();
    public final c1a e;
    public int f;
    public Runnable h;
    public final hx5 n;

    public dx5(hx5 hx5Var) {
        this.n = hx5Var;
        c1a c1aVar = new c1a(false);
        this.e = c1aVar;
        c1aVar.a = new o35(this, (byte) 15);
    }

    @Override
    public final boolean D(pd9 pd9Var) {
        if (pd9Var.f == 1) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        int size = this.c.size();
        c1a c1aVar = this.e;
        int size2 = c1aVar.d.size();
        int size3 = c1aVar.e.size();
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
    public final void t(defpackage.pd9 r12, int r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dx5.t(pd9, int):void");
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        View view;
        int i2;
        Context context = viewGroup.getContext();
        if (i != 1) {
            if (i != 2) {
                if (i != 4) {
                    ?? frameLayout = new FrameLayout(context);
                    vub.h(xtb.e7, null, frameLayout);
                    Drawable drawable = frameLayout.getResources().getDrawable(2131232743);
                    frameLayout.a = drawable;
                    vub.x(frameLayout, drawable, xtb.Qi, null, PorterDuff.Mode.MULTIPLY);
                    TextView textView = new TextView(frameLayout.getContext());
                    frameLayout.b = textView;
                    wt2.t(textView, 1, 14.0f);
                    vub.X(textView, xtb.Ri, null);
                    int i3 = 3;
                    if (pf6.a0) {
                        i2 = 5;
                    } else {
                        i2 = 3;
                    }
                    textView.setGravity(i2 | 16);
                    if (pf6.a0) {
                        i3 = 5;
                    }
                    frameLayout.addView(textView, tye.d(-1, -1.0f, i3 | 48, 16.0f, 0.0f, 16.0f, 0.0f));
                    view = frameLayout;
                } else {
                    view = new View(context);
                }
            } else {
                view = new tb((byte) 18, context, this);
            }
        } else {
            view = new vg5(context, 1, 0, false);
        }
        return new pd9(view);
    }
}
