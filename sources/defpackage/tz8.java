package defpackage;

import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RecordingCanvas;
import android.graphics.RectF;
import android.graphics.RenderEffect;
import android.graphics.RenderNode;
import android.graphics.Shader;
import android.view.View;
public final class tz8 implements uz8 {
    public final float f;
    public final Paint i;
    public final RectF j;
    public final vz8 k;
    public final Paint a = new Paint(1);
    public final RenderNode b = new RenderNode("render");
    public final RenderNode c = new RenderNode("effectNotch");
    public final RenderNode d = new RenderNode("effect");
    public final RenderNode e = new RenderNode("blur");
    public final RectF g = new RectF();
    public final RectF h = new RectF();

    public tz8(vz8 vz8Var, float f) {
        BlendMode blendMode;
        this.k = vz8Var;
        Paint paint = new Paint();
        this.i = paint;
        this.j = new RectF();
        this.f = f;
        paint.setColor(-16777216);
        blendMode = BlendMode.SRC_IN;
        paint.setBlendMode(blendMode);
    }

    @Override
    public final void a(float f) {
        RenderNode renderNode = this.d;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        renderNode.setRenderEffect(RenderEffect.createBlurEffect(f, f, tileMode));
        this.c.setRenderEffect(RenderEffect.createBlurEffect(f, f, tileMode));
        this.a.setColorFilter(new ColorMatrixColorFilter(new float[]{1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 51.0f, -6375.0f}));
    }

