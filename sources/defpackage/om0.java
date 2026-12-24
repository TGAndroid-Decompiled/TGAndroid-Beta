package defpackage;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderNode;
import android.os.Build;
public final class om0 extends r7e {
    public final float a = bm.O(0.55f);
    public final Outline b = new Outline();
    public final Rect c = new Rect();
    public final RenderNode d;
    public final RenderNode e;
    public final Paint f;
    public be6 g;
    public boolean h;
    public boolean i;
    public final RectF j;
    public final qm0 k;

    public om0(qm0 qm0Var) {
        this.k = qm0Var;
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
    public final void b(Canvas canvas, p55 p55Var) {
        qm0 qm0Var = this.k;
        pm0 pm0Var = qm0Var.S;
        if (!this.d.hasDisplayList() || this.h) {
            e();
        }
        int p1 = p0c.p1(this.d.getAlpha() * qm0Var.X, qm0Var.x);
        int alpha = Color.alpha(p1);
        Paint paint = this.f;
        if (alpha != 0) {
            paint.setShadowLayer(qm0Var.V, 0.0f, qm0Var.W, p1);
            pm0Var.d(canvas, paint, qm0Var.U);
        }
        int p12 = p0c.p1(this.d.getAlpha() * qm0Var.X, qm0Var.G);
        if (Color.alpha(p12) != 0) {
            paint.setShadowLayer(this.a, 0.0f, 0.0f, p12);
            pm0Var.d(canvas, paint, qm0Var.U);
        }
        Rect rect = pm0Var.m;
        canvas.save();
        if (pm0Var.e()) {
            canvas.clipPath(pm0Var.k);
        }
        canvas.translate(rect.left, rect.top);
        canvas.drawRenderNode(this.d);
        canvas.restore();
    }

    public final boolean c() {
        return this.d.hasDisplayList();
    }

    public final void d() {
        pm0 pm0Var = this.k.S;
        Rect rect = pm0Var.m;
        int width = rect.width();
        int height = rect.height();
        Rect rect2 = this.c;
        boolean z = false;
        rect2.set(0, 0, width, height);
        float[] fArr = pm0Var.b;
        Outline outline = this.b;
        qm0.l(outline, rect2, fArr);
        outline.setAlpha(1.0f);
        if (!rect.isEmpty()) {
            this.e.setPosition(0, 0, rect.width(), rect.height());
            this.d.setPosition(0, 0, rect.width(), rect.height());
            this.d.setOutline(outline);
            RenderNode renderNode = this.d;
            if (this.i && !pm0Var.e()) {
                z = true;
            }
            renderNode.setClipToOutline(z);
            this.h = true;
        }
    }

    public final void e() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.om0.e():void");
    }

    public final void f(float f) {
        this.d.setAlpha(f);
    }

    public final void g(boolean z) {
        boolean z2;
        this.i = z;
        RenderNode renderNode = this.d;
        if (z && !this.k.S.e()) {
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
                this.g = new be6(this.e);
            } else {
                this.g = null;
                this.e.setRenderEffect(null);
            }
            this.h = true;
        }
    }
}
