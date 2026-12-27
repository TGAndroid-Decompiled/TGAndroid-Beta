package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.Premium.LimitPreviewView;
public final class qg6 extends View {
    public final LimitPreviewView H;
    Path a;
    public final CornerPathEffect b;
    public final TextPaint c;
    public StaticLayout d;
    public float e;
    public SpannableStringBuilder f;
    public final ArrayList h;
    public StaticLayout n;
    public boolean r;
    public float s;
    public boolean w;
    public final Paint x;
    public final Paint y;

    public qg6(LimitPreviewView limitPreviewView, Context context) {
        super(context);
        this.H = limitPreviewView;
        this.a = new Path();
        this.b = new CornerPathEffect(an.M(6.0f));
        TextPaint textPaint = new TextPaint(1);
        this.c = textPaint;
        this.h = new ArrayList();
        Paint paint = new Paint();
        this.x = paint;
        Paint paint2 = new Paint();
        this.y = paint2;
        textPaint.setTypeface(an.o());
        textPaint.setTextSize(an.M(22.0f));
        textPaint.setColor(-1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.OVERLAY));
    }

    public final void a() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i < arrayList.size()) {
                if (((pg6) arrayList.get(i)).f != null) {
                    return;
                }
                i++;
            } else {
                arrayList.clear();
                this.r = false;
                invalidate();
                return;
            }
        }
    }

    public final void b() {
        int measuredHeight = getMeasuredHeight() - an.M(8.0f);
        float measuredWidth = getMeasuredWidth() * this.s;
        float i = Utilities.i(an.M(8.0f) + measuredWidth, getMeasuredWidth(), 0.0f);
        float f = 10.0f;
        float i2 = Utilities.i(an.M(10.0f) + measuredWidth, getMeasuredWidth(), an.M(24.0f));
        if (this.s >= 0.7f) {
            f = 24.0f;
        }
        float i3 = Utilities.i(measuredWidth - an.M(f), getMeasuredWidth(), 0.0f);
        float i4 = Utilities.i(measuredWidth - an.M(8.0f), getMeasuredWidth(), 0.0f);
        this.a.rewind();
        float f2 = measuredHeight;
        float f3 = f2 - (f2 / 2.0f);
        this.a.moveTo(i3, f3 - an.M(2.0f));
        this.a.lineTo(i3, f2);
        this.a.lineTo(i4, f2);
        this.a.lineTo(measuredWidth, an.M(8.0f) + measuredHeight);
        if (this.s < 0.7f) {
            this.a.lineTo(i, f2);
        }
        this.a.lineTo(i2, f2);
        this.a.lineTo(i2, f3 - an.M(2.0f));
        this.a.close();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Paint e;
        int measuredHeight = getMeasuredHeight() - an.M(8.0f);
        LimitPreviewView limitPreviewView = this.H;
        Paint paint = limitPreviewView.O;
        if (limitPreviewView.N) {
            measuredHeight = getMeasuredHeight();
            a29.d().f(LimitPreviewView.a(limitPreviewView) - getX(), -getTop(), limitPreviewView.getMeasuredWidth(), limitPreviewView.getMeasuredHeight());
            RectF rectF = an.P;
            rectF.set(0.0f, an.M(3.0f), getMeasuredWidth(), measuredHeight - an.M(3.0f));
            float f = measuredHeight / 2.0f;
            a29 d = a29.d();
            Paint paint2 = d.c;
            if (paint2 == null) {
                paint2 = new Paint(1);
                d.c = paint2;
            }
            paint2.setColor(ord.v0(null, ord.xi, false));
            canvas.drawRoundRect(rectF, f, f, d.c);
        } else {
            if (this.w) {
                this.w = false;
                b();
            }
            a29.d().f(LimitPreviewView.a(limitPreviewView) - getX(), -getTop(), limitPreviewView.getMeasuredWidth(), limitPreviewView.getMeasuredHeight());
            RectF rectF2 = an.P;
            float f2 = measuredHeight;
            rectF2.set(0.0f, 0.0f, getMeasuredWidth(), f2);
            float f3 = f2 / 2.0f;
            boolean z = limitPreviewView.V;
            TextPaint textPaint = this.c;
            if (z) {
                e = paint;
            } else if (limitPreviewView.e()) {
                e = textPaint;
            } else {
                e = a29.d().e();
            }
            canvas.drawRoundRect(rectF2, f3, f3, e);
            Paint e2 = a29.d().e();
            CornerPathEffect cornerPathEffect = this.b;
            e2.setPathEffect(cornerPathEffect);
            if (limitPreviewView.e()) {
                textPaint.setPathEffect(cornerPathEffect);
            }
            Path path = this.a;
            if (!limitPreviewView.V) {
                if (limitPreviewView.e()) {
                    paint = textPaint;
                } else {
                    paint = a29.d().e();
                }
            }
            canvas.drawPath(path, paint);
            a29.d().e().setPathEffect(null);
            if (limitPreviewView.e()) {
                textPaint.setPathEffect(null);
            }
            if (limitPreviewView.h0) {
                invalidate();
            }
        }
        int i = measuredHeight;
        if (limitPreviewView.e()) {
            canvas.saveLayer(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), this.x, 31);
        }
        float measuredWidth = (getMeasuredWidth() - this.e) / 2.0f;
        float height = (i - this.d.getHeight()) / 2.0f;
        if (!this.r) {
            if (this.d != null) {
                canvas.save();
                canvas.translate(measuredWidth, height);
                this.d.draw(canvas);
                canvas.restore();
            }
        } else {
            canvas.save();
            canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight() - an.M(8.0f));
            if (this.n != null) {
                canvas.save();
                canvas.translate(measuredWidth, height);
                this.n.draw(canvas);
                canvas.restore();
            }
            int i2 = 0;
            while (true) {
                ArrayList arrayList = this.h;
                if (i2 >= arrayList.size()) {
                    break;
                }
                pg6 pg6Var = (pg6) arrayList.get(i2);
                canvas.save();
                boolean z2 = pg6Var.a;
                ArrayList arrayList2 = pg6Var.b;
                if (z2) {
                    canvas.translate(pg6Var.e + measuredWidth, ((i * pg6Var.c) + height) - ((1 - arrayList2.size()) * i));
                    for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                        canvas.translate(0.0f, -i);
                        ((StaticLayout) arrayList2.get(i3)).draw(canvas);
                    }
                } else {
                    boolean z3 = pg6Var.d;
                    float f4 = pg6Var.e;
                    float f5 = pg6Var.c;
                    float f6 = f4 + measuredWidth;
                    if (z3) {
                        canvas.translate(f6, (height - ((i * 10) * f5)) + ((10 - arrayList2.size()) * i));
                        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                            canvas.translate(0.0f, i);
                            ((StaticLayout) arrayList2.get(i4)).draw(canvas);
                        }
                    } else {
                        canvas.translate(f6, (((i * 10) * f5) + height) - ((10 - arrayList2.size()) * i));
                        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                            canvas.translate(0.0f, -i);
                            ((StaticLayout) arrayList2.get(i5)).draw(canvas);
                        }
                    }
                }
                canvas.restore();
                i2++;
            }
            canvas.restore();
        }
        if (limitPreviewView.e()) {
            canvas.restore();
            canvas.saveLayer(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), this.y, 31);
            canvas.drawRect(an.M(12.0f), an.M(10.0f), getMeasuredWidth() - an.M(12.0f), getMeasuredHeight() - an.M(10.0f), ((fr0) ((tg0) limitPreviewView.i0).b).D0(getX(), getY()));
            canvas.restore();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        SpannableStringBuilder spannableStringBuilder = this.f;
        TextPaint textPaint = this.c;
        this.e = ns5.h(spannableStringBuilder, textPaint);
        this.d = new StaticLayout(this.f, textPaint, an.M(12.0f) + ((int) this.e), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        this.e = 0.0f;
        int i3 = 0;
        while (true) {
            int lineCount = this.d.getLineCount();
            float f = this.e;
            if (i3 < lineCount) {
                this.e = Math.max(f, this.d.getLineWidth(i3));
                i3++;
            } else {
                setMeasuredDimension((int) (f + getPaddingRight() + getPaddingLeft()), an.M(8.0f) + an.M(44.0f));
                b();
                return;
            }
        }
    }

    @Override
    public final void setTranslationX(float f) {
        if (f != getTranslationX()) {
            super.setTranslationX(f);
            invalidate();
        }
    }
}
