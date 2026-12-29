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
public final class b73 extends FrameLayout implements rle {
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
    public final c73 x;

    public b73(c73 c73Var, Context context) {
        super(context);
        this.x = c73Var;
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
        int M = nm.M(7.0f);
        rect.bottom = M;
        rect.right = M;
        rect.top = M;
        rect.left = M;
        int i = yle.Ee;
        ule uleVar = c73Var.t;
        ane.x(this, mutate, i, uleVar, PorterDuff.Mode.MULTIPLY);
        if (c73Var.z == 2) {
            paint.setColor(so2.f(0.13f, -16777216, -1));
        } else {
            paint.setColor(yle.u0(yle.A8, uleVar));
        }
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b73.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        c73 c73Var = this.x;
        ne9 ne9Var = c73Var.n;
        if (c73Var.z != 1 && (ne9Var == null || ne9Var.getDelegate() == null || !ne9Var.getDelegate().n0())) {
            return;
        }
        c73Var.m.j0.invalidate();
    }

    @Override
    public final void onMeasure(int r8, int r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b73.onMeasure(int, int):void");
    }

    @Override
    public final void updateColors() {
        Paint paint;
        try {
            c73 c73Var = this.x;
            if (c73Var.z != 2 && (paint = this.c) != null) {
                paint.setColor(yle.u0(yle.A8, c73Var.t));
                invalidate();
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
