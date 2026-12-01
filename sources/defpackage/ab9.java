package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.View;
import android.view.ViewConfiguration;
import java.util.HashSet;
public final class ab9 extends View implements vsb {
    public float E;
    public boolean F;
    public float G;
    public float H;
    public final TextPaint I;
    public String J;
    private Path K;
    private Path L;
    public final float[] M;
    public float N;
    public float O;
    public float P;
    public long Q;
    public final int R;
    public final int S;
    public int T;
    public int U;
    public boolean V;
    public float W;
    public boolean a;
    public final int[] a0;
    public final RectF b;
    public boolean b0;
    public final Paint c;
    public final float c0;
    public final Paint d;
    public final Drawable d0;
    public float e;
    public final Drawable e0;
    public float f;
    public ul0 f0;
    public ul0 g0;
    public float h;
    public final boolean h0;
    public int i0;
    public final g87 j0;
    public int k0;
    public float l0;
    public boolean m0;
    public boolean n;
    public long n0;
    public float o0;
    public float p0;
    public final tb9 q0;
    public StaticLayout r;
    public StaticLayout s;
    public StaticLayout w;
    public StaticLayout x;
    public StaticLayout y;

    public ab9(tb9 tb9Var, Context context, int i) {
        super(context);
        int i2;
        float f;
        float f2;
        ysb ysbVar = tb9Var.o2;
        this.q0 = tb9Var;
        this.a = true;
        this.b = new RectF();
        this.c = new Paint(1);
        Paint paint = new Paint(1);
        this.d = paint;
        this.E = 1.0f;
        TextPaint textPaint = new TextPaint(1);
        this.I = textPaint;
        this.K = new Path();
        this.L = new Path();
        this.M = new float[8];
        this.a0 = new int[2];
        this.j0 = new g87(this, (byte) 15);
        this.p0 = 1.0f;
        this.S = i;
        if (i == 0) {
            textPaint.setTextSize(gl.M(45.0f));
            this.h0 = ve6.a0;
        } else {
            this.h0 = false;
            mm9.o(textPaint, gl.M(13.0f));
            int i3 = ctb.d6;
            paint.setColor(ctb.v0(i3, ysbVar));
            Drawable mutate = context.getDrawable(2131230913).mutate();
            this.e0 = mutate;
            mutate.setColorFilter(new PorterDuffColorFilter(yn2.f(0.1f, ctb.v0(i3, ysbVar), -1), PorterDuff.Mode.MULTIPLY));
        }
        for (int i4 = 0; i4 < 8; i4++) {
            this.M[i4] = gl.M(44.0f);
        }
        if (this.h0) {
            f = 10.0f;
        } else {
            if (i == 0) {
                i2 = 132;
            } else {
                i2 = 240;
            }
            f = i2 - 15;
        }
        int M = gl.M(f);
        this.R = M;
        if (tb9Var.g1()) {
            if (this.h0) {
                f2 = -4.0f;
            } else {
                f2 = 6.0f;
            }
            this.R = gl.M(f2) + M;
        }
        d();
        setFocusableInTouchMode(true);
        this.c0 = ViewConfiguration.get(context).getScaledTouchSlop();
        this.d0 = context.getDrawable(2131231073);
    }

