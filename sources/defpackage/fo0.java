package defpackage;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderNode;
import android.os.Build;
public final class fo0 extends wge {
    public final float a = cn.O(0.55f);
    public final Outline b = new Outline();
    public final Rect c = new Rect();
    public final RenderNode d;
    public final RenderNode e;
    public final Paint f;
    public ak6 g;
    public boolean h;
    public boolean i;
    public final RectF j;
    public final ho0 k;

    public fo0(ho0 ho0Var) {
        this.k = ho0Var;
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
    public final void b(Canvas canvas, ab5 ab5Var) {
        ho0 ho0Var = this.k;
        go0 go0Var = ho0Var.V;
        if (!this.d.hasDisplayList() || this.h) {
            e();
        }
        int q1 = d7c.q1(this.d.getAlpha() * ho0Var.a0, ho0Var.x);
        int alpha = Color.alpha(q1);
        Paint paint = this.f;
        if (alpha != 0) {
            paint.setShadowLayer(ho0Var.Y, 0.0f, ho0Var.Z, q1);
            go0Var.d(canvas, paint, ho0Var.X);
        }
        int q12 = d7c.q1(this.d.getAlpha() * ho0Var.a0, ho0Var.J);
        if (Color.alpha(q12) != 0) {
            paint.setShadowLayer(this.a, 0.0f, 0.0f, q12);
            go0Var.d(canvas, paint, ho0Var.X);
        }
        Rect rect = go0Var.m;
        canvas.save();
        if (go0Var.e()) {
            canvas.clipPath(go0Var.k);
        }
        canvas.translate(rect.left, rect.top);
        canvas.drawRenderNode(this.d);
        canvas.restore();
    }

    public final boolean c() {
        return this.d.hasDisplayList();
    }

    public final void d() {
        go0 go0Var = this.k.V;
        Rect rect = go0Var.m;
        int width = rect.width();
        int height = rect.height();
        Rect rect2 = this.c;
        boolean z = false;
        rect2.set(0, 0, width, height);
        float[] fArr = go0Var.b;
        Outline outline = this.b;
        ho0.l(outline, rect2, fArr);
        outline.setAlpha(1.0f);
        if (!rect.isEmpty()) {
            this.e.setPosition(0, 0, rect.width(), rect.height());
            this.d.setPosition(0, 0, rect.width(), rect.height());
            this.d.setOutline(outline);
            RenderNode renderNode = this.d;
            if (this.i && !go0Var.e()) {
                z = true;
            }
            renderNode.setClipToOutline(z);
            this.h = true;
        }
    }

    public final void e() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fo0.e():void");
    }

    public final void f(float f) {
        this.d.setAlpha(f);
    }

    public final void g(boolean z) {
        boolean z2;
        this.i = z;
        RenderNode renderNode = this.d;
        if (z && !this.k.V.e()) {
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
                this.g = new ak6(this.e);
            } else {
                this.g = null;
                this.e.setRenderEffect(null);
            }
            this.h = true;
        }
    }
}
