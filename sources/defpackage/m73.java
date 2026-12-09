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
public final class m73 extends FrameLayout implements fwb {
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
    public final n73 x;

    public m73(n73 n73Var, Context context) {
        super(context);
        this.x = n73Var;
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
        int M = bm.M(7.0f);
        rect.bottom = M;
        rect.right = M;
        rect.top = M;
        rect.left = M;
        int i = nwb.Ke;
        iwb iwbVar = n73Var.t;
        lxb.x(this, mutate, i, iwbVar, PorterDuff.Mode.MULTIPLY);
        if (n73Var.z == 2) {
            paint.setColor(vo2.f(0.13f, -16777216, -1));
        } else {
            paint.setColor(nwb.w0(nwb.G8, iwbVar));
        }
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m73.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        n73 n73Var = this.x;
        nc9 nc9Var = n73Var.n;
        if (n73Var.z != 1 && (nc9Var == null || nc9Var.getDelegate() == null || !nc9Var.getDelegate().t())) {
            return;
        }
        n73Var.m.g0.invalidate();
    }

    @Override
    public final void onMeasure(int r8, int r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m73.onMeasure(int, int):void");
    }

    @Override
    public final void updateColors() {
        Paint paint;
        try {
            n73 n73Var = this.x;
            if (n73Var.z != 2 && (paint = this.c) != null) {
                paint.setColor(nwb.w0(nwb.G8, n73Var.t));
                invalidate();
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
