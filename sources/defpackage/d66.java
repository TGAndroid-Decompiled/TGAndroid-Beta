package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
public final class d66 extends tn9 {
    public ArrayList c = new ArrayList();
    public ArrayList d = new ArrayList();
    public final wca e;
    public int f;
    public Runnable h;
    public final h66 n;

    public d66(h66 h66Var) {
        this.n = h66Var;
        wca wcaVar = new wca(false);
        this.e = wcaVar;
        wcaVar.a = new w55(this, (byte) 19);
    }

    @Override
    public final boolean D(vo9 vo9Var) {
        if (vo9Var.f == 1) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        int size = this.c.size();
        wca wcaVar = this.e;
        int size2 = wcaVar.d.size();
        int size3 = wcaVar.e.size();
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
    public final void t(defpackage.vo9 r12, int r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d66.t(vo9, int):void");
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        View view;
        int i2;
        Context context = viewGroup.getContext();
        if (i != 1) {
            if (i != 2) {
                if (i != 4) {
                    ?? frameLayout = new FrameLayout(context);
                    f8c.h(d7c.Y6, null, frameLayout);
                    Drawable drawable = frameLayout.getResources().getDrawable(2131232755);
                    frameLayout.a = drawable;
                    f8c.x(frameLayout, drawable, d7c.Ii, null, PorterDuff.Mode.MULTIPLY);
                    TextView textView = new TextView(frameLayout.getContext());
                    frameLayout.b = textView;
                    yw2.t(textView, 1, 14.0f);
                    f8c.X(textView, d7c.Ji, null);
                    int i3 = 3;
                    if (uo6.a0) {
                        i2 = 5;
                    } else {
                        i2 = 3;
                    }
                    textView.setGravity(i2 | 16);
                    if (uo6.a0) {
                        i3 = 5;
                    }
                    frameLayout.addView(textView, eff.d(-1, -1.0f, i3 | 48, 16.0f, 0.0f, 16.0f, 0.0f));
                    view = frameLayout;
                } else {
                    view = new View(context);
                }
            } else {
                view = new wb((byte) 18, context, this);
            }
        } else {
            view = new ip5(context, 1, 0, false);
        }
        return new vo9(view);
    }
}
