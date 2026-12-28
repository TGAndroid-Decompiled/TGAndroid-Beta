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
public final class a73 extends FrameLayout implements tie {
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
    public final b73 x;

    public a73(b73 b73Var, Context context) {
        super(context);
        this.x = b73Var;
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
        int i = aje.Ee;
        wie wieVar = b73Var.t;
        cke.x(this, mutate, i, wieVar, PorterDuff.Mode.MULTIPLY);
        if (b73Var.z == 2) {
            paint.setColor(ro2.f(0.13f, -16777216, -1));
        } else {
            paint.setColor(aje.u0(aje.A8, wieVar));
        }
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a73.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        b73 b73Var = this.x;
        vc9 vc9Var = b73Var.n;
        if (b73Var.z != 1 && (vc9Var == null || vc9Var.getDelegate() == null || !vc9Var.getDelegate().n0())) {
            return;
        }
        b73Var.m.j0.invalidate();
    }

    @Override
    public final void onMeasure(int r8, int r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a73.onMeasure(int, int):void");
    }

    @Override
    public final void updateColors() {
        Paint paint;
        try {
            b73 b73Var = this.x;
            if (b73Var.z != 2 && (paint = this.c) != null) {
                paint.setColor(aje.u0(aje.A8, b73Var.t));
                invalidate();
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
