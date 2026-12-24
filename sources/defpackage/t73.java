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
public final class t73 extends FrameLayout implements h0c {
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
    public final u73 x;

    public t73(u73 u73Var, Context context) {
        super(context);
        this.x = u73Var;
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
        int M = bm.M(7.0f);
        rect.bottom = M;
        rect.right = M;
        rect.top = M;
        rect.left = M;
        int i = p0c.Ee;
        k0c k0cVar = u73Var.t;
        r1c.x(this, mutate, i, k0cVar, PorterDuff.Mode.MULTIPLY);
        if (u73Var.z == 2) {
            paint.setColor(fp2.f(0.13f, -16777216, -1));
        } else {
            paint.setColor(p0c.u0(p0c.A8, k0cVar));
        }
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t73.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        u73 u73Var = this.x;
        hf9 hf9Var = u73Var.n;
        if (u73Var.z != 1 && (hf9Var == null || hf9Var.getDelegate() == null || !hf9Var.getDelegate().B())) {
            return;
        }
        u73Var.m.g0.invalidate();
    }

    @Override
    public final void onMeasure(int r8, int r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t73.onMeasure(int, int):void");
    }

    @Override
    public final void updateColors() {
        Paint paint;
        try {
            u73 u73Var = this.x;
            if (u73Var.z != 2 && (paint = this.c) != null) {
                paint.setColor(p0c.u0(p0c.A8, u73Var.t));
                invalidate();
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
