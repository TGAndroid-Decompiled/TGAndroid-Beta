package defpackage;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderNode;
import android.os.Build;
public final class jm0 extends z1e {
    public final float a = ul.O(0.55f);
    public final Outline b = new Outline();
    public final Rect c = new Rect();
    public final RenderNode d;
    public final RenderNode e;
    public final Paint f;
    public kb6 g;
    public boolean h;
    public boolean i;
    public final RectF j;
    public final lm0 k;

    public jm0(lm0 lm0Var) {
        this.k = lm0Var;
        RenderNode renderNode = new RenderNode("BlurredNode");
        this.d = renderNode;
        this.e = new RenderNode("BlurredFill");
        Paint paint = new Paint(1);
        this.f = paint;
        this.h = true;
        this.i = true;
        this.j = new RectF();
        renderNode.setClipToOutline(true);
        renderNode.setClipToBounds(true);
        paint.setColor(0);
    }

    @Override
    public final void a() {
        this.d.discardDisplayList();
        this.e.discardDisplayList();
        this.h = true;
    }

    @Override
    public final void b(Canvas canvas, l35 l35Var) {
        lm0 lm0Var = this.k;
        km0 km0Var = lm0Var.T;
        if (!this.d.hasDisplayList() || this.h) {
            e();
        }
        int r1 = svb.r1(this.d.getAlpha() * lm0Var.Z, lm0Var.x);
        int alpha = Color.alpha(r1);
        Paint paint = this.f;
        if (alpha != 0) {
            paint.setShadowLayer(lm0Var.W, lm0Var.X, lm0Var.Y, r1);
            km0Var.d(canvas, paint, lm0Var.V);
        }
        int r12 = svb.r1(this.d.getAlpha() * lm0Var.Z, lm0Var.G);
        if (Color.alpha(r12) != 0) {
            paint.setShadowLayer(this.a, 0.0f, 0.0f, r12);
            km0Var.d(canvas, paint, lm0Var.V);
        }
        Rect rect = km0Var.m;
        canvas.save();
        if (km0Var.e()) {
            canvas.clipPath(km0Var.k);
        }
        canvas.translate(rect.left, rect.top);
        canvas.drawRenderNode(this.d);
        canvas.restore();
    }

    public final boolean c() {
        return this.d.hasDisplayList();
    }

    public final void d() {
        km0 km0Var = this.k.T;
        Rect rect = km0Var.m;
        int width = rect.width();
        int height = rect.height();
        Rect rect2 = this.c;
        boolean z = false;
        rect2.set(0, 0, width, height);
        float[] fArr = km0Var.b;
        Outline outline = this.b;
        lm0.l(outline, rect2, fArr);
        outline.setAlpha(1.0f);
        if (!rect.isEmpty()) {
            this.e.setPosition(0, 0, rect.width(), rect.height());
            this.d.setPosition(0, 0, rect.width(), rect.height());
            this.d.setOutline(outline);
            RenderNode renderNode = this.d;
            if (this.i && !km0Var.e()) {
                z = true;
            }
            renderNode.setClipToOutline(z);
            this.h = true;
        }
    }

    public final void e() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jm0.e():void");
    }

    public final void f(float f) {
        this.d.setAlpha(f);
    }

    public final void g(boolean z) {
        boolean z2;
        this.i = z;
        RenderNode renderNode = this.d;
        if (z && !this.k.T.e()) {
            z2 = true;
        } else {
            z2 = false;
        }
        renderNode.setClipToOutline(z2);
    }

    public final void h(boolean z) {
        boolean z2;
        if (this.g != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z != z2 && Build.VERSION.SDK_INT >= 33) {
            if (z) {
                this.g = new kb6(this.e);
            } else {
                this.g = null;
                this.e.setRenderEffect(null);
            }
            this.h = true;
        }
    }
}
