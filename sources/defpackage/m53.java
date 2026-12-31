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
public final class m53 extends FrameLayout implements tue {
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
        Drawable mutate = context.getDrawable(2131232704).mutate();
        this.a = mutate;
        int M = pm.M(7.0f);
        rect.bottom = M;
        rect.right = M;
        rect.top = M;
        rect.left = M;
        int i = ave.Ee;
        wue wueVar = n53Var.t;
        bwe.x(this, mutate, i, wueVar, PorterDuff.Mode.MULTIPLY);
        if (n53Var.z == 2) {
            paint.setColor(en2.f(0.13f, -16777216, -1));
        } else {
            paint.setColor(ave.u0(ave.A8, wueVar));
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
        c99 c99Var = n53Var.n;
        if (n53Var.z != 1 && (c99Var == null || c99Var.getDelegate() == null || !c99Var.getDelegate().O1())) {
            return;
        }
        n53Var.m.j0.invalidate();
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
                paint.setColor(ave.u0(ave.A8, n53Var.t));
                invalidate();
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
