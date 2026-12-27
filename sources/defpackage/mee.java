package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.View;
public class mee extends View {
    public final TextPaint H;
    public e4a I;
    public ValueAnimator J;
    public float K;
    public boolean L;
    public int M;
    public int N;
    public int O;
    public CharSequence P;
    public int Q;
    public short R;
    public d93 S;
    public float T;
    public int U;
    public boolean V;
    public StaticLayout W;
    public int a;
    public StaticLayout a0;
    public String b;
    public StaticLayout b0;
    public int c;
    public float c0;
    public final TextPaint d;
    public float d0;
    public final Paint e;
    public float e0;
    public final RectF f;
    public float f0;
    public int h;
    public int n;
    public Drawable r;
    public StaticLayout s;
    public Drawable w;
    public StaticLayout x;
    public int y;

    public mee(Context context) {
        super(context);
        TextPaint textPaint = new TextPaint(1);
        this.d = textPaint;
        this.e = new Paint(1);
        this.f = new RectF();
        TextPaint textPaint2 = new TextPaint(1);
        this.H = textPaint2;
        this.K = 1.0f;
        this.Q = ord.mf;
        this.R = (short) 150;
        this.T = 18.0f;
        this.U = -1;
        this.e0 = 1.0f;
        this.f0 = 1.0f;
        textPaint.setTextSize(an.M(13.0f));
        textPaint.setTypeface(an.o());
        de9.o(textPaint2, an.M(15.0f));
    }

    public final void a(java.lang.CharSequence r12, boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mee.a(java.lang.CharSequence, boolean):void");
    }

