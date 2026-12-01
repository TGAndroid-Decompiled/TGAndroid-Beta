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
public final class j63 extends FrameLayout implements ssb {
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
    public final k63 x;

    public j63(k63 k63Var, Context context) {
        super(context);
        this.x = k63Var;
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
        Drawable mutate = context.getDrawable(2131232692).mutate();
        this.a = mutate;
        int M = gl.M(7.0f);
        rect.bottom = M;
        rect.right = M;
        rect.top = M;
        rect.left = M;
        int i = zsb.Ke;
        vsb vsbVar = k63Var.t;
        xtb.x(this, mutate, i, vsbVar, PorterDuff.Mode.MULTIPLY);
        if (k63Var.z == 2) {
            paint.setColor(yn2.f(0.13f, -16777216, -1));
        } else {
            paint.setColor(zsb.v0(zsb.G8, vsbVar));
        }
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j63.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        k63 k63Var = this.x;
        w89 w89Var = k63Var.n;
        if (k63Var.z != 1 && (w89Var == null || w89Var.getDelegate() == null || !w89Var.getDelegate().t())) {
            return;
        }
        k63Var.m.g0.invalidate();
    }

    @Override
    public final void onMeasure(int r8, int r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j63.onMeasure(int, int):void");
    }

    @Override
    public final void updateColors() {
        Paint paint;
        try {
            k63 k63Var = this.x;
            if (k63Var.z != 2 && (paint = this.c) != null) {
                paint.setColor(zsb.v0(zsb.G8, k63Var.t));
                invalidate();
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
