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
public final class b91 extends FrameLayout implements sa4 {
    public final byte a = 6;
    public Object b;
    public Object c;
    public Object d;

    public b91(hvb hvbVar, Context context, boolean z) {
        super(context);
        bf0 bf0Var = new bf0(context);
        this.b = bf0Var;
        bf0Var.setRoundRadius(pl.M(23.0f));
        addView(bf0Var, j0f.d(46, 46.0f, 19, 21.0f, 6.0f, 0.0f, 6.0f));
        if (z) {
            addView(new bp2(context, hvbVar), j0f.b(22.66f, 22.66f, 83, 48.66f, 0.0f, 0.0f, 3.6599998f));
        }
        TextView textView = new TextView(context);
        this.c = textView;
        xq8.v(textView, 1, 16.0f);
        jwb.X(textView, lvb.j5, hvbVar);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        addView(textView, j0f.d(-1, -2.0f, 51, 80.0f, 7.0f, 0.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 14.0f);
        jwb.X(textView2, lvb.z6, hvbVar);
        textView2.setSingleLine(true);
        textView2.setEllipsize(truncateAt);
        addView(textView2, j0f.d(-1, -2.0f, 51, 80.0f, 30.33f, 0.0f, 0.0f));
    }

    @Override
    public final void A(int i, float f, float f2, ta4 ta4Var) {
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
        float M = f + pl.M(32.0f);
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
                ug5 ug5Var = (ug5) this.c;
                paint.setColor(ug5Var.getThemedColor(lvb.d6));
                canvas.save();
                canvas.translate(0.0f, -getTop());
                RectF rectF = (RectF) this.d;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                rectF.offset(0.0f, getTop());
                ug5Var.n0(canvas, rectF, paint);
                canvas.restore();
                super.dispatchDraw(canvas);
                return;
            case 5:
                RectF rectF2 = (RectF) this.d;
                super.dispatchDraw(canvas);
                Paint paint2 = (Paint) this.b;
                paint2.setColor(-1);
                zs8 zs8Var = (zs8) this.c;
                float width = ((getWidth() - (pl.O(5.0f) * 2.0f)) - pl.O((zs8Var.b - 1) << 1)) / zs8Var.b;
                float O = pl.O(5.0f);
                for (int i3 = 0; i3 < zs8Var.b; i3++) {
                    rectF2.set(O, pl.O(8.0f), O + width, pl.O(10.0f));
                    if (i3 < zs8Var.b - 1) {
                        i = 255;
                    } else {
                        i = 133;
                    }
                    paint2.setAlpha(i);
                    canvas.drawRoundRect(rectF2, pl.O(1.0f), pl.O(1.0f), paint2);
                    O += pl.O(2.0f) + width;
                }
                return;
            case 11:
                w8c w8cVar = (w8c) this.d;
                un unVar = w8cVar.f;
                float i4 = unVar.i();
                int i5 = (i4 > 0.0f ? 1 : (i4 == 0.0f ? 0 : -1));
                if (i5 > 0) {
                    z = true;
                } else {
                    z = false;
                }
                float T1 = pl.T1(0.5f, 1.0f, i4) * w8cVar.M;
                float M = pl.M(10.0f);
                float M2 = pl.M(8.33f);
                float width2 = (getWidth() / 2.0f) + pl.M(12.0f);
                float M3 = pl.M(12.0f);
                float max = Math.max(M2 + M2, unVar.c() + pl.M(10.0f));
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
                    RectF rectF3 = pl.P;
                    float f6 = max / f3;
                    rectF3.set((f2 - f6) - pl.M(1.33f), f5 - f, f6 + f2 + pl.M(1.33f), f5 + f);
                    pl.g3(rectF3, i4, rectF3.centerX(), rectF3.centerY());
                    float f7 = f * i4;
                    canvas2.drawRoundRect(rectF3, f7, f7, (Paint) this.b);
                    canvas2.restore();
                }
                if (i2 > 0) {
                    canvas2.save();
                    canvas2.scale(T1, T1, f2, f5);
                    RectF rectF4 = pl.P;
                    float f8 = max / f3;
                    rectF4.set(f2 - f8, f5 - f4, f2 + f8, f5 + f4);
                    fn fnVar = (fn) this.c;
                    fnVar.setColor(lvb.p1(i4, fnVar.b.a(lvb.v0(w8cVar.G, fnVar.a), false)));
                    canvas2.drawRoundRect(rectF4, f4, f4, fnVar);
                    unVar.p(rectF4);
                    unVar.C = (int) (i4 * 255.0f);
                    unVar.draw(canvas2);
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
                g55 g55Var = (g55) this.b;
                g55 g55Var2 = (g55) this.c;
                boolean drawChild = super.drawChild(canvas, view, j);
                op2 op2Var = (op2) this.d;
                if (view == op2Var.e) {
                    int i = lvb.a7;
                    g55Var.b(op2Var.getThemedColor(i));
                    g55Var.setBounds(0, 0, getWidth(), pl.m);
                    g55Var.draw(canvas);
                    float R0 = pl.R0(pl.n);
                    if (R0 > 0.0f) {
                        g55Var2.setAlpha((int) (R0 * 255.0f));
                        g55Var2.b(op2Var.getThemedColor(i));
                        g55Var2.setBounds(0, getHeight() - pl.n, getWidth(), getHeight());
                        g55Var2.draw(canvas);
                    }
                }
                return drawChild;
            case 7:
                Paint paint = (Paint) this.b;
                if (((m6b) this.d).e > 1) {
                    paint.setColor(lvb.v0(lvb.d6, (hvb) this.c));
                    RectF rectF = pl.P;
                    rectF.set(view.getX(), view.getY(), view.getX() + view.getWidth(), view.getY() + view.getHeight());
                    rectF.inset(-pl.M(1.66f), -pl.M(1.66f));
                    canvas.drawRoundRect(rectF, pl.M(13.0f), pl.M(13.0f), paint);
                }
                return super.drawChild(canvas, view, j);
            case 9:
                sfb sfbVar = ((ufb) this.d).f;
                if (view == sfbVar) {
                    canvas.save();
                    canvas.translate(((um) this.b).e(false, view.getX()), ((um) this.c).e(false, view.getY()));
                    sfbVar.a(canvas);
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
                float min = Math.min(((ta4) this.c).f, getWidth() - pl.M(24.0f));
                float width = getWidth() / 2.0f;
                float height = getHeight() / 2.0f;
                RectF rectF = (RectF) this.d;
                float f = min / 2.0f;
                rectF.set(width - f, height - (pl.M(38.0f) / 2.0f), width + f, (pl.M(38.0f) / 2.0f) + height);
                int M = pl.M(6.0f);
                hm0 hm0Var = (hm0) this.b;
                hm0Var.setBounds(((int) rectF.left) - M, ((int) rectF.top) - M, ((int) rectF.right) + M, ((int) rectF.bottom) + M);
                hm0Var.draw(canvas);
                return;
            case 10:
                super.onDraw(canvas);
                Paint paint = (Paint) this.b;
                paint.setColor(lvb.w0(null, lvb.p7, false));
                canvas.save();
                TextPaint textPaint = (TextPaint) this.c;
                canvas.translate((getMeasuredWidth() - textPaint.measureText("500")) - pl.M(8.0f), pl.O(7.0f));
                RectF rectF2 = (RectF) this.d;
                rectF2.set(0.0f, 0.0f, textPaint.measureText("500"), textPaint.getTextSize());
                rectF2.inset(-pl.M(6.0f), -pl.M(3.0f));
                float textSize = (textPaint.getTextSize() / 2.0f) + pl.M(3.0f);
                canvas.drawRoundRect(rectF2, textSize, textSize, paint);
                canvas.drawText("500", 0.0f, textPaint.getTextSize() - pl.O(2.0f), textPaint);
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
                if (((w8c) this.d).f != drawable && !super.verifyDrawable(drawable)) {
                    return false;
                }
                return true;
            default:
                return super.verifyDrawable(drawable);
        }
    }

    @Override
    public final void J(float f, int i) {
    }

    public b91(Context context) {
        super(context);
    }

    public b91(zs8 zs8Var, Context context) {
        super(context);
        this.c = zs8Var;
        this.d = new RectF();
        this.b = new Paint(1);
    }

    public b91(Context context, Paint paint, TextPaint textPaint) {
        super(context);
        this.b = paint;
        this.c = textPaint;
        this.d = new RectF();
    }

    public b91(ufb ufbVar, Context context) {
        super(context);
        this.d = ufbVar;
        j63 j63Var = j63.h;
        this.b = new um(this, 0L, 350L, j63Var);
        this.c = new um(this, 0L, 350L, j63Var);
    }

    public b91(op2 op2Var, Context context) {
        super(context);
        this.d = op2Var;
        this.b = new g55(2);
        this.c = new g55(8);
    }

    public b91(m9b m9bVar, Context context) {
        super(context);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        jwb.s(imageView, lvb.Fi, null, PorterDuff.Mode.MULTIPLY);
        addView(imageView, j0f.d(28, 28.0f, 0, 25.0f, 12.0f, 16.0f, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTypeface(pl.o());
        jwb.X(textView, lvb.G6, m9bVar.H0);
        textView.setTextSize(1, 14.0f);
        addView(textView, j0f.d(-1, -2.0f, 0, 68.0f, 8.0f, 16.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        jwb.X(textView2, lvb.y6, m9bVar.H0);
        textView2.setTextSize(1, 14.0f);
        addView(textView2, j0f.d(-1, -2.0f, 0, 68.0f, 28.0f, 16.0f, 8.0f));
    }

    public b91(r96 r96Var, Context context) {
        super(context);
        this.d = r96Var;
        p96 p96Var = new p96(this, context);
        this.c = p96Var;
        LinearLayout i = io9.i(context, 0);
        addView(i, j0f.e(-2, -1, 1));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(pl.o());
        i.addView(p96Var, j0f.o(-2, -1));
        i.addView(textView, j0f.r(-2, -2, 16));
        setPadding(0, pl.M(8.0f), 0, pl.M(8.0f));
        p96Var.a(false);
    }

    public b91(k91 k91Var, Context context) {
        super(context);
        hvb hvbVar;
        this.c = new ta4(0, this, j63.h, 350L, 0.0f);
        this.d = new RectF();
        setWillNotDraw(false);
        hm0 c = k91Var.getBaseSimpleGlass().c.c(this, null, false);
        hvbVar = ((e) k91Var).resourceProvider;
        c.q(x1e.l(hvbVar));
        c.r(pl.M(6.0f));
        c.s(pl.M(19.0f));
        this.b = c;
    }

    public b91(ug5 ug5Var, Context context) {
        super(context);
        this.c = ug5Var;
        this.d = new RectF();
        this.b = new Paint(1);
    }

    public b91(w8c w8cVar, Context context, hvb hvbVar) {
        super(context);
        this.d = w8cVar;
        Paint paint = new Paint(1);
        this.b = paint;
        this.c = new fn(this, hvbVar);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        w8cVar.f.setCallback(this);
    }

    public b91(m6b m6bVar, Context context, hvb hvbVar) {
        super(context);
        this.d = m6bVar;
        this.c = hvbVar;
        this.b = new Paint(1);
    }
}
