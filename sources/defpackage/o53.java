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
public final class o53 extends FrameLayout implements qrb {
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
    public final p53 x;

    public o53(p53 p53Var, Context context) {
        super(context);
        this.x = p53Var;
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
        int M = hl.M(7.0f);
        rect.bottom = M;
        rect.right = M;
        rect.top = M;
        rect.left = M;
        int i = xrb.Ke;
        trb trbVar = p53Var.t;
        vsb.x(this, mutate, i, trbVar, PorterDuff.Mode.MULTIPLY);
        if (p53Var.z == 2) {
            paint.setColor(fn2.f(0.13f, -16777216, -1));
        } else {
            paint.setColor(xrb.v0(xrb.G8, trbVar));
        }
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o53.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        p53 p53Var = this.x;
        w79 w79Var = p53Var.n;
        if (p53Var.z != 1 && (w79Var == null || w79Var.getDelegate() == null || !w79Var.getDelegate().q())) {
            return;
        }
        p53Var.m.g0.invalidate();
    }

    @Override
    public final void onMeasure(int r8, int r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o53.onMeasure(int, int):void");
    }

    @Override
    public final void updateColors() {
        Paint paint;
        try {
            p53 p53Var = this.x;
            if (p53Var.z != 2 && (paint = this.c) != null) {
                paint.setColor(xrb.v0(xrb.G8, p53Var.t));
                invalidate();
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
