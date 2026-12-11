package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
public final class uy5 extends xe9 {
    public ArrayList c = new ArrayList();
    public ArrayList d = new ArrayList();
    public final g3a e;
    public int f;
    public Runnable h;
    public final yy5 n;

    public uy5(yy5 yy5Var) {
        this.n = yy5Var;
        g3a g3aVar = new g3a(false);
        this.e = g3aVar;
        g3aVar.a = new c35(this, (byte) 16);
    }

    @Override
    public final boolean D(zf9 zf9Var) {
        if (zf9Var.f == 1) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        int size = this.c.size();
        g3a g3aVar = this.e;
        int size2 = g3aVar.d.size();
        int size3 = g3aVar.e.size();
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
    public final void t(defpackage.zf9 r12, int r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uy5.t(zf9, int):void");
    }

    @Override
    public final zf9 x(ViewGroup viewGroup, int i) {
        View view;
        int i2;
        Context context = viewGroup.getContext();
        if (i != 1) {
            if (i != 2) {
                if (i != 4) {
                    ?? frameLayout = new FrameLayout(context);
                    hxb.h(jwb.e7, null, frameLayout);
                    Drawable drawable = frameLayout.getResources().getDrawable(2131232750);
                    frameLayout.a = drawable;
                    hxb.x(frameLayout, drawable, jwb.Oi, null, PorterDuff.Mode.MULTIPLY);
                    TextView textView = new TextView(frameLayout.getContext());
                    frameLayout.b = textView;
                    ku2.s(textView, 1, 14.0f);
                    hxb.X(textView, jwb.Pi, null);
                    int i3 = 3;
                    if (jh6.a0) {
                        i2 = 5;
                    } else {
                        i2 = 3;
                    }
                    textView.setGravity(i2 | 16);
                    if (jh6.a0) {
                        i3 = 5;
                    }
                    frameLayout.addView(textView, b1f.d(-1, -1.0f, i3 | 48, 16.0f, 0.0f, 16.0f, 0.0f));
                    view = frameLayout;
                } else {
                    view = new View(context);
                }
            } else {
                view = new vb((byte) 18, context, this);
            }
        } else {
            view = new mi5(context, 1, 0, false);
        }
        return new zf9(view);
    }
}
