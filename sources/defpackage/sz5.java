package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
public final class sz5 extends cg9 {
    public ArrayList c = new ArrayList();
    public ArrayList d = new ArrayList();
    public final p4a e;
    public int f;
    public Runnable h;
    public final wz5 n;

    public sz5(wz5 wz5Var) {
        this.n = wz5Var;
        p4a p4aVar = new p4a(false);
        this.e = p4aVar;
        p4aVar.a = new z55(this, (byte) 15);
    }

    @Override
    public final boolean D(eh9 eh9Var) {
        if (eh9Var.f == 1) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        int size = this.c.size();
        p4a p4aVar = this.e;
        int size2 = p4aVar.d.size();
        int size3 = p4aVar.e.size();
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
    public final void t(defpackage.eh9 r12, int r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sz5.t(eh9, int):void");
    }

    @Override
    public final eh9 x(ViewGroup viewGroup, int i) {
        View view;
        int i2;
        Context context = viewGroup.getContext();
        if (i != 1) {
            if (i != 2) {
                if (i != 4) {
                    ?? frameLayout = new FrameLayout(context);
                    ezb.h(cyb.Y6, null, frameLayout);
                    Drawable drawable = frameLayout.getResources().getDrawable(2131232750);
                    frameLayout.a = drawable;
                    ezb.x(frameLayout, drawable, cyb.Ii, null, PorterDuff.Mode.MULTIPLY);
                    TextView textView = new TextView(frameLayout.getContext());
                    frameLayout.b = textView;
                    zu2.r(textView, 1, 14.0f);
                    ezb.X(textView, cyb.Ji, null);
                    int i3 = 3;
                    if (hi6.a0) {
                        i2 = 5;
                    } else {
                        i2 = 3;
                    }
                    textView.setGravity(i2 | 16);
                    if (hi6.a0) {
                        i3 = 5;
                    }
                    frameLayout.addView(textView, h3f.d(-1, -1.0f, i3 | 48, 16.0f, 0.0f, 16.0f, 0.0f));
                    view = frameLayout;
                } else {
                    view = new View(context);
                }
            } else {
                view = new wb((byte) 18, context, this);
            }
        } else {
            view = new jj5(context, 1, 0, false);
        }
        return new eh9(view);
    }
}
