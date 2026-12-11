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
public final class k73 extends FrameLayout implements bwb {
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
    public final l73 x;

    public k73(l73 l73Var, Context context) {
        super(context);
        this.x = l73Var;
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
        Drawable mutate = context.getDrawable(2131232699).mutate();
        this.a = mutate;
        int M = am.M(7.0f);
        rect.bottom = M;
        rect.right = M;
        rect.top = M;
        rect.left = M;
        int i = jwb.Ke;
        ewb ewbVar = l73Var.t;
        hxb.x(this, mutate, i, ewbVar, PorterDuff.Mode.MULTIPLY);
        if (l73Var.z == 2) {
            paint.setColor(vo2.f(0.13f, -16777216, -1));
        } else {
            paint.setColor(jwb.w0(jwb.G8, ewbVar));
        }
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k73.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        l73 l73Var = this.x;
        ec9 ec9Var = l73Var.n;
        if (l73Var.z != 1 && (ec9Var == null || ec9Var.getDelegate() == null || !ec9Var.getDelegate().y())) {
            return;
        }
        l73Var.m.g0.invalidate();
    }

    @Override
    public final void onMeasure(int r8, int r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k73.onMeasure(int, int):void");
    }

    @Override
    public final void updateColors() {
        Paint paint;
        try {
            l73 l73Var = this.x;
            if (l73Var.z != 2 && (paint = this.c) != null) {
                paint.setColor(jwb.w0(jwb.G8, l73Var.t));
                invalidate();
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
