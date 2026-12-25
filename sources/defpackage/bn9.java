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
public final class bn9 extends View implements w6c {
    public float H;
    public boolean I;
    public float J;
    public float K;
    public final TextPaint L;
    public String M;
    private Path N;
    private Path O;
    public final float[] P;
    public float Q;
    public float R;
    public float S;
    public long T;
    public final int U;
    public final int V;
    public int W;
    public boolean a;
    public int a0;
    public final RectF b;
    public boolean b0;
    public final Paint c;
    public float c0;
    public final Paint d;
    public final int[] d0;
    public float e;
    public boolean e0;
    public float f;
    public final float f0;
    public final Drawable g0;
    public float h;
    public final Drawable h0;
    public ho0 i0;
    public ho0 j0;
    public final boolean k0;
    public int l0;
    public final vj7 m0;
    public boolean n;
    public int n0;
    public float o0;
    public boolean p0;
    public long q0;
    public StaticLayout r;
    public float r0;
    public StaticLayout s;
    public float s0;
    public final un9 t0;
    public StaticLayout w;
    public StaticLayout x;
    public StaticLayout y;

    public bn9(un9 un9Var, Context context, int i) {
        super(context);
        int i2;
        float f;
        float f2;
        z6c z6cVar = un9Var.r2;
        this.t0 = un9Var;
        this.a = true;
        this.b = new RectF();
        this.c = new Paint(1);
        Paint paint = new Paint(1);
        this.d = paint;
        this.H = 1.0f;
        TextPaint textPaint = new TextPaint(1);
        this.L = textPaint;
        this.N = new Path();
        this.O = new Path();
        this.P = new float[8];
        this.d0 = new int[2];
        this.m0 = new vj7(this, (byte) 14);
        this.s0 = 1.0f;
        this.V = i;
        if (i == 0) {
            textPaint.setTextSize(cn.M(45.0f));
            this.k0 = uo6.a0;
        } else {
            this.k0 = false;
            hd9.o(textPaint, cn.M(13.0f));
            int i3 = d7c.X5;
            paint.setColor(d7c.u0(i3, z6cVar));
            Drawable mutate = context.getDrawable(2131230914).mutate();
            this.h0 = mutate;
            mutate.setColorFilter(new PorterDuffColorFilter(mr2.f(0.1f, d7c.u0(i3, z6cVar), -1), PorterDuff.Mode.MULTIPLY));
        }
        for (int i4 = 0; i4 < 8; i4++) {
            this.P[i4] = cn.M(44.0f);
        }
        if (this.k0) {
            f = 10.0f;
        } else {
            if (i == 0) {
                i2 = 132;
            } else {
                i2 = 240;
            }
            f = i2 - 15;
        }
        int M = cn.M(f);
        this.U = M;
        if (un9Var.h1()) {
            if (this.k0) {
                f2 = -4.0f;
            } else {
                f2 = 6.0f;
            }
            this.U = cn.M(f2) + M;
        }
        d();
        setFocusableInTouchMode(true);
        this.f0 = ViewConfiguration.get(context).getScaledTouchSlop();
        this.g0 = context.getDrawable(2131231074);
    }

