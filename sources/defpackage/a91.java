package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;
public final class a91 extends FrameLayout implements sa4 {
    public final byte a = 6;
    public Object b;
    public Object c;
    public Object d;

    public a91(rtb rtbVar, Context context, boolean z) {
        super(context);
        af0 af0Var = new af0(context);
        this.b = af0Var;
        af0Var.setRoundRadius(ol.M(23.0f));
        addView(af0Var, sye.d(46, 46.0f, 19, 21.0f, 6.0f, 0.0f, 6.0f));
        if (z) {
            addView(new ap2(context, rtbVar), sye.b(22.66f, 22.66f, 83, 48.66f, 0.0f, 0.0f, 3.6599998f));
        }
        TextView textView = new TextView(context);
        this.c = textView;
        np8.v(textView, 1, 16.0f);
        uub.X(textView, wtb.j5, rtbVar);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        addView(textView, sye.d(-1, -2.0f, 51, 80.0f, 7.0f, 0.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 14.0f);
        uub.X(textView2, wtb.z6, rtbVar);
        textView2.setSingleLine(true);
        textView2.setEllipsize(truncateAt);
        addView(textView2, sye.d(-1, -2.0f, 51, 80.0f, 30.33f, 0.0f, 0.0f));
    }

    @Override
    public final void D(int i, float f, float f2, ta4 ta4Var) {
        invalidate();
    }

    public final void a(TextView textView, boolean z) {
        float f;
        ta4 ta4Var = (ta4) this.c;
        CharSequence text = textView.getText();
        if (text != null) {
            f = textView.getPaint().measureText(text, 0, text.length());
        } else {
            f = 0.0f;
        }
        float M = f + ol.M(32.0f);
        if (z && ta4Var.f > 0.0f) {
            ta4Var.a(M);
            return;
        }
        ta4Var.c(M);
        invalidate();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        boolean z;
        float f;
        float f2;
        float f3;
        int i2;
        Canvas canvas2;
        float f4;
        float f5;
        switch (this.a) {
            case 3:
                Paint paint = (Paint) this.b;
                lg5 lg5Var = (lg5) this.c;
                paint.setColor(lg5Var.getThemedColor(wtb.d6));
                canvas.save();
                canvas.translate(0.0f, -getTop());
                RectF rectF = (RectF) this.d;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                rectF.offset(0.0f, getTop());
                lg5Var.n0(canvas, rectF, paint);
                canvas.restore();
                super.dispatchDraw(canvas);
                return;
            case 5:
                RectF rectF2 = (RectF) this.d;
                super.dispatchDraw(canvas);
                Paint paint2 = (Paint) this.b;
                paint2.setColor(-1);
                pr8 pr8Var = (pr8) this.c;
                float width = ((getWidth() - (ol.O(5.0f) * 2.0f)) - ol.O((pr8Var.b - 1) << 1)) / pr8Var.b;
                float O = ol.O(5.0f);
                for (int i3 = 0; i3 < pr8Var.b; i3++) {
                    rectF2.set(O, ol.O(8.0f), O + width, ol.O(10.0f));
                    if (i3 < pr8Var.b - 1) {
                        i = 255;
                    } else {
                        i = 133;
                    }
                    paint2.setAlpha(i);
                    canvas.drawRoundRect(rectF2, ol.O(1.0f), ol.O(1.0f), paint2);
                    O += ol.O(2.0f) + width;
                }
                return;
            case 11:
                h7c h7cVar = (h7c) this.d;
                tn tnVar = h7cVar.f;
                float i4 = tnVar.i();
                int i5 = (i4 > 0.0f ? 1 : (i4 == 0.0f ? 0 : -1));
                if (i5 > 0) {
                    z = true;
                } else {
                    z = false;
                }
                float S1 = ol.S1(0.5f, 1.0f, i4) * h7cVar.M;
                float M = ol.M(10.0f);
                float M2 = ol.M(8.33f);
                float width2 = (getWidth() / 2.0f) + ol.M(12.0f);
                float M3 = ol.M(12.0f);
                float max = Math.max(M2 + M2, tnVar.c() + ol.M(10.0f));
                if (z) {
                    f3 = 2.0f;
                    f4 = M2;
                    i2 = i5;
                    f5 = M3;
                    f2 = width2;
                    f = M;
                    canvas2 = canvas;
                    canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), 255, 31);
                } else {
                    f = M;
                    f2 = width2;
                    f3 = 2.0f;
                    i2 = i5;
                    canvas2 = canvas;
                    f4 = M2;
                    f5 = M3;
                }
                super.dispatchDraw(canvas);
                if (z) {
                    RectF rectF3 = ol.P;
                    float f6 = max / f3;
                    rectF3.set((f2 - f6) - ol.M(1.33f), f5 - f, f6 + f2 + ol.M(1.33f), f5 + f);
                    ol.f3(rectF3, i4, rectF3.centerX(), rectF3.centerY());
                    float f7 = f * i4;
                    canvas2.drawRoundRect(rectF3, f7, f7, (Paint) this.b);
                    canvas2.restore();
                }
                if (i2 > 0) {
                    canvas2.save();
                    canvas2.scale(S1, S1, f2, f5);
                    RectF rectF4 = ol.P;
                    float f8 = max / f3;
                    rectF4.set(f2 - f8, f5 - f4, f2 + f8, f5 + f4);
                    en enVar = (en) this.c;
                    enVar.setColor(wtb.p1(i4, enVar.b.a(wtb.v0(h7cVar.G, enVar.a), false)));
                    canvas2.drawRoundRect(rectF4, f4, f4, enVar);
                    tnVar.p(rectF4);
                    tnVar.C = (int) (i4 * 255.0f);
                    tnVar.draw(canvas2);
                    canvas2.restore();
                    return;
                }
                return;
            default:
                super.dispatchDraw(canvas);
                return;
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 0:
                if (motionEvent.getAction() == 0 && !((RectF) this.d).contains(motionEvent.getX(), motionEvent.getY())) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        switch (this.a) {
            case 2:
                w45 w45Var = (w45) this.b;
                w45 w45Var2 = (w45) this.c;
                boolean drawChild = super.drawChild(canvas, view, j);
                np2 np2Var = (np2) this.d;
                if (view == np2Var.e) {
                    int i = wtb.a7;
                    w45Var.b(np2Var.getThemedColor(i));
                    w45Var.setBounds(0, 0, getWidth(), ol.m);
                    w45Var.draw(canvas);
                    float R0 = ol.R0(ol.n);
                    if (R0 > 0.0f) {
                        w45Var2.setAlpha((int) (R0 * 255.0f));
                        w45Var2.b(np2Var.getThemedColor(i));
                        w45Var2.setBounds(0, getHeight() - ol.n, getWidth(), getHeight());
                        w45Var2.draw(canvas);
                    }
                }
                return drawChild;
            case 7:
                Paint paint = (Paint) this.b;
                if (((z4b) this.d).e > 1) {
                    paint.setColor(wtb.v0(wtb.d6, (rtb) this.c));
                    RectF rectF = ol.P;
                    rectF.set(view.getX(), view.getY(), view.getX() + view.getWidth(), view.getY() + view.getHeight());
                    rectF.inset(-ol.M(1.66f), -ol.M(1.66f));
                    canvas.drawRoundRect(rectF, ol.M(13.0f), ol.M(13.0f), paint);
                }
                return super.drawChild(canvas, view, j);
            case 9:
                ceb cebVar = ((eeb) this.d).f;
                if (view == cebVar) {
                    canvas.save();
                    canvas.translate(((tm) this.b).e(false, view.getX()), ((tm) this.c).e(false, view.getY()));
                    cebVar.a(canvas);
                    canvas.restore();
                    return true;
                }
                return super.drawChild(canvas, view, j);
            default:
                return super.drawChild(canvas, view, j);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                float min = Math.min(((ta4) this.c).f, getWidth() - ol.M(24.0f));
                float width = getWidth() / 2.0f;
                float height = getHeight() / 2.0f;
                RectF rectF = (RectF) this.d;
                float f = min / 2.0f;
                rectF.set(width - f, height - (ol.M(38.0f) / 2.0f), width + f, (ol.M(38.0f) / 2.0f) + height);
                int M = ol.M(6.0f);
                gm0 gm0Var = (gm0) this.b;
                gm0Var.setBounds(((int) rectF.left) - M, ((int) rectF.top) - M, ((int) rectF.right) + M, ((int) rectF.bottom) + M);
                gm0Var.draw(canvas);
                return;
            case 10:
                super.onDraw(canvas);
                Paint paint = (Paint) this.b;
                paint.setColor(wtb.w0(null, wtb.p7, false));
                canvas.save();
                TextPaint textPaint = (TextPaint) this.c;
                canvas.translate((getMeasuredWidth() - textPaint.measureText("500")) - ol.M(8.0f), ol.O(7.0f));
                RectF rectF2 = (RectF) this.d;
                rectF2.set(0.0f, 0.0f, textPaint.measureText("500"), textPaint.getTextSize());
                rectF2.inset(-ol.M(6.0f), -ol.M(3.0f));
                float textSize = (textPaint.getTextSize() / 2.0f) + ol.M(3.0f);
                canvas.drawRoundRect(rectF2, textSize, textSize, paint);
                canvas.drawText("500", 0.0f, textPaint.getTextSize() - ol.O(2.0f), textPaint);
                canvas.restore();
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        switch (this.a) {
            case 11:
                if (((h7c) this.d).f != drawable && !super.verifyDrawable(drawable)) {
                    return false;
                }
                return true;
            default:
                return super.verifyDrawable(drawable);
        }
    }

    @Override
    public final void G(float f, int i) {
    }

    public a91(Context context) {
        super(context);
    }

    public a91(pr8 pr8Var, Context context) {
        super(context);
        this.c = pr8Var;
        this.d = new RectF();
        this.b = new Paint(1);
    }

    public a91(Context context, Paint paint, TextPaint textPaint) {
        super(context);
        this.b = paint;
        this.c = textPaint;
        this.d = new RectF();
    }

    public a91(eeb eebVar, Context context) {
        super(context);
        this.d = eebVar;
        j63 j63Var = j63.h;
        this.b = new tm(this, 0L, 350L, j63Var);
        this.c = new tm(this, 0L, 350L, j63Var);
    }

    public a91(np2 np2Var, Context context) {
        super(context);
        this.d = np2Var;
        this.b = new w45(2);
        this.c = new w45(8);
    }

    public a91(y7b y7bVar, Context context) {
        super(context);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        uub.s(imageView, wtb.Fi, null, PorterDuff.Mode.MULTIPLY);
        addView(imageView, sye.d(28, 28.0f, 0, 25.0f, 12.0f, 16.0f, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTypeface(ol.o());
        uub.X(textView, wtb.G6, y7bVar.H0);
        textView.setTextSize(1, 14.0f);
        addView(textView, sye.d(-1, -2.0f, 0, 68.0f, 8.0f, 16.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        uub.X(textView2, wtb.y6, y7bVar.H0);
        textView2.setTextSize(1, 14.0f);
        addView(textView2, sye.d(-1, -2.0f, 0, 68.0f, 28.0f, 16.0f, 8.0f));
    }

    public a91(f96 f96Var, Context context) {
        super(context);
        this.d = f96Var;
        d96 d96Var = new d96(this, context);
        this.c = d96Var;
        LinearLayout j = cn9.j(context, 0);
        addView(j, sye.e(-2, -1, 1));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(ol.o());
        j.addView(d96Var, sye.o(-2, -1));
        j.addView(textView, sye.r(-2, -2, 16));
        setPadding(0, ol.M(8.0f), 0, ol.M(8.0f));
        d96Var.a(false);
    }

    public a91(j91 j91Var, Context context) {
        super(context);
        rtb rtbVar;
        this.c = new ta4(0, this, j63.h, 350L, 0.0f);
        this.d = new RectF();
        setWillNotDraw(false);
        gm0 c = j91Var.getBaseSimpleGlass().c.c(this, null, false);
        rtbVar = ((e) j91Var).resourceProvider;
        c.q(h0e.l(rtbVar));
        c.r(ol.M(6.0f));
        c.s(ol.M(19.0f));
        this.b = c;
    }

    public a91(lg5 lg5Var, Context context) {
        super(context);
        this.c = lg5Var;
        this.d = new RectF();
        this.b = new Paint(1);
    }

    public a91(h7c h7cVar, Context context, rtb rtbVar) {
        super(context);
        this.d = h7cVar;
        Paint paint = new Paint(1);
        this.b = paint;
        this.c = new en(this, rtbVar);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        h7cVar.f.setCallback(this);
    }

    public a91(z4b z4bVar, Context context, rtb rtbVar) {
        super(context);
        this.d = z4bVar;
        this.c = rtbVar;
        this.b = new Paint(1);
    }
}
