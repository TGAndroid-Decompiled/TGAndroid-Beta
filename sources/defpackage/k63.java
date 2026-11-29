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
public final class k63 extends FrameLayout implements tqb {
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
    public final l63 x;

    public k63(l63 l63Var, Context context) {
        super(context);
        this.x = l63Var;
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
        Drawable mutate = context.getDrawable(2131232690).mutate();
        this.a = mutate;
        int L = hm.L(7.0f);
        rect.bottom = L;
        rect.right = L;
        rect.top = L;
        rect.left = L;
        int i = brb.Ke;
        wqb wqbVar = l63Var.t;
        asb.x(this, mutate, i, wqbVar, PorterDuff.Mode.MULTIPLY);
        if (l63Var.z == 2) {
            paint.setColor(co2.f(0.13f, -16777216, -1));
        } else {
            paint.setColor(brb.v0(brb.G8, wqbVar));
        }
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k63.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        l63 l63Var = this.x;
        x69 x69Var = l63Var.n;
        if (l63Var.z != 1 && (x69Var == null || x69Var.getDelegate() == null || !x69Var.getDelegate().n())) {
            return;
        }
        l63Var.m.g0.invalidate();
    }

    @Override
    public final void onMeasure(int r8, int r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k63.onMeasure(int, int):void");
    }

    @Override
    public final void updateColors() {
        Paint paint;
        try {
            l63 l63Var = this.x;
            if (l63Var.z != 2 && (paint = this.c) != null) {
                paint.setColor(brb.v0(brb.G8, l63Var.t));
                invalidate();
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
