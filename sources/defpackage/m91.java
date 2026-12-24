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
public final class m91 extends FrameLayout implements nb4 {
    public final byte a = 6;
    public Object b;
    public Object c;
    public Object d;

    public m91(k0c k0cVar, Context context, boolean z) {
        super(context);
        mf0 mf0Var = new mf0(context);
        this.b = mf0Var;
        mf0Var.setRoundRadius(bm.M(23.0f));
        addView(mf0Var, n6f.d(46, 46.0f, 19, 21.0f, 6.0f, 0.0f, 6.0f));
        if (z) {
            addView(new up2(context, k0cVar), n6f.b(22.66f, 22.66f, 83, 48.66f, 0.0f, 0.0f, 3.6599998f));
        }
        TextView textView = new TextView(context);
        this.c = textView;
        vu8.w(textView, 1, 16.0f);
        r1c.X(textView, p0c.d5, k0cVar);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        addView(textView, n6f.d(-1, -2.0f, 51, 80.0f, 7.0f, 0.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 14.0f);
        r1c.X(textView2, p0c.t6, k0cVar);
        textView2.setSingleLine(true);
        textView2.setEllipsize(truncateAt);
        addView(textView2, n6f.d(-1, -2.0f, 51, 80.0f, 30.33f, 0.0f, 0.0f));
    }

    public final void a(TextView textView, boolean z) {
        float f;
        ob4 ob4Var = (ob4) this.c;
        CharSequence text = textView.getText();
        if (text != null) {
            f = textView.getPaint().measureText(text, 0, text.length());
        } else {
            f = 0.0f;
        }
        float M = f + bm.M(32.0f);
        if (z && ob4Var.f > 0.0f) {
            ob4Var.a(M);
            return;
        }
        ob4Var.c(M);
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
                pj5 pj5Var = (pj5) this.c;
                paint.setColor(pj5Var.getThemedColor(p0c.X5));
                canvas.save();
                canvas.translate(0.0f, -getTop());
                RectF rectF = (RectF) this.d;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                rectF.offset(0.0f, getTop());
                pj5Var.n0(canvas, rectF, paint);
                canvas.restore();
                super.dispatchDraw(canvas);
                return;
            case 5:
                RectF rectF2 = (RectF) this.d;
                super.dispatchDraw(canvas);
                Paint paint2 = (Paint) this.b;
                paint2.setColor(-1);
                zw8 zw8Var = (zw8) this.c;
                float width = ((getWidth() - (bm.O(5.0f) * 2.0f)) - bm.O((zw8Var.b - 1) << 1)) / zw8Var.b;
                float O = bm.O(5.0f);
                for (int i3 = 0; i3 < zw8Var.b; i3++) {
                    rectF2.set(O, bm.O(8.0f), O + width, bm.O(10.0f));
                    if (i3 < zw8Var.b - 1) {
                        i = 255;
                    } else {
                        i = 133;
                    }
                    paint2.setAlpha(i);
                    canvas.drawRoundRect(rectF2, bm.O(1.0f), bm.O(1.0f), paint2);
                    O += bm.O(2.0f) + width;
                }
                return;
            case 11:
                jec jecVar = (jec) this.d;
                io ioVar = jecVar.f;
                float i4 = ioVar.i();
                int i5 = (i4 > 0.0f ? 1 : (i4 == 0.0f ? 0 : -1));
                if (i5 > 0) {
                    z = true;
                } else {
                    z = false;
                }
                float V1 = bm.V1(0.5f, 1.0f, i4) * jecVar.M;
                float M = bm.M(10.0f);
                float M2 = bm.M(8.33f);
                float width2 = (getWidth() / 2.0f) + bm.M(12.0f);
                float M3 = bm.M(12.0f);
                float max = Math.max(M2 + M2, ioVar.c() + bm.M(10.0f));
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
                    RectF rectF3 = bm.P;
                    float f6 = max / f3;
                    rectF3.set((f2 - f6) - bm.M(1.33f), f5 - f, f6 + f2 + bm.M(1.33f), f5 + f);
                    bm.i3(rectF3, i4, rectF3.centerX(), rectF3.centerY());
                    float f7 = f * i4;
                    canvas2.drawRoundRect(rectF3, f7, f7, (Paint) this.b);
                    canvas2.restore();
                }
                if (i2 > 0) {
                    canvas2.save();
                    canvas2.scale(V1, V1, f2, f5);
                    RectF rectF4 = bm.P;
                    float f8 = max / f3;
                    rectF4.set(f2 - f8, f5 - f4, f2 + f8, f5 + f4);
                    rn rnVar = (rn) this.c;
                    rnVar.setColor(p0c.p1(i4, rnVar.b.a(p0c.u0(jecVar.G, rnVar.a), false)));
                    canvas2.drawRoundRect(rectF4, f4, f4, rnVar);
                    ioVar.p(rectF4);
                    ioVar.C = (int) (i4 * 255.0f);
                    ioVar.draw(canvas2);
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
                t75 t75Var = (t75) this.b;
                t75 t75Var2 = (t75) this.c;
                boolean drawChild = super.drawChild(canvas, view, j);
                gq2 gq2Var = (gq2) this.d;
                if (view == gq2Var.e) {
                    int i = p0c.U6;
                    t75Var.b(gq2Var.getThemedColor(i));
                    t75Var.setBounds(0, 0, getWidth(), bm.m);
                    t75Var.draw(canvas);
                    float T0 = bm.T0(bm.n);
                    if (T0 > 0.0f) {
                        t75Var2.setAlpha((int) (T0 * 255.0f));
                        t75Var2.b(gq2Var.getThemedColor(i));
                        t75Var2.setBounds(0, getHeight() - bm.n, getWidth(), getHeight());
                        t75Var2.draw(canvas);
                    }
                }
                return drawChild;
            case 7:
                Paint paint = (Paint) this.b;
                if (((zab) this.d).e > 1) {
                    paint.setColor(p0c.u0(p0c.X5, (k0c) this.c));
                    RectF rectF = bm.P;
                    rectF.set(view.getX(), view.getY(), view.getX() + view.getWidth(), view.getY() + view.getHeight());
                    rectF.inset(-bm.M(1.66f), -bm.M(1.66f));
                    canvas.drawRoundRect(rectF, bm.M(13.0f), bm.M(13.0f), paint);
                }
                return super.drawChild(canvas, view, j);
            case 9:
                nkb nkbVar = ((pkb) this.d).f;
                if (view == nkbVar) {
                    canvas.save();
                    canvas.translate(((gn) this.b).f(false, view.getX()), ((gn) this.c).f(false, view.getY()));
                    nkbVar.a(canvas);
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
                float min = Math.min(((ob4) this.c).f, getWidth() - bm.M(24.0f));
                float width = getWidth() / 2.0f;
                float height = getHeight() / 2.0f;
                RectF rectF = (RectF) this.d;
                float f = min / 2.0f;
                rectF.set(width - f, height - (bm.M(38.0f) / 2.0f), width + f, (bm.M(38.0f) / 2.0f) + height);
                int M = bm.M(6.0f);
                qm0 qm0Var = (qm0) this.b;
                qm0Var.setBounds(((int) rectF.left) - M, ((int) rectF.top) - M, ((int) rectF.right) + M, ((int) rectF.bottom) + M);
                qm0Var.draw(canvas);
                return;
            case 10:
                super.onDraw(canvas);
                Paint paint = (Paint) this.b;
                paint.setColor(p0c.v0(null, p0c.j7, false));
                canvas.save();
                TextPaint textPaint = (TextPaint) this.c;
                canvas.translate((getMeasuredWidth() - textPaint.measureText("500")) - bm.M(8.0f), bm.O(7.0f));
                RectF rectF2 = (RectF) this.d;
                rectF2.set(0.0f, 0.0f, textPaint.measureText("500"), textPaint.getTextSize());
                rectF2.inset(-bm.M(6.0f), -bm.M(3.0f));
                float textSize = (textPaint.getTextSize() / 2.0f) + bm.M(3.0f);
                canvas.drawRoundRect(rectF2, textSize, textSize, paint);
                canvas.drawText("500", 0.0f, textPaint.getTextSize() - bm.O(2.0f), textPaint);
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
                if (((jec) this.d).f != drawable && !super.verifyDrawable(drawable)) {
                    return false;
                }
                return true;
            default:
                return super.verifyDrawable(drawable);
        }
    }

    @Override
    public final void y(int i, float f, float f2, ob4 ob4Var) {
        invalidate();
    }

    @Override
    public final void o0(float f, int i) {
    }

    public m91(Context context) {
        super(context);
    }

    public m91(zw8 zw8Var, Context context) {
        super(context);
        this.c = zw8Var;
        this.d = new RectF();
        this.b = new Paint(1);
    }

    public m91(Context context, Paint paint, TextPaint textPaint) {
        super(context);
        this.b = paint;
        this.c = textPaint;
        this.d = new RectF();
    }

    public m91(pkb pkbVar, Context context) {
        super(context);
        this.d = pkbVar;
        a73 a73Var = a73.h;
        this.b = new gn(this, 0L, 350L, a73Var);
        this.c = new gn(this, 0L, 350L, a73Var);
    }

    public m91(gq2 gq2Var, Context context) {
        super(context);
        this.d = gq2Var;
        this.b = new t75(2);
        this.c = new t75(8);
    }

    public m91(ydb ydbVar, Context context) {
        super(context);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        r1c.s(imageView, p0c.xi, null, PorterDuff.Mode.MULTIPLY);
        addView(imageView, n6f.d(28, 28.0f, 0, 25.0f, 12.0f, 16.0f, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTypeface(bm.o());
        r1c.X(textView, p0c.A6, ydbVar.H0);
        textView.setTextSize(1, 14.0f);
        addView(textView, n6f.d(-1, -2.0f, 0, 68.0f, 8.0f, 16.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        r1c.X(textView2, p0c.s6, ydbVar.H0);
        textView2.setTextSize(1, 14.0f);
        addView(textView2, n6f.d(-1, -2.0f, 0, 68.0f, 28.0f, 16.0f, 8.0f));
    }

    public m91(v91 v91Var, Context context) {
        super(context);
        k0c k0cVar;
        this.c = new ob4(0, this, a73.h, 350L, 0.0f);
        this.d = new RectF();
        setWillNotDraw(false);
        qm0 c = v91Var.getBaseSimpleGlass().c.c(this, null, false);
        k0cVar = ((e) v91Var).resourceProvider;
        c.q(v7e.m(k0cVar));
        c.r(bm.M(6.0f));
        c.s(bm.M(19.0f));
        this.b = c;
    }

    public m91(oc6 oc6Var, Context context) {
        super(context);
        this.d = oc6Var;
        mc6 mc6Var = new mc6(this, context);
        this.c = mc6Var;
        LinearLayout i = nu9.i(context, 0);
        addView(i, n6f.e(-2, -1, 1));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(bm.o());
        i.addView(mc6Var, n6f.o(-2, -1));
        i.addView(textView, n6f.r(-2, -2, 16));
        setPadding(0, bm.M(8.0f), 0, bm.M(8.0f));
        mc6Var.a(false);
    }

    public m91(pj5 pj5Var, Context context) {
        super(context);
        this.c = pj5Var;
        this.d = new RectF();
        this.b = new Paint(1);
    }

    public m91(jec jecVar, Context context, k0c k0cVar) {
        super(context);
        this.d = jecVar;
        Paint paint = new Paint(1);
        this.b = paint;
        this.c = new rn(this, k0cVar);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        jecVar.f.setCallback(this);
    }

    public m91(zab zabVar, Context context, k0c k0cVar) {
        super(context);
        this.d = zabVar;
        this.c = k0cVar;
        this.b = new Paint(1);
    }
}
