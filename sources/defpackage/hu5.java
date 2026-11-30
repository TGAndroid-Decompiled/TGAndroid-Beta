package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
public final class hu5 extends k99 {
    public ArrayList c = new ArrayList();
    public ArrayList d = new ArrayList();
    public final cy9 e;
    public int f;
    public Runnable h;
    public final lu5 n;

    public hu5(lu5 lu5Var) {
        this.n = lu5Var;
        cy9 cy9Var = new cy9(false);
        this.e = cy9Var;
        cy9Var.a = new b15(this, (byte) 15);
    }

    @Override
    public final boolean D(na9 na9Var) {
        if (na9Var.f == 1) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        int size = this.c.size();
        cy9 cy9Var = this.e;
        int size2 = cy9Var.d.size();
        int size3 = cy9Var.e.size();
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
    public final void t(defpackage.na9 r12, int r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hu5.t(na9, int):void");
    }

    @Override
    public final na9 x(ViewGroup viewGroup, int i) {
        View view;
        int i2;
        Context context = viewGroup.getContext();
        if (i != 1) {
            if (i != 2) {
                if (i != 4) {
                    ?? frameLayout = new FrameLayout(context);
                    nrb.h(pqb.e7, null, frameLayout);
                    Drawable drawable = frameLayout.getResources().getDrawable(2131232742);
                    frameLayout.a = drawable;
                    nrb.x(frameLayout, drawable, pqb.Qi, null, PorterDuff.Mode.MULTIPLY);
                    TextView textView = new TextView(frameLayout.getContext());
                    frameLayout.b = textView;
                    ks2.t(textView, 1, 14.0f);
                    nrb.X(textView, pqb.Ri, null);
                    int i3 = 3;
                    if (sc6.a0) {
                        i2 = 5;
                    } else {
                        i2 = 3;
                    }
                    textView.setGravity(i2 | 16);
                    if (sc6.a0) {
                        i3 = 5;
                    }
                    frameLayout.addView(textView, que.d(-1, -1.0f, i3 | 48, 16.0f, 0.0f, 16.0f, 0.0f));
                    view = frameLayout;
                } else {
                    view = new View(context);
                }
            } else {
                view = new sb((byte) 18, context, this);
            }
        } else {
            view = new zd5(context, 1, 0, false);
        }
        return new na9(view);
    }
}
