package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import java.util.HashMap;
import java.util.HashSet;
public final class g73 extends FrameLayout implements kvb {
    public final Drawable a;
    public final Rect b;
    public final Paint c;
    public final int[] d;
    public final HashMap e;
    public float f;
    public float h;
    public float n;
    public float r;
    public float s;
    private final Path w;
    public final h73 x;

    public g73(h73 h73Var, Context context) {
        super(context);
        this.x = h73Var;
        Rect rect = new Rect();
        this.b = rect;
        Paint paint = new Paint(1);
        this.c = paint;
        this.d = new int[4];
        this.e = new HashMap();
        this.f = 0.0f;
        this.h = 0.0f;
        this.n = 1.0f;
        this.r = 0.0f;
        this.s = 0.0f;
        this.w = new Path();
        Drawable mutate = context.getDrawable(2131232697).mutate();
        this.a = mutate;
        int M = ul.M(7.0f);
        rect.bottom = M;
        rect.right = M;
        rect.top = M;
        rect.left = M;
        int i = svb.Ke;
        nvb nvbVar = h73Var.t;
        qwb.x(this, mutate, i, nvbVar, PorterDuff.Mode.MULTIPLY);
        if (h73Var.z == 2) {
            paint.setColor(qo2.f(0.13f, -16777216, -1));
        } else {
            paint.setColor(svb.w0(svb.G8, nvbVar));
        }
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g73.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        h73 h73Var = this.x;
        ib9 ib9Var = h73Var.n;
        if (h73Var.z != 1 && (ib9Var == null || ib9Var.getDelegate() == null || !ib9Var.getDelegate().E())) {
            return;
        }
        h73Var.m.g0.invalidate();
    }

    @Override
    public final void onMeasure(int r8, int r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g73.onMeasure(int, int):void");
    }

    @Override
    public final void updateColors() {
        Paint paint;
        try {
            h73 h73Var = this.x;
            if (h73Var.z != 2 && (paint = this.c) != null) {
                paint.setColor(svb.w0(svb.G8, h73Var.t));
                invalidate();
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
