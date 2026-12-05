package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
public final class mx5 extends sd9 {
    public ArrayList c = new ArrayList();
    public ArrayList d = new ArrayList();
    public final j2a e;
    public int f;
    public Runnable h;
    public final qx5 n;

    public mx5(qx5 qx5Var) {
        this.n = qx5Var;
        j2a j2aVar = new j2a(false);
        this.e = j2aVar;
        j2aVar.a = new x35(this, (byte) 15);
    }

    @Override
    public final boolean D(ue9 ue9Var) {
        if (ue9Var.f == 1) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        int size = this.c.size();
        j2a j2aVar = this.e;
        int size2 = j2aVar.d.size();
        int size3 = j2aVar.e.size();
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
    public final void t(defpackage.ue9 r12, int r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mx5.t(ue9, int):void");
    }

    @Override
    public final ue9 x(ViewGroup viewGroup, int i) {
        View view;
        int i2;
        Context context = viewGroup.getContext();
        if (i != 1) {
            if (i != 2) {
                if (i != 4) {
                    ?? frameLayout = new FrameLayout(context);
                    jwb.h(lvb.e7, null, frameLayout);
                    Drawable drawable = frameLayout.getResources().getDrawable(2131232747);
                    frameLayout.a = drawable;
                    jwb.x(frameLayout, drawable, lvb.Qi, null, PorterDuff.Mode.MULTIPLY);
                    TextView textView = new TextView(frameLayout.getContext());
                    frameLayout.b = textView;
                    zt2.s(textView, 1, 14.0f);
                    jwb.X(textView, lvb.Ri, null);
                    int i3 = 3;
                    if (ag6.a0) {
                        i2 = 5;
                    } else {
                        i2 = 3;
                    }
                    textView.setGravity(i2 | 16);
                    if (ag6.a0) {
                        i3 = 5;
                    }
                    frameLayout.addView(textView, j0f.d(-1, -1.0f, i3 | 48, 16.0f, 0.0f, 16.0f, 0.0f));
                    view = frameLayout;
                } else {
                    view = new View(context);
                }
            } else {
                view = new tb((byte) 18, context, this);
            }
        } else {
            view = new dh5(context, 1, 0, false);
        }
        return new ue9(view);
    }
}
