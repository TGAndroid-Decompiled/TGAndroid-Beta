package defpackage;

import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RecordingCanvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderNode;
public final class f95 extends aaf {
    public final RenderNode a = new RenderNode("glass-fade-content");
    public final RenderNode b = new RenderNode("glass-fade-overlay");
    public final Paint c;
    public final Paint d;
    public final Matrix e;
    public LinearGradient f;
    public int g;
    public int h;
    public int i;
    public final h95 j;

    public f95(h95 h95Var) {
        BlendMode blendMode;
        this.j = h95Var;
        Paint paint = new Paint();
        this.c = paint;
        this.d = new Paint(1);
        this.e = new Matrix();
        this.g = -1;
        this.h = -1;
        blendMode = BlendMode.DST_IN;
        paint.setBlendMode(blendMode);
    }

    @Override
    public final void a(Rect rect, RectF rectF) {
        int i;
        float f;
        float f2;
        int i2;
        int height;
        int i3;
        float f3;
        int i4;
        int i5;
        float f4;
        float f5;
        h95 h95Var = this.j;
        c95 c95Var = h95Var.h;
        if (c95Var != null && c95Var.g() && c95Var.e() > 0) {
            i = 1;
        } else {
            i = 0;
        }
        if (i != 0) {
            int e = c95Var.e();
            float f6 = i * e;
            f = h95.k(rectF.left, c95Var.f(), e) - f6;
            f2 = h95.k(rectF.top, c95Var.a(), e) - f6;
            i2 = e;
        } else {
            f = rectF.left;
            f2 = rectF.top;
            i2 = 1;
        }
        float f7 = f - rectF.left;
        float f8 = f2 - rectF.top;
        float f9 = i2;
        int ceil = ((int) Math.ceil((rectF.right - f) / f9)) + i;
        int ceil2 = ((int) Math.ceil((rectF.bottom - f2) / f9)) + i;
        int ceil3 = (int) Math.ceil(rect.width() / f9);
        int ceil4 = (int) Math.ceil(rect.height() / f9);
        boolean z = h95Var.w;
        Paint paint = this.c;
        if (!z && this.g == rect.width() && this.h == rect.height() && this.i == i2) {
            f3 = f2;
            i3 = i;
            f4 = f;
            i5 = ceil;
            i4 = ceil2;
            f5 = 0.0f;
        } else {
            int i6 = h95Var.y;
            if (i6 != 1 && i6 != 4) {
                height = rect.width();
            } else {
                height = rect.height();
            }
            float f10 = height;
            i95 i95Var = h95Var.H;
            i95Var.getClass();
            i3 = i;
            f3 = f2;
            i4 = ceil2;
            i5 = ceil;
            f4 = f;
            f5 = 0.0f;
            LinearGradient l = h95Var.l(i95Var, f10, 0.0f, -1, i2);
            this.f = l;
            paint.setShader(l);
            i95 i95Var2 = h95Var.I;
            i95Var2.getClass();
            LinearGradient l2 = h95Var.l(i95Var2, f10, 0.0f, h95Var.L, i2);
            this.b.setPosition(0, 0, ceil3, ceil4);
            this.b.setPivotX(0.0f);
            this.b.setPivotY(0.0f);
            this.b.setScaleX(f9);
            this.b.setScaleY(f9);
            Paint paint2 = this.d;
            paint2.setShader(l2);
            this.b.beginRecording().drawRect(0.0f, 0.0f, ceil3, ceil4, paint2);
            this.b.endRecording();
            paint2.setShader(null);
            this.g = rect.width();
            this.h = rect.height();
            this.i = i2;
        }
        Matrix matrix = this.e;
        matrix.setTranslate((-f7) / f9, (-f8) / f9);
        this.f.setLocalMatrix(matrix);
        this.a.setPosition(0, 0, i5, i4);
        this.a.setPivotX(f5);
        this.a.setPivotY(f5);
        this.a.setScaleX(f9);
        this.a.setScaleY(f9);
        this.a.setTranslationX(f7);
        this.a.setTranslationY(f8);
        RecordingCanvas beginRecording = this.a.beginRecording();
        float f11 = i5;
        float f12 = i4;
        beginRecording.saveLayer(0.0f, 0.0f, f11, f12, null);
        beginRecording.drawColor((h95Var.L & 16777215) | (-16777216));
        if (i3 != 0) {
            h95Var.h.d(f4, f3, i2, beginRecording, rectF);
        } else {
            beginRecording.save();
            beginRecording.translate(-rectF.left, -rectF.top);
            h95Var.f.t(rectF.left, rectF.top, rectF.right, rectF.bottom, beginRecording);
            beginRecording.restore();
        }
        beginRecording.drawRect(0.0f, 0.0f, f11, f12, paint);
        beginRecording.restore();
        this.a.endRecording();
        h95Var.w = false;
    }

    @Override
    public final void b() {
        this.a.discardDisplayList();
        this.b.discardDisplayList();
        this.g = -1;
    }

    @Override
    public final void c(Canvas canvas) {
        canvas.drawRenderNode(this.a);
        canvas.drawRenderNode(this.b);
    }

    @Override
    public final boolean d() {
        if (this.a.hasDisplayList() && this.b.hasDisplayList()) {
            return true;
        }
        return false;
    }

    @Override
    public final void e(float f) {
        this.a.setAlpha(f);
        this.b.setAlpha(f);
    }
}
