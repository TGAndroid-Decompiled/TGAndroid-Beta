package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
public final class g06 extends ai9 {
    public ArrayList c = new ArrayList();
    public ArrayList d = new ArrayList();
    public final m6a e;
    public int f;
    public Runnable h;
    public final k06 n;

    public g06(k06 k06Var) {
        this.n = k06Var;
        m6a m6aVar = new m6a(false);
        this.e = m6aVar;
        m6aVar.a = new c45(this, (byte) 16);
    }

    @Override
    public final boolean D(cj9 cj9Var) {
        if (cj9Var.f == 1) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        int size = this.c.size();
        m6a m6aVar = this.e;
        int size2 = m6aVar.d.size();
        int size3 = m6aVar.e.size();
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
    public final void t(defpackage.cj9 r12, int r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g06.t(cj9, int):void");
    }

    @Override
    public final cj9 x(ViewGroup viewGroup, int i) {
        View view;
        int i2;
        Context context = viewGroup.getContext();
        if (i != 1) {
            if (i != 2) {
                if (i != 4) {
                    ?? frameLayout = new FrameLayout(context);
                    r1c.h(p0c.Y6, null, frameLayout);
                    Drawable drawable = frameLayout.getResources().getDrawable(2131232754);
                    frameLayout.a = drawable;
                    r1c.x(frameLayout, drawable, p0c.Ii, null, PorterDuff.Mode.MULTIPLY);
                    TextView textView = new TextView(frameLayout.getContext());
                    frameLayout.b = textView;
                    xu2.r(textView, 1, 14.0f);
                    r1c.X(textView, p0c.Ji, null);
                    int i3 = 3;
                    if (wi6.a0) {
                        i2 = 5;
                    } else {
                        i2 = 3;
                    }
                    textView.setGravity(i2 | 16);
                    if (wi6.a0) {
                        i3 = 5;
                    }
                    frameLayout.addView(textView, n6f.d(-1, -1.0f, i3 | 48, 16.0f, 0.0f, 16.0f, 0.0f));
                    view = frameLayout;
                } else {
                    view = new View(context);
                }
            } else {
                view = new wb((byte) 18, context, this);
            }
        } else {
            view = new xj5(context, 1, 0, false);
        }
        return new cj9(view);
    }
}
