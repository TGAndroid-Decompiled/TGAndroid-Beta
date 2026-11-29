package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
public final class cv5 extends t99 {
    public ArrayList c = new ArrayList();
    public ArrayList d = new ArrayList();
    public final ky9 e;
    public int f;
    public Runnable h;
    public final gv5 n;

    public cv5(gv5 gv5Var) {
        this.n = gv5Var;
        ky9 ky9Var = new ky9(false);
        this.e = ky9Var;
        ky9Var.a = new ux4(this, (byte) 18);
    }

    @Override
    public final boolean D(xa9 xa9Var) {
        if (xa9Var.f == 1) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        int size = this.c.size();
        ky9 ky9Var = this.e;
        int size2 = ky9Var.d.size();
        int size3 = ky9Var.e.size();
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
    public final void t(defpackage.xa9 r12, int r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cv5.t(xa9, int):void");
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        View view;
        int i2;
        Context context = viewGroup.getContext();
        if (i != 1) {
            if (i != 2) {
                if (i != 4) {
                    ?? frameLayout = new FrameLayout(context);
                    asb.h(brb.e7, null, frameLayout);
                    Drawable drawable = frameLayout.getResources().getDrawable(2131232740);
                    frameLayout.a = drawable;
                    asb.x(frameLayout, drawable, brb.Qi, null, PorterDuff.Mode.MULTIPLY);
                    TextView textView = new TextView(frameLayout.getContext());
                    frameLayout.b = textView;
                    ht2.t(textView, 1, 14.0f);
                    asb.X(textView, brb.Ri, null);
                    int i3 = 3;
                    if (nd6.a0) {
                        i2 = 5;
                    } else {
                        i2 = 3;
                    }
                    textView.setGravity(i2 | 16);
                    if (nd6.a0) {
                        i3 = 5;
                    }
                    frameLayout.addView(textView, dve.d(-1, -1.0f, i3 | 48, 16.0f, 0.0f, 16.0f, 0.0f));
                    view = frameLayout;
                } else {
                    view = new View(context);
                }
            } else {
                view = new tb((byte) 18, context, this);
            }
        } else {
            view = new ue5(context, 1, 0, false);
        }
        return new xa9(view);
    }
}