    public final void a(jo0 jo0Var, mo0 mo0Var) {
        un9 un9Var = this.t0;
        ho0 c = jo0Var.c(un9Var.h1, mo0Var, false);
        this.i0 = c;
        c.r(cn.M(4.0f));
        this.i0.s(cn.M(24.0f));
        ho0 c2 = jo0Var.c(un9Var.h1, mo0Var, false);
        this.j0 = c2;
        c2.r(cn.M(6.0f));
        this.j0.v(cn.M(4.0f));
        this.j0.s(cn.M(14.0f));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(d7c.g7));
        hashSet.add(Integer.valueOf(d7c.f7));
        hashSet.add(Integer.valueOf(d7c.h7));
        hashSet.add(Integer.valueOf(d7c.A6));
        hashSet.add(Integer.valueOf(d7c.X5));
    }

    public final void b(boolean z) {
        un9 un9Var = this.t0;
        go9 layoutManager = un9Var.getLayoutManager();
        if (layoutManager instanceof bi6) {
            bi6 bi6Var = (bi6) layoutManager;
            boolean z2 = true;
            if (bi6Var.o) {
                zn9 adapter = un9Var.getAdapter();
                if (adapter instanceof cn9) {
                    cn9 cn9Var = (cn9) adapter;
                    float f = this.e;
                    int[] iArr = this.d0;
                    cn9Var.G(un9Var, f, iArr);
                    if (z) {
                        bi6Var.g1(iArr[0], (-iArr[1]) + un9Var.y1);
                    }
                    String F = cn9Var.F(iArr[0]);
                    if (F == null) {
                        StaticLayout staticLayout = this.r;
                        if (staticLayout != null) {
                            this.s = staticLayout;
                        }
                        this.r = null;
                    } else if (!F.equals(this.M)) {
                        this.M = F;
                        int i = this.V;
                        TextPaint textPaint = this.L;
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
                                    spannableStringBuilder.setSpan(new b33((byte) 1), split2[0].length(), charSequence.length(), 0);
                                    this.w = new StaticLayout(spannableStringBuilder, textPaint, ((int) textPaint.measureText(charSequence)) + 1, alignment, 1.0f, 0.0f, false);
                                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(F);
                                    spannableStringBuilder2.setSpan(new b33((byte) 1), split[0].length(), F.length(), 0);
                                    this.x = new StaticLayout(spannableStringBuilder2, textPaint, measureText, alignment, 1.0f, 0.0f, false);
                                    SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(F);
                                    spannableStringBuilder3.setSpan(new b33((byte) 1), 0, split[0].length(), 0);
                                    this.y = new StaticLayout(spannableStringBuilder3, textPaint, measureText, alignment, 1.0f, 0.0f, false);
                                } else {
                                    this.x = this.r;
                                    this.y = null;
                                }
                                this.K = this.w.getWidth();
                                this.H = 0.0f;
                                if (getProgress() <= this.J) {
                                    z2 = false;
                                }
                                this.I = z2;
                            }
                            this.J = getProgress();
                        }
                        this.s = null;
                        if (this.r.getLineCount() > 0) {
                            this.r.getLineWidth(0);
                            this.r.getLineLeft(0);
                            if (this.k0) {
                                this.Q = (((cn.M(88.0f) - this.r.getLineWidth(0)) / 2.0f) + cn.M(10.0f)) - this.r.getLineLeft(0);
                            } else {
                                this.Q = ((cn.M(88.0f) - this.r.getLineWidth(0)) / 2.0f) - this.r.getLineLeft(0);
                            }
                            this.R = (cn.M(88.0f) - this.r.getHeight()) / 2;
                        }
                    }
                }
            }
        }
    }

    public final void c() {
        if (this.V != 1) {
            return;
        }
        if (!this.b0) {
            this.b0 = true;
            invalidate();
        }
        vj7 vj7Var = this.m0;
        cn.r(vj7Var);
        cn.h3(vj7Var, 2000L);
    }

    public final void d() {
        int p;
        z6c z6cVar = this.t0.r2;
        int i = this.V;
        if (i == 0) {
            p = d7c.u0(d7c.g7, z6cVar);
        } else {
            p = mr2.p(-16777216, 102);
        }
        this.W = p;
        this.a0 = d7c.u0(d7c.f7, z6cVar);
        this.c.setColor(this.W);
        TextPaint textPaint = this.L;
        if (i == 0) {
            textPaint.setColor(d7c.u0(d7c.h7, z6cVar));
        } else {
            textPaint.setColor(d7c.u0(d7c.A6, z6cVar));
        }
        invalidate();
    }

    @Override
    public float getAlpha() {
        return this.s0;
    }

    public float getProgress() {
        return this.e;
    }

    public int getScrollBarY() {
        return cn.M(17.0f) + ((int) Math.ceil((getMeasuredHeight() - cn.M(54.0f)) * this.e));
    }

    @Override
    public final boolean isPressed() {
        return this.n;
    }

    @Override
    public final void layout(int i, int i2, int i3, int i4) {
        if (!this.t0.L1) {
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
        int ceil = i + ((int) Math.ceil(((getMeasuredHeight() - i) - cn.M(54.0f)) * this.e));
        int i5 = this.U;
        float f8 = i5;
        RectF rectF = this.b;
        rectF.set(f8, cn.M(12.0f) + ceil, cn.M(5.0f) + i5, cn.M(42.0f) + ceil);
        int i6 = this.V;
        Paint paint = this.c;
        if (i6 == 0) {
            f = 8.0f;
            c = 2;
            paint.setColor(mr2.f(this.S, this.W, this.a0));
            canvas.drawRoundRect(rectF, cn.M(2.0f), cn.M(2.0f), paint);
            f4 = 2.0f;
            f2 = 24.0f;
            f3 = 4.0f;
            i2 = 0;
        } else {
            f = 8.0f;
            c = 2;
            int i7 = d7c.X5;
            un9 un9Var = this.t0;
            f2 = 24.0f;
            paint.setColor(mr2.f(0.1f, d7c.u0(i7, un9Var.r2), -1));
            float M3 = cn.M(27.0f) + ceil;
            ho0 ho0Var = this.i0;
            if (ho0Var != null) {
                f3 = 4.0f;
                i2 = 0;
                ho0Var.setBounds(cn.M(-20.0f) + i5, cn.M(-1.0f) + ceil, cn.M(36.0f) + i5, cn.M(55.0f) + ceil);
                this.i0.draw(canvas);
                f4 = 2.0f;
            } else {
                f3 = 4.0f;
                i2 = 0;
                int measuredWidth = getMeasuredWidth();
                Drawable drawable = this.g0;
                f4 = 2.0f;
                drawable.setBounds(measuredWidth - drawable.getIntrinsicWidth(), (int) (M3 - (drawable.getIntrinsicHeight() / 2)), getMeasuredWidth(), (int) (M3 + (drawable.getIntrinsicHeight() / 2)));
                drawable.draw(canvas);
                canvas.drawCircle(cn.M(8.0f) + i5, cn.M(27.0f) + ceil, cn.M(24.0f), paint);
            }
            paint.setColor(d7c.u0(d7c.A6, un9Var.r2));
            canvas.save();
            canvas.translate(cn.M(f3) + i5, (cn.M(f4) * this.S) + cn.M(34.0f) + ceil);
            canvas.drawPath(this.O, paint);
            canvas.restore();
            canvas.save();
            canvas.translate(cn.M(f3) + i5, (cn.M(24.0f) + ceil) - (cn.M(f4) * this.S));
            canvas.rotate(180.0f, 0.0f, -cn.M(f4));
            canvas.drawPath(this.O, paint);
            canvas.restore();
        }
        if (i6 == 0) {
            if (this.p0 || this.S != 0.0f) {
                paint.setAlpha((int) (this.S * 255.0f));
                int M4 = cn.M(30.0f) + ceil;
                int M5 = ceil - cn.M(46.0f);
                if (M5 <= cn.M(12.0f)) {
                    f5 = cn.M(12.0f) - M5;
                    M5 = cn.M(12.0f);
                } else {
                    f5 = 0.0f;
                }
                canvas.translate(cn.M(10.0f), M5);
                if (f5 <= cn.M(29.0f)) {
                    M = cn.M(44.0f);
                    M2 = ((f5 / cn.M(29.0f)) * cn.M(40.0f)) + cn.M(f3);
                } else {
                    M = ((1.0f - ((f5 - cn.M(29.0f)) / cn.M(29.0f))) * cn.M(40.0f)) + cn.M(f3);
                    M2 = cn.M(44.0f);
                }
                float[] fArr = this.P;
                boolean z = this.k0;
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
                    this.N.reset();
                    if (z) {
                        f7 = cn.M(10.0f);
                        f6 = 98.0f;
                    } else {
                        f6 = 88.0f;
                        f7 = 0.0f;
                    }
                    rectF.set(f7, 0.0f, cn.M(f6), cn.M(88.0f));
                    this.N.addRoundRect(rectF, fArr, Path.Direction.CW);
                    this.N.close();
                }
                StaticLayout staticLayout = this.r;
                if (staticLayout == null) {
                    staticLayout = this.s;
                }
                if (staticLayout != null) {
                    canvas.save();
                    float f9 = this.S;
                    canvas.scale(f9, f9, f8, M4 - M5);
                    canvas.drawPath(this.N, paint);
                    canvas.translate(this.Q, this.R);
                    staticLayout.draw(canvas);
                    canvas.restore();
                }
            }
        } else if (i6 == 1) {
            if (this.r != null && this.c0 != 0.0f) {
                canvas.save();
                float f10 = (this.c0 * 0.3f) + 0.7f;
                canvas.scale(f10, f10, rectF.right - cn.M(12.0f), rectF.centerY());
                float centerY = rectF.centerY();
                float M6 = (rectF.left - (cn.M(30.0f) * this.S)) - cn.M(f);
                this.r.getHeight();
                rectF.set((M6 - (((1.0f - this.H) * this.K) + (this.H * this.r.getWidth()))) - cn.M(36.0f), (centerY - (this.r.getHeight() / f4)) - cn.M(f), M6 - cn.M(12.0f), (this.r.getHeight() / f4) + centerY + cn.M(f));
                Paint paint2 = this.d;
                int alpha = paint2.getAlpha();
                TextPaint textPaint = this.L;
                int alpha2 = textPaint.getAlpha();
                paint2.setAlpha((int) (alpha * this.c0));
                if (this.j0 != null) {
                    Rect rect = cn.Q;
                    rectF.round(rect);
                    rect.inset(-cn.M(f3), -cn.M(f3));
                    this.j0.setBounds(rect);
                    this.j0.setAlpha((int) (this.c0 * 255.0f));
                    this.j0.draw(canvas);
                } else {
                    Drawable drawable2 = this.h0;
                    drawable2.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
                    drawable2.setAlpha((int) (this.c0 * 255.0f));
                    drawable2.draw(canvas);
                }
                float f11 = this.H;
                if (f11 != 1.0f) {
                    float f12 = f11 + 0.10666667f;
                    this.H = f12;
                    if (f12 > 1.0f) {
                        this.H = 1.0f;
                    } else {
                        invalidate();
                    }
                }
                if (this.H != 1.0f) {
                    canvas.save();
                    rectF.inset(cn.M(f3), cn.M(f4));
                    canvas.clipRect(rectF);
                    if (this.w != null) {
                        textPaint.setAlpha((int) ((1.0f - this.H) * alpha2 * this.c0));
                        canvas.save();
                        float width = (M6 - this.w.getWidth()) - cn.M(f2);
                        float height = centerY - (this.w.getHeight() / f4);
                        if (this.I) {
                            i4 = -1;
                        } else {
                            i4 = 1;
                        }
                        canvas.translate(width, (cn.M(15.0f) * i4 * this.H) + height);
                        this.w.draw(canvas);
                        canvas.restore();
                    }
                    if (this.x != null) {
                        textPaint.setAlpha((int) (alpha2 * this.c0 * this.H));
                        canvas.save();
                        float width2 = (M6 - this.x.getWidth()) - cn.M(f2);
                        float height2 = centerY - (this.x.getHeight() / f4);
                        if (this.I) {
                            i3 = 1;
                        } else {
                            i3 = -1;
                        }
                        canvas.translate(width2, pl4.z(1.0f, this.H, cn.M(15.0f) * i3, height2));
                        this.x.draw(canvas);
                        canvas.restore();
                    }
                    if (this.y != null) {
                        textPaint.setAlpha((int) (alpha2 * this.c0));
                        canvas.save();
                        hd9.m(this.y.getHeight(), f4, centerY, (M6 - this.y.getWidth()) - cn.M(f2), canvas);
                        this.y.draw(canvas);
                        canvas.restore();
                    }
                    canvas.restore();
                } else {
                    textPaint.setAlpha((int) (alpha2 * this.c0));
                    canvas.save();
                    canvas.translate((M6 - this.r.getWidth()) - cn.M(f2), pl4.z(1.0f, this.H, cn.M(15.0f), centerY - (this.r.getHeight() / 2.0f)));
                    this.r.draw(canvas);
                    canvas.restore();
                }
                paint2.setAlpha(alpha);
                textPaint.setAlpha(alpha2);
                canvas.restore();
            } else {
                ho0 ho0Var2 = this.j0;
                if (ho0Var2 != null) {
                    ho0Var2.setAlpha(i2);
                }
            }
        }
        long currentTimeMillis = System.currentTimeMillis();
        long j = currentTimeMillis - this.T;
        if (j < 0 || j > 17) {
            j = 17;
        }
        boolean z2 = this.p0;
        if ((z2 && this.r != null && this.S < 1.0f) || ((!z2 || this.r == null) && this.S > 0.0f)) {
            this.T = currentTimeMillis;
            invalidate();
            if (this.p0 && this.r != null) {
                float f13 = (((float) j) / 120.0f) + this.S;
                this.S = f13;
                if (f13 > 1.0f) {
                    this.S = 1.0f;
                }
            } else {
                float f14 = this.S - (((float) j) / 120.0f);
                this.S = f14;
                if (f14 < 0.0f) {
                    this.S = 0.0f;
                }
            }
        }
        boolean z3 = this.b0;
        float f15 = this.c0;
        if (z3) {
            if (f15 != 1.0f) {
                float f16 = (((float) j) / 120.0f) + f15;
                this.c0 = f16;
                if (f16 > 1.0f) {
                    this.c0 = 1.0f;
                }
                invalidate();
            }
        } else if (f15 != 0.0f) {
            float f17 = f15 - (((float) j) / 120.0f);
            this.c0 = f17;
            if (f17 < 0.0f) {
                this.c0 = 0.0f;
            }
            invalidate();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        if (this.V == 0) {
            f = 132.0f;
        } else {
            f = 240.0f;
        }
        setMeasuredDimension(cn.M(f), View.MeasureSpec.getSize(i2));
        this.O.reset();
        this.O.setLastPoint(0.0f, 0.0f);
        this.O.lineTo(cn.M(4.0f), -cn.M(4.0f));
        this.O.lineTo(-cn.M(4.0f), -cn.M(4.0f));
        this.O.close();
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bn9.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public void setAlpha(float f) {
        if (this.s0 != f) {
            this.s0 = f;
            super.setAlpha(f * this.r0);
        }
    }

    public void setIsVisible(boolean z) {
        float f;
        if (this.e0 != z) {
            this.e0 = z;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            this.r0 = f;
            super.setAlpha(this.s0 * f);
        }
    }

    public void setProgress(float f) {
        this.e = f;
        invalidate();
    }

    public void setVisibilityAlpha(float f) {
        if (this.r0 != f) {
            this.r0 = f;
            super.setAlpha(this.s0 * f);
        }
    }

    @Override
    public final void updateColors() {
        int f;
        try {
            d();
            if (this.V != 0) {
                int u0 = d7c.u0(d7c.X5, this.t0.r2);
                this.d.setColor(u0);
                Drawable drawable = this.h0;
                if (drawable != null && (f = mr2.f(0.1f, u0, -1)) != this.n0) {
                    this.n0 = f;
                    drawable.setColorFilter(new PorterDuffColorFilter(f, PorterDuff.Mode.MULTIPLY));
                }
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }
}
