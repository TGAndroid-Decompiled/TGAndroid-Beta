package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
public final class qz5 extends zf9 {
    public ArrayList c = new ArrayList();
    public ArrayList d = new ArrayList();
    public final m4a e;
    public int f;
    public Runnable h;
    public final uz5 n;

    public qz5(uz5 uz5Var) {
        this.n = uz5Var;
        m4a m4aVar = new m4a(false);
        this.e = m4aVar;
        m4aVar.a = new x55(this, (byte) 15);
    }

    @Override
    public final boolean D(bh9 bh9Var) {
        if (bh9Var.f == 1) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        int size = this.c.size();
        m4a m4aVar = this.e;
        int size2 = m4aVar.d.size();
        int size3 = m4aVar.e.size();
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
    public final void t(defpackage.bh9 r12, int r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qz5.t(bh9, int):void");
    }

    @Override
    public final bh9 x(ViewGroup viewGroup, int i) {
        View view;
        int i2;
        Context context = viewGroup.getContext();
        if (i != 1) {
            if (i != 2) {
                if (i != 4) {
                    ?? frameLayout = new FrameLayout(context);
                    xyb.h(vxb.Y6, null, frameLayout);
                    Drawable drawable = frameLayout.getResources().getDrawable(2131232750);
                    frameLayout.a = drawable;
                    xyb.x(frameLayout, drawable, vxb.Ii, null, PorterDuff.Mode.MULTIPLY);
                    TextView textView = new TextView(frameLayout.getContext());
                    frameLayout.b = textView;
                    zu2.r(textView, 1, 14.0f);
                    xyb.X(textView, vxb.Ji, null);
                    int i3 = 3;
                    if (fi6.a0) {
                        i2 = 5;
                    } else {
                        i2 = 3;
                    }
                    textView.setGravity(i2 | 16);
                    if (fi6.a0) {
                        i3 = 5;
                    }
                    frameLayout.addView(textView, x2f.d(-1, -1.0f, i3 | 48, 16.0f, 0.0f, 16.0f, 0.0f));
                    view = frameLayout;
                } else {
                    view = new View(context);
                }
            } else {
                view = new wb((byte) 18, context, this);
            }
        } else {
            view = new hj5(context, 1, 0, false);
        }
        return new bh9(view);
    }
}
