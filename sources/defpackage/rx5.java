package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
public final class rx5 extends be9 {
    public ArrayList c = new ArrayList();
    public ArrayList d = new ArrayList();
    public final u2a e;
    public int f;
    public Runnable h;
    public final vx5 n;

    public rx5(vx5 vx5Var) {
        this.n = vx5Var;
        u2a u2aVar = new u2a(false);
        this.e = u2aVar;
        u2aVar.a = new d45(this, (byte) 15);
    }

    @Override
    public final boolean D(ef9 ef9Var) {
        if (ef9Var.f == 1) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        int size = this.c.size();
        u2a u2aVar = this.e;
        int size2 = u2aVar.d.size();
        int size3 = u2aVar.e.size();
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
    public final void t(defpackage.ef9 r12, int r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rx5.t(ef9, int):void");
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        View view;
        int i2;
        Context context = viewGroup.getContext();
        if (i != 1) {
            if (i != 2) {
                if (i != 4) {
                    ?? frameLayout = new FrameLayout(context);
                    qwb.h(svb.e7, null, frameLayout);
                    Drawable drawable = frameLayout.getResources().getDrawable(2131232747);
                    frameLayout.a = drawable;
                    qwb.x(frameLayout, drawable, svb.Oi, null, PorterDuff.Mode.MULTIPLY);
                    TextView textView = new TextView(frameLayout.getContext());
                    frameLayout.b = textView;
                    gu2.s(textView, 1, 14.0f);
                    qwb.X(textView, svb.Pi, null);
                    int i3 = 3;
                    if (fg6.a0) {
                        i2 = 5;
                    } else {
                        i2 = 3;
                    }
                    textView.setGravity(i2 | 16);
                    if (fg6.a0) {
                        i3 = 5;
                    }
                    frameLayout.addView(textView, n0f.d(-1, -1.0f, i3 | 48, 16.0f, 0.0f, 16.0f, 0.0f));
                    view = frameLayout;
                } else {
                    view = new View(context);
                }
            } else {
                view = new vb((byte) 18, context, this);
            }
        } else {
            view = new jh5(context, 1, 0, false);
        }
        return new ef9(view);
    }
}