    @Override
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        e4a e4aVar = this.I;
        if (e4aVar != null) {
            e4aVar.setState(getDrawableState());
        }
    }

    public krd getResourceProvider() {
        return null;
    }

    public float getTopOffset() {
        return 0.0f;
    }

    @Override
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        e4a e4aVar = this.I;
        if (e4aVar != null) {
            e4aVar.jumpToCurrentState();
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int i;
        float f;
        float f2;
        int i2;
        int i3;
        float f3;
        float f4;
        float v;
        int i4;
        float f5;
        float v2;
        float f6;
        int i5;
        StaticLayout staticLayout = this.s;
        if (isEnabled()) {
            i = this.Q;
        } else {
            i = ord.s6;
        }
        int u0 = ord.u0(i, getResourceProvider());
        int i6 = this.M;
        TextPaint textPaint = this.H;
        if (i6 != u0) {
            this.M = u0;
            textPaint.setColor(u0);
        }
        int u02 = ord.u0(ord.De, getResourceProvider());
        int i7 = this.N;
        TextPaint textPaint2 = this.d;
        if (i7 != u02) {
            this.N = u02;
            textPaint2.setColor(u02);
        }
        int u03 = ord.u0(ord.eg, getResourceProvider());
        int i8 = this.O;
        Paint paint = this.e;
        if (i8 != u03) {
            this.O = u03;
            paint.setColor(u03);
        }
        if (getParent() != null) {
            int measuredWidth = getMeasuredWidth();
            int measuredWidth2 = (getMeasuredWidth() - measuredWidth) / 2;
            if (this.n != ord.u0(this.Q, getResourceProvider()) || this.I == null) {
                int M = an.M(60.0f);
                int u04 = ord.u0(this.Q, getResourceProvider());
                this.n = u04;
                e4a g0 = ord.g0(M, 0, gr2.p(u04, 26));
                this.I = g0;
                g0.setCallback(this);
            }
            if (getLeft() + measuredWidth2 <= 0) {
                i5 = measuredWidth2 - an.M(20.0f);
            } else {
                i5 = measuredWidth2;
            }
            int i9 = measuredWidth2 + measuredWidth;
            if (i9 > ((View) getParent()).getMeasuredWidth()) {
                i9 += an.M(20.0f);
            }
            int i10 = measuredWidth / 2;
            this.I.setBounds(i5, (getMeasuredHeight() / 2) - i10, i9, (getMeasuredHeight() / 2) + i10);
            this.I.draw(canvas);
        }
        if (this.s != null) {
            canvas.save();
            if (this.K != 1.0f) {
                if (this.W != null) {
                    int alpha = textPaint.getAlpha();
                    float V1 = an.V1(this.d0, this.y, this.K);
                    float measuredWidth3 = ((getMeasuredWidth() - V1) / 2.0f) - (this.h / 2.0f);
                    f = 2.0f;
                    float topOffset = getTopOffset() + ((getMeasuredHeight() - this.s.getHeight()) / 2.0f);
                    float M2 = an.M(this.T);
                    f2 = 6.0f;
                    if (this.L) {
                        f6 = 1.0f;
                    } else {
                        f6 = -1.0f;
                    }
                    float f7 = M2 * f6;
                    canvas.save();
                    canvas.translate(measuredWidth3, topOffset);
                    this.W.draw(canvas);
                    canvas.clipRect(this.c0 - an.M(1.0f), -an.M(3.0f), V1 + an.M(4.0f), an.M(3.0f) + this.s.getHeight());
                    canvas.save();
                    canvas.translate(this.c0, (-f7) * this.K);
                    float f8 = alpha;
                    textPaint.setAlpha((int) ((1.0f - this.K) * f8));
                    this.a0.draw(canvas);
                    canvas.restore();
                    canvas.translate(this.c0, (1.0f - this.K) * f7);
                    textPaint.setAlpha((int) (f8 * this.K));
                    this.b0.draw(canvas);
                    textPaint.setAlpha(alpha);
                    canvas.restore();
                } else {
                    f = 2.0f;
                    f2 = 6.0f;
                    if (this.x != null) {
                        int alpha2 = textPaint.getAlpha();
                        canvas.save();
                        canvas.translate(((getMeasuredWidth() - this.x.getWidth()) / 2) - (this.h / 2), getTopOffset() + ((getMeasuredHeight() - this.s.getHeight()) / 2));
                        Drawable drawable = this.w;
                        if (drawable != null) {
                            i3 = an.M(3.0f) + (drawable.getIntrinsicWidth() / 2);
                        } else {
                            i3 = 0;
                        }
                        float f9 = i3;
                        if (this.L) {
                            f3 = -1.0f;
                        } else {
                            f3 = 1.0f;
                        }
                        canvas.translate(f9, f3 * an.M(this.T) * this.K);
                        Drawable drawable2 = this.w;
                        if (drawable2 != null) {
                            f4 = 3.0f;
                            drawable2.setBounds((-drawable2.getIntrinsicWidth()) - an.M(6.0f), an.M(1.0f) + ((this.s.getHeight() - this.w.getIntrinsicHeight()) / 2), -an.M(6.0f), an.M(1.0f) + ((this.w.getIntrinsicHeight() + this.s.getHeight()) / 2));
                            Drawable drawable3 = this.w;
                            float f10 = alpha2;
                            float f11 = this.e0;
                            if (f11 >= 1.0f) {
                                v2 = 1.0f - this.K;
                            } else {
                                v2 = xr1.v(this.f0, f11, 1.0f, 0.0f);
                            }
                            drawable3.setAlpha((int) (v2 * f10));
                            this.w.draw(canvas);
                        } else {
                            f4 = 3.0f;
                        }
                        if (this.U != -1 && isEnabled()) {
                            textPaint.setColor(ord.u0(this.U, getResourceProvider()));
                        }
                        float f12 = alpha2;
                        float f13 = this.e0;
                        if (f13 >= 1.0f) {
                            v = 1.0f - this.K;
                        } else {
                            v = xr1.v(this.f0, f13, 1.0f, 0.0f);
                        }
                        textPaint.setAlpha((int) (v * f12));
                        this.x.draw(canvas);
                        if (this.U != -1) {
                            textPaint.setColor(this.M);
                        }
                        canvas.restore();
                        canvas.save();
                        canvas.translate(((getMeasuredWidth() - this.y) / 2) - (this.h / 2), getTopOffset() + ((getMeasuredHeight() - this.s.getHeight()) / 2));
                        Drawable drawable4 = this.r;
                        if (drawable4 != null) {
                            i4 = an.M(f4) + (drawable4.getIntrinsicWidth() / 2);
                        } else {
                            i4 = 0;
                        }
                        float f14 = i4;
                        if (this.L) {
                            f5 = 1.0f;
                        } else {
                            f5 = -1.0f;
                        }
                        canvas.translate(f14, (1.0f - this.K) * f5 * an.M(this.T));
                        Drawable drawable5 = this.r;
                        if (drawable5 != null) {
                            drawable5.setBounds((-drawable5.getIntrinsicWidth()) - an.M(6.0f), an.M(1.0f) + ((this.s.getHeight() - this.r.getIntrinsicHeight()) / 2), -an.M(6.0f), an.M(1.0f) + ((this.r.getIntrinsicHeight() + this.s.getHeight()) / 2));
                            this.r.setAlpha((int) (this.K * f12));
                            this.r.draw(canvas);
                        }
                        textPaint.setAlpha((int) (f12 * this.K));
                        this.s.draw(canvas);
                        canvas.restore();
                        textPaint.setAlpha(alpha2);
                    }
                }
                canvas.restore();
            } else {
                f = 2.0f;
                f2 = 6.0f;
            }
            this.U = -1;
            int measuredWidth4 = ((getMeasuredWidth() - this.y) / 2) - (this.h / 2);
            Drawable drawable6 = this.r;
            if (drawable6 != null) {
                i2 = an.M(3.0f) + (drawable6.getIntrinsicWidth() / 2);
            } else {
                i2 = 0;
            }
            canvas.translate(measuredWidth4 + i2, getTopOffset() + ((getMeasuredHeight() - this.s.getHeight()) / 2));
            Drawable drawable7 = this.r;
            if (drawable7 != null) {
                drawable7.setBounds((-drawable7.getIntrinsicWidth()) - an.M(f2), an.M(1.0f) + ((this.s.getHeight() - this.r.getIntrinsicHeight()) / 2), -an.M(f2), an.M(1.0f) + ((this.r.getIntrinsicHeight() + this.s.getHeight()) / 2));
                this.r.setAlpha(255);
                this.r.draw(canvas);
            }
            this.s.draw(canvas);
            canvas.restore();
        } else {
            f = 2.0f;
            f2 = 6.0f;
        }
        if (this.b != null && staticLayout != null) {
            int ceil = (int) Math.ceil(staticLayout.getLineWidth(0));
            int M3 = an.M(f2) + ((((getMeasuredWidth() - ceil) / 2) + ceil) - (this.h / 2));
            float M4 = an.M(10.0f) + (getMeasuredHeight() / 2);
            RectF rectF = this.f;
            rectF.set(M3, (getMeasuredHeight() / 2) - an.M(10.0f), M3 + this.h, M4);
            canvas.drawRoundRect(rectF, an.M(10.0f), an.M(10.0f), paint);
            canvas.drawText(this.b, rectF.centerX() - (this.c / f), rectF.top + an.M(14.5f), textPaint2);
        }
    }

    public void setCounter(int i) {
        if (this.a != i) {
            this.a = i;
            if (i == 0) {
                this.b = null;
                this.h = 0;
            } else {
                String p0 = an.p0(i, 0);
                this.b = p0;
                this.c = (int) Math.ceil(this.d.measureText(p0));
                int max = Math.max(an.M(20.0f), an.M(12.0f) + this.c);
                if (this.h != max) {
                    this.h = max;
                }
            }
            invalidate();
        }
    }

    public void setReplaceOutEnd(float f) {
        this.e0 = f;
    }

    public void setRollChangedWords(boolean z) {
        this.V = z;
    }

    public void setText(CharSequence charSequence) {
        Typeface o = an.o();
        TextPaint textPaint = this.H;
        textPaint.setTypeface(o);
        this.y = (int) Math.ceil(Layout.getDesiredWidth(charSequence, textPaint));
        this.r = null;
        this.s = new StaticLayout(charSequence, textPaint, this.y, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
        setContentDescription(charSequence);
        invalidate();
    }

    public void setTextColorKey(int i) {
        ValueAnimator valueAnimator;
        if (this.Q != i && (valueAnimator = this.J) != null && valueAnimator.isRunning() && this.x != null) {
            this.U = this.Q;
        }
        this.Q = i;
        invalidate();
    }

    public void setTextInfo(CharSequence charSequence) {
        TextPaint textPaint = this.H;
        textPaint.setTypeface(null);
        this.y = (int) Math.ceil(Layout.getDesiredWidth(charSequence, textPaint));
        this.r = null;
        this.s = new StaticLayout(charSequence, textPaint, this.y + 1, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
        setContentDescription(charSequence);
        invalidate();
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        e4a e4aVar = this.I;
        if (e4aVar != null) {
            if (e4aVar != drawable && !super.verifyDrawable(drawable)) {
                return false;
            }
            return true;
        }
        return super.verifyDrawable(drawable);
    }
}
