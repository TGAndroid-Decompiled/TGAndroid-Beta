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
public final class da3 extends FrameLayout implements w6c {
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
    public final ea3 x;

    public da3(ea3 ea3Var, Context context) {
        super(context);
        this.x = ea3Var;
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
        int i = d7c.Ee;
        z6c z6cVar = ea3Var.t;
        f8c.x(this, mutate, i, z6cVar, PorterDuff.Mode.MULTIPLY);
        if (ea3Var.z == 2) {
            paint.setColor(mr2.f(0.13f, -16777216, -1));
        } else {
            paint.setColor(d7c.u0(d7c.A8, z6cVar));
        }
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.da3.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        ea3 ea3Var = this.x;
        bl9 bl9Var = ea3Var.n;
        if (ea3Var.z != 1 && (bl9Var == null || bl9Var.getDelegate() == null || !bl9Var.getDelegate().Q())) {
            return;
        }
        ea3Var.m.j0.invalidate();
    }

    @Override
    public final void onMeasure(int r8, int r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.da3.onMeasure(int, int):void");
    }

    @Override
    public final void updateColors() {
        Paint paint;
        try {
            ea3 ea3Var = this.x;
            if (ea3Var.z != 2 && (paint = this.c) != null) {
                paint.setColor(d7c.u0(d7c.A8, ea3Var.t));
                invalidate();
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
