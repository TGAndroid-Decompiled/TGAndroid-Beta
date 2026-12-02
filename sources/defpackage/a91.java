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
public final class a91 extends FrameLayout implements ta4 {
    public final byte a = 7;
    public Object b;
    public Object c;
    public Object d;

    public a91(stb stbVar, Context context, boolean z) {
        super(context);
        af0 af0Var = new af0(context);
        this.b = af0Var;
        af0Var.setRoundRadius(ol.M(23.0f));
        addView(af0Var, tye.d(46, 46.0f, 19, 21.0f, 6.0f, 0.0f, 6.0f));
        if (z) {
            addView(new ap2(context, stbVar), tye.b(22.66f, 22.66f, 83, 48.66f, 0.0f, 0.0f, 3.6599998f));
        }
        TextView textView = new TextView(context);
        this.c = textView;
        op8.v(textView, 1, 16.0f);
        vub.X(textView, xtb.j5, stbVar);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        addView(textView, tye.d(-1, -2.0f, 51, 80.0f, 7.0f, 0.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 14.0f);
        vub.X(textView2, xtb.z6, stbVar);
        textView2.setSingleLine(true);
        textView2.setEllipsize(truncateAt);
        addView(textView2, tye.d(-1, -2.0f, 51, 80.0f, 30.33f, 0.0f, 0.0f));
    }

    @Override
    public final void D(int i, float f, float f2, ua4 ua4Var) {
        invalidate();
    }

    public final void a(TextView textView, boolean z) {
        float f;
        ua4 ua4Var = (ua4) this.c;
        CharSequence text = textView.getText();
        if (text != null) {
            f = textView.getPaint().measureText(text, 0, text.length());
        } else {
            f = 0.0f;
        }
        float M = f + ol.M(32.0f);
        if (z && ua4Var.f > 0.0f) {
            ua4Var.a(M);
            return;
        }
        ua4Var.c(M);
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
                mg5 mg5Var = (mg5) this.c;
                paint.setColor(mg5Var.getThemedColor(xtb.d6));
                canvas.save();
                canvas.translate(0.0f, -getTop());
                RectF rectF = (RectF) this.d;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                rectF.offset(0.0f, getTop());
                mg5Var.n0(canvas, rectF, paint);
                canvas.restore();
                super.dispatchDraw(canvas);
                return;
            case 5:
                RectF rectF2 = (RectF) this.d;
                super.dispatchDraw(canvas);
                Paint paint2 = (Paint) this.b;
                paint2.setColor(-1);
                qr8 qr8Var = (qr8) this.c;
                float width = ((getWidth() - (ol.O(5.0f) * 2.0f)) - ol.O((qr8Var.b - 1) << 1)) / qr8Var.b;
                float O = ol.O(5.0f);
                for (int i3 = 0; i3 < qr8Var.b; i3++) {
                    rectF2.set(O, ol.O(8.0f), O + width, ol.O(10.0f));
                    if (i3 < qr8Var.b - 1) {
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
                i7c i7cVar = (i7c) this.d;
                tn tnVar = i7cVar.f;
                float i4 = tnVar.i();
                int i5 = (i4 > 0.0f ? 1 : (i4 == 0.0f ? 0 : -1));
                if (i5 > 0) {
                    z = true;
                } else {
                    z = false;
                }
                float S1 = ol.S1(0.5f, 1.0f, i4) * i7cVar.M;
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
                    enVar.setColor(xtb.p1(i4, enVar.b.a(xtb.v0(i7cVar.G, enVar.a), false)));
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
                x45 x45Var = (x45) this.b;
                x45 x45Var2 = (x45) this.c;
                boolean drawChild = super.drawChild(canvas, view, j);
                np2 np2Var = (np2) this.d;
                if (view == np2Var.e) {
                    int i = xtb.a7;
                    x45Var.b(np2Var.getThemedColor(i));
                    x45Var.setBounds(0, 0, getWidth(), ol.m);
                    x45Var.draw(canvas);
                    float R0 = ol.R0(ol.n);
                    if (R0 > 0.0f) {
                        x45Var2.setAlpha((int) (R0 * 255.0f));
                        x45Var2.b(np2Var.getThemedColor(i));
                        x45Var2.setBounds(0, getHeight() - ol.n, getWidth(), getHeight());
                        x45Var2.draw(canvas);
                    }
                }
                return drawChild;
            case 7:
                Paint paint = (Paint) this.b;
                if (((a5b) this.d).e > 1) {
                    paint.setColor(xtb.v0(xtb.d6, (stb) this.c));
                    RectF rectF = ol.P;
                    rectF.set(view.getX(), view.getY(), view.getX() + view.getWidth(), view.getY() + view.getHeight());
                    rectF.inset(-ol.M(1.66f), -ol.M(1.66f));
                    canvas.drawRoundRect(rectF, ol.M(13.0f), ol.M(13.0f), paint);
                }
                return super.drawChild(canvas, view, j);
            case 9:
                deb debVar = ((feb) this.d).f;
                if (view == debVar) {
                    canvas.save();
                    canvas.translate(((tm) this.b).e(false, view.getX()), ((tm) this.c).e(false, view.getY()));
                    debVar.a(canvas);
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
                float min = Math.min(((ua4) this.c).f, getWidth() - ol.M(24.0f));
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
                paint.setColor(xtb.w0(null, xtb.p7, false));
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
                if (((i7c) this.d).f != drawable && !super.verifyDrawable(drawable)) {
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

    public a91(qr8 qr8Var, Context context) {
        super(context);
        this.c = qr8Var;
        this.d = new RectF();
        this.b = new Paint(1);
    }

    public a91(Context context, Paint paint, TextPaint textPaint) {
        super(context);
        this.b = paint;
        this.c = textPaint;
        this.d = new RectF();
    }

    public a91(feb febVar, Context context) {
        super(context);
        this.d = febVar;
        j63 j63Var = j63.h;
        this.b = new tm(this, 0L, 350L, j63Var);
        this.c = new tm(this, 0L, 350L, j63Var);
    }

    public a91(np2 np2Var, Context context) {
        super(context);
        this.d = np2Var;
        this.b = new x45(2);
        this.c = new x45(8);
    }

    public a91(z7b z7bVar, Context context) {
        super(context);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        vub.s(imageView, xtb.Fi, null, PorterDuff.Mode.MULTIPLY);
        addView(imageView, tye.d(28, 28.0f, 0, 25.0f, 12.0f, 16.0f, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTypeface(ol.o());
        vub.X(textView, xtb.G6, z7bVar.H0);
        textView.setTextSize(1, 14.0f);
        addView(textView, tye.d(-1, -2.0f, 0, 68.0f, 8.0f, 16.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        vub.X(textView2, xtb.y6, z7bVar.H0);
        textView2.setTextSize(1, 14.0f);
        addView(textView2, tye.d(-1, -2.0f, 0, 68.0f, 28.0f, 16.0f, 8.0f));
    }

    public a91(g96 g96Var, Context context) {
        super(context);
        this.d = g96Var;
        e96 e96Var = new e96(this, context);
        this.c = e96Var;
        LinearLayout j = dn9.j(context, 0);
        addView(j, tye.e(-2, -1, 1));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(ol.o());
        j.addView(e96Var, tye.o(-2, -1));
        j.addView(textView, tye.r(-2, -2, 16));
        setPadding(0, ol.M(8.0f), 0, ol.M(8.0f));
        e96Var.a(false);
    }

    public a91(j91 j91Var, Context context) {
        super(context);
        stb stbVar;
        this.c = new ua4(0, this, j63.h, 350L, 0.0f);
        this.d = new RectF();
        setWillNotDraw(false);
        gm0 c = j91Var.getBaseSimpleGlass().c.c(this, null, false);
        stbVar = ((e) j91Var).resourceProvider;
        c.q(i0e.l(stbVar));
        c.r(ol.M(6.0f));
        c.s(ol.M(19.0f));
        this.b = c;
    }

    public a91(mg5 mg5Var, Context context) {
        super(context);
        this.c = mg5Var;
        this.d = new RectF();
        this.b = new Paint(1);
    }

    public a91(i7c i7cVar, Context context, stb stbVar) {
        super(context);
        this.d = i7cVar;
        Paint paint = new Paint(1);
        this.b = paint;
        this.c = new en(this, stbVar);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        i7cVar.f.setCallback(this);
    }

    public a91(a5b a5bVar, Context context, stb stbVar) {
        super(context);
        this.d = a5bVar;
        this.c = stbVar;
        this.b = new Paint(1);
    }
}
