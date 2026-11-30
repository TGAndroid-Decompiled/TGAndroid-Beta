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
public final class m53 extends FrameLayout implements hqb {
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
    public final n53 x;

    public m53(n53 n53Var, Context context) {
        super(context);
        this.x = n53Var;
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
        int i = pqb.Ke;
        kqb kqbVar = n53Var.t;
        nrb.x(this, mutate, i, kqbVar, PorterDuff.Mode.MULTIPLY);
        if (n53Var.z == 2) {
            paint.setColor(en2.f(0.13f, -16777216, -1));
        } else {
            paint.setColor(pqb.v0(pqb.G8, kqbVar));
        }
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m53.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        n53 n53Var = this.x;
        q69 q69Var = n53Var.n;
        if (n53Var.z != 1 && (q69Var == null || q69Var.getDelegate() == null || !q69Var.getDelegate().n())) {
            return;
        }
        n53Var.m.g0.invalidate();
    }

    @Override
    public final void onMeasure(int r8, int r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m53.onMeasure(int, int):void");
    }

    @Override
    public final void updateColors() {
        Paint paint;
        try {
            n53 n53Var = this.x;
            if (n53Var.z != 2 && (paint = this.c) != null) {
                paint.setColor(pqb.v0(pqb.G8, n53Var.t));
                invalidate();
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
