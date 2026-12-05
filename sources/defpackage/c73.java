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
public final class c73 extends FrameLayout implements evb {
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
    public final d73 x;

    public c73(d73 d73Var, Context context) {
        super(context);
        this.x = d73Var;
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
        int M = pl.M(7.0f);
        rect.bottom = M;
        rect.right = M;
        rect.top = M;
        rect.left = M;
        int i = lvb.Ke;
        hvb hvbVar = d73Var.t;
        jwb.x(this, mutate, i, hvbVar, PorterDuff.Mode.MULTIPLY);
        if (d73Var.z == 2) {
            paint.setColor(mo2.f(0.13f, -16777216, -1));
        } else {
            paint.setColor(lvb.v0(lvb.G8, hvbVar));
        }
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c73.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        d73 d73Var = this.x;
        za9 za9Var = d73Var.n;
        if (d73Var.z != 1 && (za9Var == null || za9Var.getDelegate() == null || !za9Var.getDelegate().u())) {
            return;
        }
        d73Var.m.g0.invalidate();
    }

    @Override
    public final void onMeasure(int r8, int r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c73.onMeasure(int, int):void");
    }

    @Override
    public final void updateColors() {
        Paint paint;
        try {
            d73 d73Var = this.x;
            if (d73Var.z != 2 && (paint = this.c) != null) {
                paint.setColor(lvb.v0(lvb.G8, d73Var.t));
                invalidate();
            }
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
