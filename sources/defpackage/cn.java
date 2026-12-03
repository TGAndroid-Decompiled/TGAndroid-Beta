package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.text.StaticLayout;
import android.text.TextPaint;
import java.util.ArrayList;
public abstract class cn extends Drawable {
    public final TextPaint a;
    public TextPaint b;
    public StaticLayout c;
    public CharSequence d;
    public final ArrayList e;
    public final ArrayList f;
    private final Path g;
    public final RectF h;
    public final short i;
    public final byte j;
    public final short k;
    public final float l;
    public final float m;
    public final k63 n;
    public int o;

    public cn() {
        TextPaint textPaint = new TextPaint(1);
        this.a = textPaint;
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.g = new Path();
        this.h = new RectF();
        this.i = (short) 260;
        this.j = (byte) 14;
        this.k = (short) 300;
        this.l = 0.18f;
        this.m = 0.18f;
        this.n = k63.h;
        this.o = 255;
        textPaint.setTextSize(pl.M(16.0f));
    }

    public final void a(ArrayList arrayList, StaticLayout staticLayout, CharSequence charSequence, int i, int i2, Class cls, boolean z) {
        float primaryHorizontal;
        int lineForOffset = staticLayout.getLineForOffset(i);
        int lineForOffset2 = staticLayout.getLineForOffset(Math.max(i, i2 - 1));
        for (int i3 = lineForOffset; i3 <= lineForOffset2; i3++) {
            int max = Math.max(i, staticLayout.getLineStart(i3));
            int min = Math.min(i2, staticLayout.getLineEnd(i3));
            if (min > max) {
                this.g.reset();
                staticLayout.getSelectionPath(max, min, this.g);
                Path path = this.g;
                RectF rectF = this.h;
                path.computeBounds(rectF, true);
                if (rectF.width() <= 0.0f || rectF.height() <= 0.0f) {
                    float primaryHorizontal2 = staticLayout.getPrimaryHorizontal(max);
                    if (min >= staticLayout.getLineEnd(i3)) {
                        primaryHorizontal = staticLayout.getLineRight(i3);
                    } else {
                        primaryHorizontal = staticLayout.getPrimaryHorizontal(min);
                    }
                    rectF.set(Math.min(primaryHorizontal2, primaryHorizontal), staticLayout.getLineTop(i3), Math.max(primaryHorizontal2, primaryHorizontal), staticLayout.getLineBottom(i3));
                }
                if (rectF.width() > 0.0f && rectF.height() > 0.0f) {
                    arrayList.add(new bn(charSequence.subSequence(max, min).toString(), cls, i3, max, min, new RectF((float) Math.floor(rectF.left), staticLayout.getLineTop(i3), (float) Math.ceil(rectF.right), staticLayout.getLineBottom(i3)), z));
                }
            }
        }
    }

    public final void b(Canvas canvas, StaticLayout staticLayout, RectF rectF, int i, float f, float f2, float f3, float f4, boolean z) {
        int max = Math.max(0, Math.min(255, Math.round(this.o * f4)));
        if (max <= 0) {
            return;
        }
        float f5 = f - (rectF.left + 0.0f);
        float f6 = rectF.top;
        float f7 = f2 - f6;
        if (i == 0) {
            f6 -= pl.M(4.0f);
        }
        int lineCount = staticLayout.getLineCount() - 1;
        float f8 = rectF.bottom;
        if (i == lineCount) {
            f8 += pl.M(4.0f);
        }
        canvas.save();
        canvas.translate(f5, f7);
        if (f3 != 1.0f) {
            canvas.scale(f3, f3, rectF.centerX() + 0.0f, rectF.centerY());
        }
        canvas.translate(0.0f, 0.0f);
        canvas.clipRect(rectF.left, f6, rectF.right, f8);
        if (max < 255) {
            if (z) {
                int saveLayerAlpha = canvas.saveLayerAlpha(rectF.left, f6, rectF.right, f8, max, 31);
                staticLayout.draw(canvas);
                canvas.restoreToCount(saveLayerAlpha);
            } else {
                TextPaint paint = staticLayout.getPaint();
                int alpha = paint.getAlpha();
                paint.setAlpha((max * alpha) / 255);
                staticLayout.draw(canvas);
                paint.setAlpha(alpha);
            }
        } else {
            staticLayout.draw(canvas);
        }
        canvas.restore();
    }

    public final float c(float f) {
        if (f <= 0.0f) {
            return 0.0f;
        }
        if (f >= 1.0f) {
            return 1.0f;
        }
        k63 k63Var = this.n;
        if (k63Var == null) {
            return f;
        }
        return k63Var.getInterpolation(f);
    }

    public final boolean d() {
        if (!this.f.isEmpty()) {
            return true;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.e;
            if (i >= arrayList.size()) {
                return false;
            }
            if (((bn) arrayList.get(i)).a(uptimeMillis)) {
                return true;
            }
            i++;
        }
    }

    @Override
    public final void draw(android.graphics.Canvas r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cn.draw(android.graphics.Canvas):void");
    }

    public final void e() {
        this.c = null;
        this.d = null;
        this.e.clear();
        this.f.clear();
    }

    public final void f(android.text.StaticLayout r52, boolean r53) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cn.f(android.text.StaticLayout, boolean):void");
    }

    @Override
    public final int getAlpha() {
        return this.o;
    }

    @Override
    public final int getOpacity() {
        return -3;
    }

    @Override
    public final void setAlpha(int i) {
        this.o = Math.max(0, Math.min(255, i));
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
        this.a.setColorFilter(colorFilter);
    }
}