    @Override
    public final void b(i48 i48Var, Canvas canvas) {
        Paint paint;
        float T1;
        float f;
        float f2;
        float f3;
        float f4;
        Paint paint2;
        Path path;
        Path path2;
        Path path3;
        Path path4;
        Path path5;
        Path path6;
        Path path7;
        Path path8;
        Path path9;
        Path path10;
        Path path11;
        Path path12;
        Path path13;
        Path path14;
        Path path15;
        Path path16;
        Path path17;
        Path path18;
        Path path19;
        Path path20;
        Path path21;
        Path path22;
        Path path23;
        Path path24;
        vz8 vz8Var = this.k;
        Paint paint3 = vz8Var.a;
        if (!canvas.isHardwareAccelerated()) {
            return;
        }
        RectF rectF = this.g;
        rectF.set(0.0f, 0.0f, vz8Var.getWidth(), vz8Var.getHeight());
        int childCount = vz8Var.getChildCount();
        RectF rectF2 = this.j;
        if (childCount > 0) {
            View childAt = vz8Var.getChildAt(0);
            float scaleX = childAt.getScaleX() * childAt.getWidth();
            float scaleY = childAt.getScaleY() * childAt.getHeight();
            float x = childAt.getX();
            float y = childAt.getY();
            rectF2.set(x, y, scaleX + x, scaleY + y);
            pr7 pr7Var = vz8Var.n;
            if (pr7Var != null) {
                rectF2.union(pr7Var.e);
            }
            rectF2.inset(-pl.M(20.0f), -pl.M(20.0f));
            rectF2.intersect(rectF);
            rectF2.top = 0.0f;
        } else {
            rectF2.set(rectF);
        }
        rectF2.bottom += pl.M(32.0f);
        int ceil = (int) Math.ceil(rectF2.width());
        int ceil2 = (int) Math.ceil(rectF2.height());
        float f5 = rectF2.left;
        float f6 = rectF2.top;
        this.b.setPosition(0, 0, ceil, ceil2);
        this.e.setPosition(0, 0, ceil, ceil2);
        this.d.setPosition(0, 0, ceil, ceil2);
        this.c.setPosition(0, 0, ceil, ceil2);
        float f7 = ceil;
        float f8 = ceil2;
        rectF2.set(0.0f, 0.0f, f7, f8);
        RecordingCanvas beginRecording = this.b.beginRecording();
        float f9 = -f5;
        float f10 = -f6;
        beginRecording.translate(f9, f10);
        int z1 = (int) ((1.0f - pl.z1(vz8Var.e, 0.5f, 1.0f)) * 255.0f);
        int b = yze.b(z1, 0, 255);
        ((vz8) i48Var.b).b(beginRecording);
        this.b.endRecording();
        float f11 = this.f;
        float z = en4.z(f11, 1.0f, 2.0f, a10.x(vz8Var.f, 0.5f, f11, (f11 / 4.0f) + 1.0f));
        RecordingCanvas beginRecording2 = this.e.beginRecording();
        float f12 = 1.0f / z;
        beginRecording2.scale(f12, f12, 0.0f, 0.0f);
        beginRecording2.drawRenderNode(this.b);
        this.e.endRecording();
        float f13 = f11 + 2.0f;
        RecordingCanvas beginRecording3 = this.d.beginRecording();
        float f14 = 1.0f / f13;
        beginRecording3.scale(f14, f14, 0.0f, 0.0f);
        Paint paint4 = this.i;
        if (b < 255) {
            beginRecording3.saveLayer(rectF2, null);
            beginRecording3.drawRenderNode(this.b);
            beginRecording3.drawRect(rectF2, paint4);
            beginRecording3.restore();
        }
        float M = pl.M(7.0f) * f13;
        float f15 = vz8Var.e;
        if (f15 < 0.5f) {
            paint = paint4;
            T1 = pl.T1(0.0f, M, f15 / 0.5f);
        } else {
            paint = paint4;
            T1 = pl.T1(M, 0.0f, (f15 - 0.5f) / 0.5f);
        }
        float f16 = T1;
        if (vz8Var.getChildCount() > 0) {
            View childAt2 = vz8Var.getChildAt(0);
            float scaleX2 = (((childAt2.getScaleX() * childAt2.getWidth()) / 2.0f) + childAt2.getX()) - f5;
            float scaleY2 = ((((childAt2.getScaleY() * childAt2.getHeight()) / 2.0f) + childAt2.getY()) + pl.M(32.0f)) - f6;
            float scaleX3 = childAt2.getScaleX() * (childAt2.getWidth() / 2.0f);
            path19 = vz8Var.b;
            path19.rewind();
            path20 = vz8Var.b;
            f2 = f16;
            f = f13;
            float f17 = scaleY2 - (0.70710677f * scaleX3);
            path20.moveTo(scaleX2 - scaleX3, f17);
            path21 = vz8Var.b;
            path21.lineTo(scaleX2, (scaleY2 - scaleX3) - (0.25f * f2));
            path22 = vz8Var.b;
            path22.lineTo(scaleX2 + scaleX3, f17);
            path23 = vz8Var.b;
            path23.close();
            path24 = vz8Var.b;
            beginRecording3.drawPath(path24, paint3);
        } else {
            f = f13;
            f2 = f16;
        }
        if (b > 0) {
            if (b != 255) {
                beginRecording3.saveLayerAlpha(rectF2, b);
            }
            beginRecording3.drawRenderNode(this.b);
            if (b != 255) {
                beginRecording3.restore();
            }
        }
        this.d.endRecording();
        RecordingCanvas beginRecording4 = this.c.beginRecording();
        beginRecording4.scale(f14, f14, 0.0f, 0.0f);
        if (vz8Var.n != null) {
            beginRecording4.translate(f9, f10);
            beginRecording4.translate(0.0f, pl.M(32.0f));
            pr7 pr7Var2 = vz8Var.n;
            if (pr7Var2.c) {
                float min = Math.min(pr7Var2.e.width(), vz8Var.n.e.height()) / 2.0f;
                RectF rectF3 = vz8Var.n.e;
                float width = rectF3.bottom - (rectF3.width() / 2.0f);
                beginRecording4.drawCircle(vz8Var.n.e.centerX(), width, min, paint3);
                path13 = vz8Var.b;
                path13.rewind();
                path14 = vz8Var.b;
                float f18 = f2 / 2.0f;
                path14.moveTo(vz8Var.n.e.centerX() - f18, width);
                path15 = vz8Var.b;
                path15.lineTo(vz8Var.n.e.centerX(), min + width + f2);
                path16 = vz8Var.b;
                path16.lineTo(vz8Var.n.e.centerX() + f18, width);
                path17 = vz8Var.b;
                path17.close();
                path18 = vz8Var.b;
                beginRecording4.drawPath(path18, paint3);
            } else if (pr7Var2.b) {
                beginRecording4.drawPath(pr7Var2.d, paint3);
            } else {
                float max = Math.max(pr7Var2.e.width(), vz8Var.n.e.height()) / 2.0f;
                RectF rectF4 = vz8Var.n.e;
                RectF rectF5 = this.h;
                rectF5.set(rectF4);
                beginRecording4.drawRoundRect(rectF5, max, max, paint3);
                path7 = vz8Var.b;
                path7.rewind();
                path8 = vz8Var.b;
                float f19 = f2 / 2.0f;
                path8.moveTo(rectF5.centerX() - f19, rectF5.bottom);
                path9 = vz8Var.b;
                path9.lineTo(rectF5.centerX(), rectF5.bottom + f2);
                path10 = vz8Var.b;
                path10.lineTo(rectF5.centerX() + f19, rectF5.bottom);
                path11 = vz8Var.b;
                path11.close();
                path12 = vz8Var.b;
                beginRecording4.drawPath(path12, paint3);
            }
            f3 = f7;
            f4 = z;
            paint2 = paint;
        } else {
            f3 = f7;
            f4 = z;
            paint2 = paint;
            beginRecording4.drawRect(0.0f, 0.0f, f3, pl.M(32.0f), paint3);
            path = vz8Var.b;
            path.rewind();
            path2 = vz8Var.b;
            path2.moveTo((f3 - f2) / 2.0f, pl.M(32.0f));
            path3 = vz8Var.b;
            path3.lineTo(f3 / 2.0f, pl.M(32.0f) + f2);
            path4 = vz8Var.b;
            path4.lineTo((f3 + f2) / 2.0f, pl.M(32.0f));
            path5 = vz8Var.b;
            path5.close();
            path6 = vz8Var.b;
            beginRecording4.drawPath(path6, paint3);
        }
        this.c.endRecording();
        canvas.save();
        canvas.translate(f5, f6 - pl.M(32.0f));
        pr7 pr7Var3 = vz8Var.n;
        if (pr7Var3 != null) {
            canvas.clipRect(0.0f, pr7Var3.e.top, f3, f8);
        }
        Paint paint5 = this.a;
        canvas.saveLayer(rectF2, paint5);
        float f20 = f;
        canvas.scale(f20, f20);
        canvas.drawRenderNode(this.c);
        canvas.drawRenderNode(this.d);
        canvas.restore();
        int b2 = yze.b((z1 * 3) / 4, 0, 255);
        if (b2 < 255) {
            canvas.saveLayer(rectF2, null);
            if (vz8Var.f != 0.0f) {
                canvas.saveLayer(rectF2, paint5);
                canvas.scale(f4, f4);
                canvas.drawRenderNode(this.e);
                canvas.restore();
            } else {
                canvas.drawRenderNode(this.b);
            }
            canvas.drawRect(rectF2, paint2);
            canvas.restore();
        }
        if (b2 > 0) {
            if (b2 != 255) {
                canvas.saveLayerAlpha(rectF2, b2);
            }
            if (vz8Var.f != 0.0f) {
                canvas.saveLayer(rectF2, paint5);
                canvas.scale(f4, f4);
                canvas.drawRenderNode(this.e);
                canvas.restore();
            } else {
                canvas.drawRenderNode(this.b);
            }
            if (b2 != 255) {
                canvas.restore();
            }
        }
        canvas.restore();
    }

    @Override
    public final void c(float f) {
        Shader.TileMode tileMode;
        int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
        RenderNode renderNode = this.e;
        if (i == 0) {
            renderNode.setRenderEffect(null);
            return;
        }
        float f2 = (f * this.k.d) / this.f;
        tileMode = Shader.TileMode.DECAL;
        renderNode.setRenderEffect(RenderEffect.createBlurEffect(f2, f2, tileMode));
    }

    @Override
    public final void d(int i, int i2) {
    }
}
