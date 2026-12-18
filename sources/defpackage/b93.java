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
public final class b93 extends FrameLayout implements c6c {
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
    public final c93 x;

    public b93(c93 c93Var, Context context) {
        super(context);
        this.x = c93Var;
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
        Drawable mutate = context.getDrawable(2131232703).mutate();
        this.a = mutate;
        int M = cm.M(7.0f);
        rect.bottom = M;
        rect.right = M;
        rect.top = M;
        rect.left = M;
        int i = j6c.Ee;
        f6c f6cVar = c93Var.t;
        m7c.x(this, mutate, i, f6cVar, PorterDuff.Mode.MULTIPLY);
        if (c93Var.z == 2) {
            paint.setColor(lq2.f(0.13f, -16777216, -1));
        } else {
            paint.setColor(j6c.u0(j6c.A8, f6cVar));
        }
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b93.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        c93 c93Var = this.x;
        hk9 hk9Var = c93Var.n;
        if (c93Var.z != 1 && (hk9Var == null || hk9Var.getDelegate() == null || !hk9Var.getDelegate().S())) {
            return;
        }
        c93Var.m.j0.invalidate();
    }

    @Override
    public final void onMeasure(int r8, int r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b93.onMeasure(int, int):void");
    }

    @Override
    public final void updateColors() {
        Paint paint;
        try {
            c93 c93Var = this.x;
            if (c93Var.z != 2 && (paint = this.c) != null) {
                paint.setColor(j6c.u0(j6c.A8, c93Var.t));
                invalidate();
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
