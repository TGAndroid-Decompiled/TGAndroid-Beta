package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
public final class g66 extends to9 {
    public ArrayList c = new ArrayList();
    public ArrayList d = new ArrayList();
    public final wda e;
    public int f;
    public Runnable h;
    public final k66 n;

    public g66(k66 k66Var) {
        this.n = k66Var;
        wda wdaVar = new wda(false);
        this.e = wdaVar;
        wdaVar.a = new g75(this, (byte) 18);
    }

    @Override
    public final boolean D(vp9 vp9Var) {
        if (vp9Var.f == 1) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        int size = this.c.size();
        wda wdaVar = this.e;
        int size2 = wdaVar.d.size();
        int size3 = wdaVar.e.size();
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
    public final void t(defpackage.vp9 r12, int r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g66.t(vp9, int):void");
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        View view;
        int i2;
        Context context = viewGroup.getContext();
        if (i != 1) {
            if (i != 2) {
                if (i != 4) {
                    ?? frameLayout = new FrameLayout(context);
                    n9c.h(l8c.Y6, null, frameLayout);
                    Drawable drawable = frameLayout.getResources().getDrawable(2131232755);
                    frameLayout.a = drawable;
                    n9c.x(frameLayout, drawable, l8c.Ii, null, PorterDuff.Mode.MULTIPLY);
                    TextView textView = new TextView(frameLayout.getContext());
                    frameLayout.b = textView;
                    ax2.t(textView, 1, 14.0f);
                    n9c.X(textView, l8c.Ji, null);
                    int i3 = 3;
                    if (xo6.a0) {
                        i2 = 5;
                    } else {
                        i2 = 3;
                    }
                    textView.setGravity(i2 | 16);
                    if (xo6.a0) {
                        i3 = 5;
                    }
                    frameLayout.addView(textView, mgf.d(-1, -1.0f, i3 | 48, 16.0f, 0.0f, 16.0f, 0.0f));
                    view = frameLayout;
                } else {
                    view = new View(context);
                }
            } else {
                view = new wb((byte) 18, context, this);
            }
        } else {
            view = new mp5(context, 1, 0, false);
        }
        return new vp9(view);
    }
}
