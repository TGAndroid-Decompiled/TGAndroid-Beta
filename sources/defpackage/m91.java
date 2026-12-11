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
public final class m91 extends FrameLayout implements za4 {
    public final byte a = 6;
    public Object b;
    public Object c;
    public Object d;

    public m91(ewb ewbVar, Context context, boolean z) {
        super(context);
        lf0 lf0Var = new lf0(context);
        this.b = lf0Var;
        lf0Var.setRoundRadius(am.M(23.0f));
        addView(lf0Var, b1f.d(46, 46.0f, 19, 21.0f, 6.0f, 0.0f, 6.0f));
        if (z) {
            addView(new kp2(context, ewbVar), b1f.b(22.66f, 22.66f, 83, 48.66f, 0.0f, 0.0f, 3.6599998f));
        }
        TextView textView = new TextView(context);
        this.c = textView;
        zr8.v(textView, 1, 16.0f);
        hxb.X(textView, jwb.j5, ewbVar);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        addView(textView, b1f.d(-1, -2.0f, 51, 80.0f, 7.0f, 0.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 14.0f);
        hxb.X(textView2, jwb.z6, ewbVar);
        textView2.setSingleLine(true);
        textView2.setEllipsize(truncateAt);
        addView(textView2, b1f.d(-1, -2.0f, 51, 80.0f, 30.33f, 0.0f, 0.0f));
    }

    public final void a(TextView textView, boolean z) {
        float f;
        ab4 ab4Var = (ab4) this.c;
        CharSequence text = textView.getText();
        if (text != null) {
            f = textView.getPaint().measureText(text, 0, text.length());
        } else {
            f = 0.0f;
        }
        float M = f + am.M(32.0f);
        if (z && ab4Var.f > 0.0f) {
            ab4Var.a(M);
            return;
        }
        ab4Var.c(M);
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
                ei5 ei5Var = (ei5) this.c;
                paint.setColor(ei5Var.getThemedColor(jwb.d6));
                canvas.save();
                canvas.translate(0.0f, -getTop());
                RectF rectF = (RectF) this.d;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                rectF.offset(0.0f, getTop());
                ei5Var.o0(canvas, rectF, paint);
                canvas.restore();
                super.dispatchDraw(canvas);
                return;
            case 5:
                RectF rectF2 = (RectF) this.d;
                super.dispatchDraw(canvas);
                Paint paint2 = (Paint) this.b;
                paint2.setColor(-1);
                cu8 cu8Var = (cu8) this.c;
                float width = ((getWidth() - (am.O(5.0f) * 2.0f)) - am.O((cu8Var.b - 1) << 1)) / cu8Var.b;
                float O = am.O(5.0f);
                for (int i3 = 0; i3 < cu8Var.b; i3++) {
                    rectF2.set(O, am.O(8.0f), O + width, am.O(10.0f));
                    if (i3 < cu8Var.b - 1) {
                        i = 255;
                    } else {
                        i = 133;
                    }
                    paint2.setAlpha(i);
                    canvas.drawRoundRect(rectF2, am.O(1.0f), am.O(1.0f), paint2);
                    O += am.O(2.0f) + width;
                }
                return;
            case 11:
                q9c q9cVar = (q9c) this.d;
                ho hoVar = q9cVar.f;
                float i4 = hoVar.i();
                int i5 = (i4 > 0.0f ? 1 : (i4 == 0.0f ? 0 : -1));
                if (i5 > 0) {
                    z = true;
                } else {
                    z = false;
                }
                float U1 = am.U1(0.5f, 1.0f, i4) * q9cVar.M;
                float M = am.M(10.0f);
                float M2 = am.M(8.33f);
                float width2 = (getWidth() / 2.0f) + am.M(12.0f);
                float M3 = am.M(12.0f);
                float max = Math.max(M2 + M2, hoVar.c() + am.M(10.0f));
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
                    RectF rectF3 = am.P;
                    float f6 = max / f3;
                    rectF3.set((f2 - f6) - am.M(1.33f), f5 - f, f6 + f2 + am.M(1.33f), f5 + f);
                    am.h3(rectF3, i4, rectF3.centerX(), rectF3.centerY());
                    float f7 = f * i4;
                    canvas2.drawRoundRect(rectF3, f7, f7, (Paint) this.b);
                    canvas2.restore();
                }
                if (i2 > 0) {
                    canvas2.save();
                    canvas2.scale(U1, U1, f2, f5);
                    RectF rectF4 = am.P;
                    float f8 = max / f3;
                    rectF4.set(f2 - f8, f5 - f4, f2 + f8, f5 + f4);
                    qn qnVar = (qn) this.c;
                    qnVar.setColor(jwb.r1(i4, qnVar.b.a(jwb.w0(q9cVar.G, qnVar.a), false)));
                    canvas2.drawRoundRect(rectF4, f4, f4, qnVar);
                    hoVar.p(rectF4);
                    hoVar.C = (int) (i4 * 255.0f);
                    hoVar.draw(canvas2);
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
                q65 q65Var = (q65) this.b;
                q65 q65Var2 = (q65) this.c;
                boolean drawChild = super.drawChild(canvas, view, j);
                wp2 wp2Var = (wp2) this.d;
                if (view == wp2Var.e) {
                    int i = jwb.a7;
                    q65Var.b(wp2Var.getThemedColor(i));
                    q65Var.setBounds(0, 0, getWidth(), am.m);
                    q65Var.draw(canvas);
                    float S0 = am.S0(am.n);
                    if (S0 > 0.0f) {
                        q65Var2.setAlpha((int) (S0 * 255.0f));
                        q65Var2.b(wp2Var.getThemedColor(i));
                        q65Var2.setBounds(0, getHeight() - am.n, getWidth(), getHeight());
                        q65Var2.draw(canvas);
                    }
                }
                return drawChild;
            case 7:
                Paint paint = (Paint) this.b;
                if (((n7b) this.d).e > 1) {
                    paint.setColor(jwb.w0(jwb.d6, (ewb) this.c));
                    RectF rectF = am.P;
                    rectF.set(view.getX(), view.getY(), view.getX() + view.getWidth(), view.getY() + view.getHeight());
                    rectF.inset(-am.M(1.66f), -am.M(1.66f));
                    canvas.drawRoundRect(rectF, am.M(13.0f), am.M(13.0f), paint);
                }
                return super.drawChild(canvas, view, j);
            case 9:
                rgb rgbVar = ((tgb) this.d).f;
                if (view == rgbVar) {
                    canvas.save();
                    canvas.translate(((fn) this.b).e(false, view.getX()), ((fn) this.c).e(false, view.getY()));
                    rgbVar.a(canvas);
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
                float min = Math.min(((ab4) this.c).f, getWidth() - am.M(24.0f));
                float width = getWidth() / 2.0f;
                float height = getHeight() / 2.0f;
                RectF rectF = (RectF) this.d;
                float f = min / 2.0f;
                rectF.set(width - f, height - (am.M(38.0f) / 2.0f), width + f, (am.M(38.0f) / 2.0f) + height);
                int M = am.M(6.0f);
                rm0 rm0Var = (rm0) this.b;
                rm0Var.setBounds(((int) rectF.left) - M, ((int) rectF.top) - M, ((int) rectF.right) + M, ((int) rectF.bottom) + M);
                rm0Var.draw(canvas);
                return;
            case 10:
                super.onDraw(canvas);
                Paint paint = (Paint) this.b;
                paint.setColor(jwb.x0(null, jwb.p7, false));
                canvas.save();
                TextPaint textPaint = (TextPaint) this.c;
                canvas.translate((getMeasuredWidth() - textPaint.measureText("500")) - am.M(8.0f), am.O(7.0f));
                RectF rectF2 = (RectF) this.d;
                rectF2.set(0.0f, 0.0f, textPaint.measureText("500"), textPaint.getTextSize());
                rectF2.inset(-am.M(6.0f), -am.M(3.0f));
                float textSize = (textPaint.getTextSize() / 2.0f) + am.M(3.0f);
                canvas.drawRoundRect(rectF2, textSize, textSize, paint);
                canvas.drawText("500", 0.0f, textPaint.getTextSize() - am.O(2.0f), textPaint);
                canvas.restore();
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }

    @Override
    public final void q(int i, float f, float f2, ab4 ab4Var) {
        invalidate();
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        switch (this.a) {
            case 11:
                if (((q9c) this.d).f != drawable && !super.verifyDrawable(drawable)) {
                    return false;
                }
                return true;
            default:
                return super.verifyDrawable(drawable);
        }
    }

    @Override
    public final void I(float f, int i) {
    }

    public m91(Context context) {
        super(context);
    }

    public m91(cu8 cu8Var, Context context) {
        super(context);
        this.c = cu8Var;
        this.d = new RectF();
        this.b = new Paint(1);
    }

    public m91(Context context, Paint paint, TextPaint textPaint) {
        super(context);
        this.b = paint;
        this.c = textPaint;
        this.d = new RectF();
    }

    public m91(tgb tgbVar, Context context) {
        super(context);
        this.d = tgbVar;
        r63 r63Var = r63.h;
        this.b = new fn(this, 0L, 350L, r63Var);
        this.c = new fn(this, 0L, 350L, r63Var);
    }

    public m91(wp2 wp2Var, Context context) {
        super(context);
        this.d = wp2Var;
        this.b = new q65(2);
        this.c = new q65(8);
    }

    public m91(mab mabVar, Context context) {
        super(context);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        hxb.s(imageView, jwb.Di, null, PorterDuff.Mode.MULTIPLY);
        addView(imageView, b1f.d(28, 28.0f, 0, 25.0f, 12.0f, 16.0f, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTypeface(am.o());
        hxb.X(textView, jwb.G6, mabVar.H0);
        textView.setTextSize(1, 14.0f);
        addView(textView, b1f.d(-1, -2.0f, 0, 68.0f, 8.0f, 16.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        hxb.X(textView2, jwb.y6, mabVar.H0);
        textView2.setTextSize(1, 14.0f);
        addView(textView2, b1f.d(-1, -2.0f, 0, 68.0f, 28.0f, 16.0f, 8.0f));
    }

    public m91(v91 v91Var, Context context) {
        super(context);
        ewb ewbVar;
        this.c = new ab4(0, this, r63.h, 350L, 0.0f);
        this.d = new RectF();
        setWillNotDraw(false);
        rm0 c = v91Var.getBaseSimpleGlass().c.c(this, null, false);
        ewbVar = ((e) v91Var).resourceProvider;
        c.q(o2e.l(ewbVar));
        c.r(am.M(6.0f));
        c.s(am.M(19.0f));
        this.b = c;
    }

    public m91(bb6 bb6Var, Context context) {
        super(context);
        this.d = bb6Var;
        za6 za6Var = new za6(this, context);
        this.c = za6Var;
        LinearLayout j = gp9.j(context, 0);
        addView(j, b1f.e(-2, -1, 1));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(am.o());
        j.addView(za6Var, b1f.o(-2, -1));
        j.addView(textView, b1f.r(-2, -2, 16));
        setPadding(0, am.M(8.0f), 0, am.M(8.0f));
        za6Var.a(false);
    }

    public m91(ei5 ei5Var, Context context) {
        super(context);
        this.c = ei5Var;
        this.d = new RectF();
        this.b = new Paint(1);
    }

    public m91(q9c q9cVar, Context context, ewb ewbVar) {
        super(context);
        this.d = q9cVar;
        Paint paint = new Paint(1);
        this.b = paint;
        this.c = new qn(this, ewbVar);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        q9cVar.f.setCallback(this);
    }

    public m91(n7b n7bVar, Context context, ewb ewbVar) {
        super(context);
        this.d = n7bVar;
        this.c = ewbVar;
        this.b = new Paint(1);
    }
}