    public final void a(wl0 wl0Var, zl0 zl0Var) {
        tb9 tb9Var = this.q0;
        ul0 c = wl0Var.c(tb9Var.e1, zl0Var, false);
        this.f0 = c;
        c.r(gl.M(4.0f));
        this.f0.s(gl.M(24.0f));
        ul0 c2 = wl0Var.c(tb9Var.e1, zl0Var, false);
        this.g0 = c2;
        c2.r(gl.M(6.0f));
        this.g0.v(gl.M(4.0f));
        this.g0.s(gl.M(14.0f));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ctb.m7));
        hashSet.add(Integer.valueOf(ctb.l7));
        hashSet.add(Integer.valueOf(ctb.n7));
        hashSet.add(Integer.valueOf(ctb.G6));
        hashSet.add(Integer.valueOf(ctb.d6));
    }

    public final void b(boolean z) {
        tb9 tb9Var = this.q0;
        jc9 layoutManager = tb9Var.getLayoutManager();
        if (layoutManager instanceof b86) {
            b86 b86Var = (b86) layoutManager;
            boolean z2 = true;
            if (b86Var.o) {
                bc9 adapter = tb9Var.getAdapter();
                if (adapter instanceof bb9) {
                    bb9 bb9Var = (bb9) adapter;
                    float f = this.e;
                    int[] iArr = this.a0;
                    bb9Var.G(tb9Var, f, iArr);
                    if (z) {
                        b86Var.g1(iArr[0], (-iArr[1]) + tb9Var.v1);
                    }
                    String F = bb9Var.F(iArr[0]);
                    if (F == null) {
                        StaticLayout staticLayout = this.r;
                        if (staticLayout != null) {
                            this.s = staticLayout;
                        }
                        this.r = null;
                    } else if (!F.equals(this.J)) {
                        this.J = F;
                        int i = this.S;
                        TextPaint textPaint = this.I;
                        if (i == 0) {
                            this.r = new StaticLayout(F, textPaint, 1000, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                        } else {
                            this.w = this.r;
                            int measureText = ((int) textPaint.measureText(F)) + 1;
                            Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                            this.r = new StaticLayout(F, textPaint, measureText, alignment, 1.0f, 0.0f, false);
                            if (this.w != null) {
                                String[] split = F.split(" ");
                                String[] split2 = this.w.getText().toString().split(" ");
                                if (split != null && split2 != null && split.length == 2 && split2.length == 2 && split[1].equals(split2[1])) {
                                    String charSequence = this.w.getText().toString();
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
                                    spannableStringBuilder.setSpan(new jz2((byte) 1), split2[0].length(), charSequence.length(), 0);
                                    this.w = new StaticLayout(spannableStringBuilder, textPaint, ((int) textPaint.measureText(charSequence)) + 1, alignment, 1.0f, 0.0f, false);
                                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(F);
                                    spannableStringBuilder2.setSpan(new jz2((byte) 1), split[0].length(), F.length(), 0);
                                    this.x = new StaticLayout(spannableStringBuilder2, textPaint, measureText, alignment, 1.0f, 0.0f, false);
                                    SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(F);
                                    spannableStringBuilder3.setSpan(new jz2((byte) 1), 0, split[0].length(), 0);
                                    this.y = new StaticLayout(spannableStringBuilder3, textPaint, measureText, alignment, 1.0f, 0.0f, false);
                                } else {
                                    this.x = this.r;
                                    this.y = null;
                                }
                                this.H = this.w.getWidth();
                                this.E = 0.0f;
                                if (getProgress() <= this.G) {
                                    z2 = false;
                                }
                                this.F = z2;
                            }
                            this.G = getProgress();
                        }
                        this.s = null;
                        if (this.r.getLineCount() > 0) {
                            this.r.getLineWidth(0);
                            this.r.getLineLeft(0);
                            if (this.h0) {
                                this.N = (((gl.M(88.0f) - this.r.getLineWidth(0)) / 2.0f) + gl.M(10.0f)) - this.r.getLineLeft(0);
                            } else {
                                this.N = ((gl.M(88.0f) - this.r.getLineWidth(0)) / 2.0f) - this.r.getLineLeft(0);
                            }
                            this.O = (gl.M(88.0f) - this.r.getHeight()) / 2;
                        }
                    }
                }
            }
        }
    }

    public final void c() {
        if (this.S != 1) {
            return;
        }
        if (!this.V) {
            this.V = true;
            invalidate();
        }
        g87 g87Var = this.j0;
        gl.r(g87Var);
        gl.e3(g87Var, 2000L);
    }

    public final void d() {
        int o;
        ysb ysbVar = this.q0.o2;
        int i = this.S;
        if (i == 0) {
            o = ctb.v0(ctb.m7, ysbVar);
        } else {
            o = yn2.o(-16777216, 102);
        }
        this.T = o;
        this.U = ctb.v0(ctb.l7, ysbVar);
        this.c.setColor(this.T);
        TextPaint textPaint = this.I;
        if (i == 0) {
            textPaint.setColor(ctb.v0(ctb.n7, ysbVar));
        } else {
            textPaint.setColor(ctb.v0(ctb.G6, ysbVar));
        }
        invalidate();
    }

    @Override
    public float getAlpha() {
        return this.p0;
    }

    public float getProgress() {
        return this.e;
    }

    public int getScrollBarY() {
        return gl.M(17.0f) + ((int) Math.ceil((getMeasuredHeight() - gl.M(54.0f)) * this.e));
    }

    @Override
    public final boolean isPressed() {
        return this.n;
    }

    @Override
    public final void layout(int i, int i2, int i3, int i4) {
        if (!this.q0.I1) {
            return;
        }
        super.layout(i, i2, i3, i4);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int i;
        float f;
        char c;
        float f2;
        float f3;
        int i2;
        float f4;
        int i3;
        int i4;
        float f5;
        float M;
        float M2;
        float f6;
        float f7;
        if (this.a) {
            i = getPaddingTop();
        } else {
            i = 0;
        }
        int ceil = i + ((int) Math.ceil(((getMeasuredHeight() - i) - gl.M(54.0f)) * this.e));
        int i5 = this.R;
        float f8 = i5;
        RectF rectF = this.b;
        rectF.set(f8, gl.M(12.0f) + ceil, gl.M(5.0f) + i5, gl.M(42.0f) + ceil);
        int i6 = this.S;
        Paint paint = this.c;
        if (i6 == 0) {
            f = 8.0f;
            c = 2;
            paint.setColor(yn2.f(this.P, this.T, this.U));
            canvas.drawRoundRect(rectF, gl.M(2.0f), gl.M(2.0f), paint);
            f4 = 2.0f;
            f2 = 24.0f;
            f3 = 4.0f;
            i2 = 0;
        } else {
            f = 8.0f;
            c = 2;
            int i7 = ctb.d6;
            tb9 tb9Var = this.q0;
            f2 = 24.0f;
            paint.setColor(yn2.f(0.1f, ctb.v0(i7, tb9Var.o2), -1));
            float M3 = gl.M(27.0f) + ceil;
            ul0 ul0Var = this.f0;
            if (ul0Var != null) {
                f3 = 4.0f;
                i2 = 0;
                ul0Var.setBounds(gl.M(-20.0f) + i5, gl.M(-1.0f) + ceil, gl.M(36.0f) + i5, gl.M(55.0f) + ceil);
                this.f0.draw(canvas);
                f4 = 2.0f;
            } else {
                f3 = 4.0f;
                i2 = 0;
                int measuredWidth = getMeasuredWidth();
                Drawable drawable = this.d0;
                f4 = 2.0f;
                drawable.setBounds(measuredWidth - drawable.getIntrinsicWidth(), (int) (M3 - (drawable.getIntrinsicHeight() / 2)), getMeasuredWidth(), (int) (M3 + (drawable.getIntrinsicHeight() / 2)));
                drawable.draw(canvas);
                canvas.drawCircle(gl.M(8.0f) + i5, gl.M(27.0f) + ceil, gl.M(24.0f), paint);
            }
            paint.setColor(ctb.v0(ctb.G6, tb9Var.o2));
            canvas.save();
            canvas.translate(gl.M(f3) + i5, (gl.M(f4) * this.P) + gl.M(34.0f) + ceil);
            canvas.drawPath(this.L, paint);
            canvas.restore();
            canvas.save();
            canvas.translate(gl.M(f3) + i5, (gl.M(24.0f) + ceil) - (gl.M(f4) * this.P));
            canvas.rotate(180.0f, 0.0f, -gl.M(f4));
            canvas.drawPath(this.L, paint);
            canvas.restore();
        }
        if (i6 == 0) {
            if (this.m0 || this.P != 0.0f) {
                paint.setAlpha((int) (this.P * 255.0f));
                int M4 = gl.M(30.0f) + ceil;
                int M5 = ceil - gl.M(46.0f);
                if (M5 <= gl.M(12.0f)) {
                    f5 = gl.M(12.0f) - M5;
                    M5 = gl.M(12.0f);
                } else {
                    f5 = 0.0f;
                }
                canvas.translate(gl.M(10.0f), M5);
                if (f5 <= gl.M(29.0f)) {
                    M = gl.M(44.0f);
                    M2 = ((f5 / gl.M(29.0f)) * gl.M(40.0f)) + gl.M(f3);
                } else {
                    M = ((1.0f - ((f5 - gl.M(29.0f)) / gl.M(29.0f))) * gl.M(40.0f)) + gl.M(f3);
                    M2 = gl.M(44.0f);
                }
                float[] fArr = this.M;
                boolean z = this.h0;
                if (!z ? fArr[c] != M || fArr[4] != M2 : fArr[i2] != M || fArr[6] != M2) {
                    if (z) {
                        fArr[1] = M;
                        fArr[i2] = M;
                        fArr[7] = M2;
                        fArr[6] = M2;
                    } else {
                        fArr[3] = M;
                        fArr[c] = M;
                        fArr[5] = M2;
                        fArr[4] = M2;
                    }
                    this.K.reset();
                    if (z) {
                        f7 = gl.M(10.0f);
                        f6 = 98.0f;
                    } else {
                        f6 = 88.0f;
                        f7 = 0.0f;
                    }
                    rectF.set(f7, 0.0f, gl.M(f6), gl.M(88.0f));
                    this.K.addRoundRect(rectF, fArr, Path.Direction.CW);
                    this.K.close();
                }
                StaticLayout staticLayout = this.r;
                if (staticLayout == null) {
                    staticLayout = this.s;
                }
                if (staticLayout != null) {
                    canvas.save();
                    float f9 = this.P;
                    canvas.scale(f9, f9, f8, M4 - M5);
                    canvas.drawPath(this.K, paint);
                    canvas.translate(this.N, this.O);
                    staticLayout.draw(canvas);
                    canvas.restore();
                }
            }
        } else if (i6 == 1) {
            if (this.r != null && this.W != 0.0f) {
                canvas.save();
                float f10 = (this.W * 0.3f) + 0.7f;
                canvas.scale(f10, f10, rectF.right - gl.M(12.0f), rectF.centerY());
                float centerY = rectF.centerY();
                float M6 = (rectF.left - (gl.M(30.0f) * this.P)) - gl.M(f);
                this.r.getHeight();
                rectF.set((M6 - (((1.0f - this.E) * this.H) + (this.E * this.r.getWidth()))) - gl.M(36.0f), (centerY - (this.r.getHeight() / f4)) - gl.M(f), M6 - gl.M(12.0f), (this.r.getHeight() / f4) + centerY + gl.M(f));
                Paint paint2 = this.d;
                int alpha = paint2.getAlpha();
                TextPaint textPaint = this.I;
                int alpha2 = textPaint.getAlpha();
                paint2.setAlpha((int) (alpha * this.W));
                if (this.g0 != null) {
                    Rect rect = gl.Q;
                    rectF.round(rect);
                    rect.inset(-gl.M(f3), -gl.M(f3));
                    this.g0.setBounds(rect);
                    this.g0.setAlpha((int) (this.W * 255.0f));
                    this.g0.draw(canvas);
                } else {
                    Drawable drawable2 = this.e0;
                    drawable2.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
                    drawable2.setAlpha((int) (this.W * 255.0f));
                    drawable2.draw(canvas);
                }
                float f11 = this.E;
                if (f11 != 1.0f) {
                    float f12 = f11 + 0.10666667f;
                    this.E = f12;
                    if (f12 > 1.0f) {
                        this.E = 1.0f;
                    } else {
                        invalidate();
                    }
                }
                if (this.E != 1.0f) {
                    canvas.save();
                    rectF.inset(gl.M(f3), gl.M(f4));
                    canvas.clipRect(rectF);
                    if (this.w != null) {
                        textPaint.setAlpha((int) ((1.0f - this.E) * alpha2 * this.W));
                        canvas.save();
                        float width = (M6 - this.w.getWidth()) - gl.M(f2);
                        float height = centerY - (this.w.getHeight() / f4);
                        if (this.F) {
                            i4 = -1;
                        } else {
                            i4 = 1;
                        }
                        canvas.translate(width, (gl.M(15.0f) * i4 * this.E) + height);
                        this.w.draw(canvas);
                        canvas.restore();
                    }
                    if (this.x != null) {
                        textPaint.setAlpha((int) (alpha2 * this.W * this.E));
                        canvas.save();
                        float width2 = (M6 - this.x.getWidth()) - gl.M(f2);
                        float height2 = centerY - (this.x.getHeight() / f4);
                        if (this.F) {
                            i3 = 1;
                        } else {
                            i3 = -1;
                        }
                        canvas.translate(width2, of4.A(1.0f, this.E, gl.M(15.0f) * i3, height2));
                        this.x.draw(canvas);
                        canvas.restore();
                    }
                    if (this.y != null) {
                        textPaint.setAlpha((int) (alpha2 * this.W));
                        canvas.save();
                        mm9.m(this.y.getHeight(), f4, centerY, (M6 - this.y.getWidth()) - gl.M(f2), canvas);
                        this.y.draw(canvas);
                        canvas.restore();
                    }
                    canvas.restore();
                } else {
                    textPaint.setAlpha((int) (alpha2 * this.W));
                    canvas.save();
                    canvas.translate((M6 - this.r.getWidth()) - gl.M(f2), of4.A(1.0f, this.E, gl.M(15.0f), centerY - (this.r.getHeight() / 2.0f)));
                    this.r.draw(canvas);
                    canvas.restore();
                }
                paint2.setAlpha(alpha);
                textPaint.setAlpha(alpha2);
                canvas.restore();
            } else {
                ul0 ul0Var2 = this.g0;
                if (ul0Var2 != null) {
                    ul0Var2.setAlpha(i2);
                }
            }
        }
        long currentTimeMillis = System.currentTimeMillis();
        long j = currentTimeMillis - this.Q;
        if (j < 0 || j > 17) {
            j = 17;
        }
        boolean z2 = this.m0;
        if ((z2 && this.r != null && this.P < 1.0f) || ((!z2 || this.r == null) && this.P > 0.0f)) {
            this.Q = currentTimeMillis;
            invalidate();
            if (this.m0 && this.r != null) {
                float f13 = (((float) j) / 120.0f) + this.P;
                this.P = f13;
                if (f13 > 1.0f) {
                    this.P = 1.0f;
                }
            } else {
                float f14 = this.P - (((float) j) / 120.0f);
                this.P = f14;
                if (f14 < 0.0f) {
                    this.P = 0.0f;
                }
            }
        }
        boolean z3 = this.V;
        float f15 = this.W;
        if (z3) {
            if (f15 != 1.0f) {
                float f16 = (((float) j) / 120.0f) + f15;
                this.W = f16;
                if (f16 > 1.0f) {
                    this.W = 1.0f;
                }
                invalidate();
            }
        } else if (f15 != 0.0f) {
            float f17 = f15 - (((float) j) / 120.0f);
            this.W = f17;
            if (f17 < 0.0f) {
                this.W = 0.0f;
            }
            invalidate();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        if (this.S == 0) {
            f = 132.0f;
        } else {
            f = 240.0f;
        }
        setMeasuredDimension(gl.M(f), View.MeasureSpec.getSize(i2));
        this.L.reset();
        this.L.setLastPoint(0.0f, 0.0f);
        this.L.lineTo(gl.M(4.0f), -gl.M(4.0f));
        this.L.lineTo(-gl.M(4.0f), -gl.M(4.0f));
        this.L.close();
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ab9.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public void setAlpha(float f) {
        if (this.p0 != f) {
            this.p0 = f;
            super.setAlpha(f * this.o0);
        }
    }

    public void setIsVisible(boolean z) {
        float f;
        if (this.b0 != z) {
            this.b0 = z;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            this.o0 = f;
            super.setAlpha(this.p0 * f);
        }
    }

    public void setProgress(float f) {
        this.e = f;
        invalidate();
    }

    public void setVisibilityAlpha(float f) {
        if (this.o0 != f) {
            this.o0 = f;
            super.setAlpha(this.p0 * f);
        }
    }

    @Override
    public final void updateColors() {
        int f;
        try {
            d();
            if (this.S != 0) {
                int v0 = ctb.v0(ctb.d6, this.q0.o2);
                this.d.setColor(v0);
                Drawable drawable = this.e0;
                if (drawable != null && (f = yn2.f(0.1f, v0, -1)) != this.k0) {
                    this.k0 = f;
                    drawable.setColorFilter(new PorterDuffColorFilter(f, PorterDuff.Mode.MULTIPLY));
                }
            }
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }
}
