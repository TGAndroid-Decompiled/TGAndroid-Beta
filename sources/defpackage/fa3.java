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
public final class fa3 extends FrameLayout implements e8c {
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
    public final ga3 x;

    public fa3(ga3 ga3Var, Context context) {
        super(context);
        this.x = ga3Var;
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
        Drawable mutate = context.getDrawable(2131232704).mutate();
        this.a = mutate;
        int M = cn.M(7.0f);
        rect.bottom = M;
        rect.right = M;
        rect.top = M;
        rect.left = M;
        int i = l8c.Ee;
        h8c h8cVar = ga3Var.t;
        n9c.x(this, mutate, i, h8cVar, PorterDuff.Mode.MULTIPLY);
        if (ga3Var.z == 2) {
            paint.setColor(or2.f(0.13f, -16777216, -1));
        } else {
            paint.setColor(l8c.u0(l8c.A8, h8cVar));
        }
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fa3.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        ga3 ga3Var = this.x;
        bm9 bm9Var = ga3Var.n;
        if (ga3Var.z != 1 && (bm9Var == null || bm9Var.getDelegate() == null || !bm9Var.getDelegate().Q())) {
            return;
        }
        ga3Var.m.j0.invalidate();
    }

    @Override
    public final void onMeasure(int r8, int r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fa3.onMeasure(int, int):void");
    }

    @Override
    public final void updateColors() {
        Paint paint;
        try {
            ga3 ga3Var = this.x;
            if (ga3Var.z != 2 && (paint = this.c) != null) {
                paint.setColor(l8c.u0(l8c.A8, ga3Var.t));
                invalidate();
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
