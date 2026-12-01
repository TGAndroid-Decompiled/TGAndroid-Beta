package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
public final class jw5 extends sb9 {
    public ArrayList c = new ArrayList();
    public ArrayList d = new ArrayList();
    public final l0a e;
    public int f;
    public Runnable h;
    public final nw5 n;

    public jw5(nw5 nw5Var) {
        this.n = nw5Var;
        l0a l0aVar = new l0a(false);
        this.e = l0aVar;
        l0aVar.a = new u25(this, (byte) 15);
    }

    @Override
    public final boolean D(yc9 yc9Var) {
        if (yc9Var.f == 1) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        int size = this.c.size();
        l0a l0aVar = this.e;
        int size2 = l0aVar.d.size();
        int size3 = l0aVar.e.size();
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
    public final void t(defpackage.yc9 r12, int r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jw5.t(yc9, int):void");
    }

    @Override
    public final yc9 x(ViewGroup viewGroup, int i) {
        View view;
        int i2;
        Context context = viewGroup.getContext();
        if (i != 1) {
            if (i != 2) {
                if (i != 4) {
                    ?? frameLayout = new FrameLayout(context);
                    aub.h(ctb.e7, null, frameLayout);
                    Drawable drawable = frameLayout.getResources().getDrawable(2131232742);
                    frameLayout.a = drawable;
                    aub.x(frameLayout, drawable, ctb.Qi, null, PorterDuff.Mode.MULTIPLY);
                    TextView textView = new TextView(frameLayout.getContext());
                    frameLayout.b = textView;
                    et2.s(textView, 1, 14.0f);
                    aub.X(textView, ctb.Ri, null);
                    int i3 = 3;
                    if (ve6.a0) {
                        i2 = 5;
                    } else {
                        i2 = 3;
                    }
                    textView.setGravity(i2 | 16);
                    if (ve6.a0) {
                        i3 = 5;
                    }
                    frameLayout.addView(textView, uxe.d(-1, -1.0f, i3 | 48, 16.0f, 0.0f, 16.0f, 0.0f));
                    view = frameLayout;
                } else {
                    view = new View(context);
                }
            } else {
                view = new sb((byte) 18, context, this);
            }
        } else {
            view = new bg5(context, 1, 0, false);
        }
        return new yc9(view);
    }
}
