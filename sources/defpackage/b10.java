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
public final class b10 extends FrameLayout implements ka4 {
    public final byte a = 7;
    public Object b;
    public Object c;
    public Object d;

    public b10(wue wueVar, Context context, boolean z) {
        super(context);
        wf0 wf0Var = new wf0(context);
        this.b = wf0Var;
        wf0Var.setRoundRadius(pm.M(23.0f));
        addView(wf0Var, g2i.d(46, 46.0f, 19, 21.0f, 6.0f, 0.0f, 6.0f));
        if (z) {
            addView(new tn2(context, wueVar), g2i.b(22.66f, 22.66f, 83, 48.66f, 0.0f, 0.0f, 3.6599998f));
        }
        TextView textView = new TextView(context);
        this.c = textView;
        qp8.w(textView, 1, 16.0f);
        bwe.X(textView, ave.d5, wueVar);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        addView(textView, g2i.d(-1, -2.0f, 51, 80.0f, 7.0f, 0.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 14.0f);
        bwe.X(textView2, ave.t6, wueVar);
        textView2.setSingleLine(true);
        textView2.setEllipsize(truncateAt);
        addView(textView2, g2i.d(-1, -2.0f, 51, 80.0f, 30.33f, 0.0f, 0.0f));
    }

    @Override
    public final void Q(int i, float f, float f2, la4 la4Var) {
        invalidate();
    }

    public final void a(TextView textView, boolean z) {
        float f;
        la4 la4Var = (la4) this.d;
        CharSequence text = textView.getText();
        if (text != null) {
            f = textView.getPaint().measureText(text, 0, text.length());
        } else {
            f = 0.0f;
        }
        float M = f + pm.M(32.0f);
        if (z && la4Var.f > 0.0f) {
            la4Var.a(M);
            return;
        }
        la4Var.c(M);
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
            case 0:
                RectF rectF = (RectF) this.c;
                super.dispatchDraw(canvas);
                g10 g10Var = (g10) this.d;
                c10 c10Var = g10Var.U1;
                FrameLayout frameLayout = c10Var.b;
                RectF rectF2 = (RectF) this.b;
                if (xrf.c(frameLayout, this, rectF2) && xrf.c(g10Var.V1, this, rectF)) {
                    float M = rectF.right - pm.M(32.0f);
                    float centerY = rectF.centerY() - pm.M(16.0f);
                    if (!rectF2.isEmpty()) {
                        canvas.save();
                        canvas.translate(M, centerY);
                        canvas.scale(pm.M(32.0f) / rectF2.width(), pm.M(32.0f) / rectF2.height());
                        c10Var.b.draw(canvas);
                        canvas.restore();
                        return;
                    }
                    return;
                }
                return;
            case 4:
                Paint paint = (Paint) this.c;
                mg5 mg5Var = (mg5) this.d;
                paint.setColor(mg5Var.getThemedColor(ave.X5));
                canvas.save();
                canvas.translate(0.0f, -getTop());
                RectF rectF3 = (RectF) this.b;
                rectF3.set(0.0f, 0.0f, getWidth(), getHeight());
                rectF3.offset(0.0f, getTop());
                mg5Var.u0(canvas, rectF3, paint);
                canvas.restore();
                super.dispatchDraw(canvas);
                return;
            case 6:
                RectF rectF4 = (RectF) this.b;
                super.dispatchDraw(canvas);
                Paint paint2 = (Paint) this.c;
                paint2.setColor(-1);
                rr8 rr8Var = (rr8) this.d;
                float width = ((getWidth() - (pm.O(5.0f) * 2.0f)) - pm.O((rr8Var.b - 1) << 1)) / rr8Var.b;
                float O = pm.O(5.0f);
                for (int i3 = 0; i3 < rr8Var.b; i3++) {
                    rectF4.set(O, pm.O(8.0f), O + width, pm.O(10.0f));
                    if (i3 < rr8Var.b - 1) {
                        i = 255;
                    } else {
                        i = 133;
                    }
                    paint2.setAlpha(i);
                    canvas.drawRoundRect(rectF4, pm.O(1.0f), pm.O(1.0f), paint2);
                    O += pm.O(2.0f) + width;
                }
                return;
            case 12:
                y7f y7fVar = (y7f) this.d;
                wo woVar = y7fVar.f;
                float i4 = woVar.i();
                int i5 = (i4 > 0.0f ? 1 : (i4 == 0.0f ? 0 : -1));
                if (i5 > 0) {
                    z = true;
                } else {
                    z = false;
                }
                float V1 = pm.V1(0.5f, 1.0f, i4) * y7fVar.P;
                float M2 = pm.M(10.0f);
                float M3 = pm.M(8.33f);
                float width2 = (getWidth() / 2.0f) + pm.M(12.0f);
                float M4 = pm.M(12.0f);
                float max = Math.max(M3 + M3, woVar.c() + pm.M(10.0f));
                if (z) {
                    f3 = 2.0f;
                    f4 = M3;
                    i2 = i5;
                    f5 = M4;
                    f2 = width2;
                    f = M2;
                    canvas2 = canvas;
                    canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), 255, 31);
                } else {
                    f = M2;
                    f2 = width2;
                    f3 = 2.0f;
                    i2 = i5;
                    canvas2 = canvas;
                    f4 = M3;
                    f5 = M4;
                }
                super.dispatchDraw(canvas);
                if (z) {
                    RectF rectF5 = pm.P;
                    float f6 = max / f3;
                    rectF5.set((f2 - f6) - pm.M(1.33f), f5 - f, f6 + f2 + pm.M(1.33f), f5 + f);
                    pm.j3(rectF5, i4, rectF5.centerX(), rectF5.centerY());
                    float f7 = f * i4;
                    canvas2.drawRoundRect(rectF5, f7, f7, (Paint) this.b);
                    canvas2.restore();
                }
                if (i2 > 0) {
                    canvas2.save();
                    canvas2.scale(V1, V1, f2, f5);
                    RectF rectF6 = pm.P;
                    float f8 = max / f3;
                    rectF6.set(f2 - f8, f5 - f4, f2 + f8, f5 + f4);
                    go goVar = (go) this.c;
                    goVar.setColor(ave.q1(i4, goVar.b.a(ave.u0(y7fVar.J, goVar.a), false)));
                    canvas2.drawRoundRect(rectF6, f4, f4, goVar);
                    woVar.p(rectF6);
                    woVar.C = (int) (i4 * 255.0f);
                    woVar.draw(canvas2);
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
            case 1:
                if (motionEvent.getAction() == 0 && !((RectF) this.b).contains(motionEvent.getX(), motionEvent.getY())) {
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
            case 3:
                f65 f65Var = (f65) this.b;
                f65 f65Var2 = (f65) this.c;
                boolean drawChild = super.drawChild(canvas, view, j);
                go2 go2Var = (go2) this.d;
                if (view == go2Var.e) {
                    int i = ave.U6;
                    f65Var.b(go2Var.getThemedColor(i));
                    f65Var.setBounds(0, 0, getWidth(), pm.m);
                    f65Var.draw(canvas);
                    float T0 = pm.T0(pm.n);
                    if (T0 > 0.0f) {
                        f65Var2.setAlpha((int) (T0 * 255.0f));
                        f65Var2.b(go2Var.getThemedColor(i));
                        f65Var2.setBounds(0, getHeight() - pm.n, getWidth(), getHeight());
                        f65Var2.draw(canvas);
                    }
                }
                return drawChild;
            case 8:
                Paint paint = (Paint) this.b;
                if (((h2b) this.d).e > 1) {
                    paint.setColor(ave.u0(ave.X5, (wue) this.c));
                    RectF rectF = pm.P;
                    rectF.set(view.getX(), view.getY(), view.getX() + view.getWidth(), view.getY() + view.getHeight());
                    rectF.inset(-pm.M(1.66f), -pm.M(1.66f));
                    canvas.drawRoundRect(rectF, pm.M(13.0f), pm.M(13.0f), paint);
                }
                return super.drawChild(canvas, view, j);
            case 10:
                ibb ibbVar = ((kbb) this.d).f;
                if (view == ibbVar) {
                    canvas.save();
                    canvas.translate(((un) this.b).f(false, view.getX()), ((un) this.c).f(false, view.getY()));
                    ibbVar.a(canvas);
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
            case 1:
                float min = Math.min(((la4) this.d).f, getWidth() - pm.M(24.0f));
                float width = getWidth() / 2.0f;
                float height = getHeight() / 2.0f;
                RectF rectF = (RectF) this.b;
                float f = min / 2.0f;
                rectF.set(width - f, height - (pm.M(38.0f) / 2.0f), width + f, (pm.M(38.0f) / 2.0f) + height);
                int M = pm.M(6.0f);
                cn0 cn0Var = (cn0) this.c;
                cn0Var.setBounds(((int) rectF.left) - M, ((int) rectF.top) - M, ((int) rectF.right) + M, ((int) rectF.bottom) + M);
                cn0Var.draw(canvas);
                return;
            case 11:
                super.onDraw(canvas);
                Paint paint = (Paint) this.c;
                paint.setColor(ave.v0(null, ave.j7, false));
                canvas.save();
                TextPaint textPaint = (TextPaint) this.d;
                canvas.translate((getMeasuredWidth() - textPaint.measureText("500")) - pm.M(8.0f), pm.O(7.0f));
                RectF rectF2 = (RectF) this.b;
                rectF2.set(0.0f, 0.0f, textPaint.measureText("500"), textPaint.getTextSize());
                rectF2.inset(-pm.M(6.0f), -pm.M(3.0f));
                float textSize = (textPaint.getTextSize() / 2.0f) + pm.M(3.0f);
                canvas.drawRoundRect(rectF2, textSize, textSize, paint);
                canvas.drawText("500", 0.0f, textPaint.getTextSize() - pm.O(2.0f), textPaint);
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
            case 12:
                if (((y7f) this.d).f != drawable && !super.verifyDrawable(drawable)) {
                    return false;
                }
                return true;
            default:
                return super.verifyDrawable(drawable);
        }
    }

    @Override
    public final void G0(float f, int i) {
    }

    public b10(Context context) {
        super(context);
    }

    public b10(rr8 rr8Var, Context context) {
        super(context);
        this.d = rr8Var;
        this.b = new RectF();
        this.c = new Paint(1);
    }

    public b10(Context context, Paint paint, TextPaint textPaint) {
        super(context);
        this.c = paint;
        this.d = textPaint;
        this.b = new RectF();
    }

    public b10(g10 g10Var, Context context) {
        super(context);
        this.d = g10Var;
        this.b = new RectF();
        this.c = new RectF();
    }

    public b10(kbb kbbVar, Context context) {
        super(context);
        this.d = kbbVar;
        t43 t43Var = t43.h;
        this.b = new un(this, 0L, 350L, t43Var);
        this.c = new un(this, 0L, 350L, t43Var);
    }

    public b10(go2 go2Var, Context context) {
        super(context);
        this.d = go2Var;
        this.b = new f65(2);
        this.c = new f65(8);
    }

    public b10(z4b z4bVar, Context context) {
        super(context);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        bwe.s(imageView, ave.xi, null, PorterDuff.Mode.MULTIPLY);
        addView(imageView, g2i.d(28, 28.0f, 0, 25.0f, 12.0f, 16.0f, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTypeface(pm.o());
        bwe.X(textView, ave.A6, z4bVar.K0);
        textView.setTextSize(1, 14.0f);
        addView(textView, g2i.d(-1, -2.0f, 0, 68.0f, 8.0f, 16.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        bwe.X(textView2, ave.s6, z4bVar.K0);
        textView2.setTextSize(1, 14.0f);
        addView(textView2, g2i.d(-1, -2.0f, 0, 68.0f, 28.0f, 16.0f, 8.0f));
    }

    public b10(q91 q91Var, Context context) {
        super(context);
        wue wueVar;
        this.d = new la4(0, this, t43.h, 350L, 0.0f);
        this.b = new RectF();
        setWillNotDraw(false);
        cn0 c = q91Var.getBaseSimpleGlass().c.c(this, null, false);
        wueVar = ((e) q91Var).resourceProvider;
        c.q(u3h.m(wueVar));
        c.r(pm.M(6.0f));
        c.s(pm.M(19.0f));
        this.c = c;
    }

    public b10(w86 w86Var, Context context) {
        super(context);
        this.d = w86Var;
        u86 u86Var = new u86(this, context);
        this.c = u86Var;
        LinearLayout j = dd8.j(context, 0);
        addView(j, g2i.e(-2, -1, 1));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(pm.o());
        j.addView(u86Var, g2i.o(-2, -1));
        j.addView(textView, g2i.r(-2, -2, 16));
        setPadding(0, pm.M(8.0f), 0, pm.M(8.0f));
        u86Var.a(false);
    }

    public b10(mg5 mg5Var, Context context) {
        super(context);
        this.d = mg5Var;
        this.b = new RectF();
        this.c = new Paint(1);
    }

    public b10(y7f y7fVar, Context context, wue wueVar) {
        super(context);
        this.d = y7fVar;
        Paint paint = new Paint(1);
        this.b = paint;
        this.c = new go(this, wueVar);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        y7fVar.f.setCallback(this);
    }

    public b10(h2b h2bVar, Context context, wue wueVar) {
        super(context);
        this.d = h2bVar;
        this.c = wueVar;
        this.b = new Paint(1);
    }
}
