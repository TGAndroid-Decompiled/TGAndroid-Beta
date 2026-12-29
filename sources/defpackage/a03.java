package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.OvershootInterpolator;
public final class a03 {
    public float A;
    public boolean B;
    public float C;
    public final boolean D;
    public boolean E;
    public View F;
    public final ule H;
    public boolean a;
    public Paint d;
    public int g;
    public String h;
    public boolean i;
    public ValueAnimator j;
    public float l;
    public StaticLayout m;
    public StaticLayout n;
    public StaticLayout o;
    public StaticLayout p;
    public int q;
    public int r;
    public int s;
    public int t;
    public int w;
    public int x;
    public float z;
    public float b = 1.0f;
    public int c = -1;
    public TextPaint e = new TextPaint(1);
    public final RectF f = new RectF();
    public float k = 1.0f;
    public int u = yle.dg;
    public int v = yle.eg;
    public int y = 17;
    public byte G = 0;

    public a03(ule uleVar, View view, boolean z) {
        this.F = view;
        this.H = uleVar;
        this.D = z;
        if (z) {
            Paint paint = new Paint(1);
            this.d = paint;
            paint.setColor(-16777216);
        }
        this.e.setTypeface(nm.o());
        this.e.setTextSize(nm.M(13.0f));
    }

    public final void a(Canvas canvas) {
        float z;
        float f;
        boolean z2;
        int M;
        Paint paint;
        float interpolation;
        byte b = this.G;
        boolean z3 = true;
        if (b != 1 && b != 2) {
            int i = this.u;
            ule uleVar = this.H;
            int u0 = yle.u0(i, uleVar);
            int u02 = yle.u0(this.v, uleVar);
            if (this.t != u0) {
                this.t = u0;
                this.e.setColor(u0);
            }
            Paint paint2 = this.d;
            if (paint2 != null && this.s != u02) {
                this.s = u02;
                paint2.setColor(u02);
            }
        }
        float f2 = this.k;
        if (f2 != 1.0f) {
            int i2 = this.c;
            if (i2 != 0 && i2 != 1) {
                float f3 = f2 * 2.0f;
                if (f3 > 1.0f) {
                    f3 = 1.0f;
                }
                float M2 = (this.w - nm.M(23.0f)) / 2.0f;
                int i3 = this.r;
                int i4 = this.q;
                if (i3 == i4) {
                    z = i3;
                } else {
                    z = sh4.z(1.0f, f3, i4, i3 * f3);
                }
                e(z);
                if (this.i) {
                    float f4 = this.k;
                    if (f4 <= 0.5f) {
                        interpolation = i63.g.getInterpolation(f4 * 2.0f);
                    } else {
                        interpolation = i63.i.getInterpolation(1.0f - ((f4 - 0.5f) * 2.0f));
                    }
                    f = (interpolation * 0.1f) + 1.0f;
                } else {
                    f = 1.0f;
                }
                float f5 = this.A;
                RectF rectF = this.f;
                rectF.set(f5, M2, z + f5 + nm.M(11.0f), nm.M(23.0f) + M2);
                canvas.save();
                canvas.scale(f, f, rectF.centerX(), rectF.centerY());
                if (this.b != 1.0f) {
                    canvas.save();
                    float f6 = this.b;
                    canvas.scale(f6, f6, rectF.centerX(), rectF.centerY());
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (this.D && (paint = this.d) != null) {
                    float f7 = 11.5f * nm.p;
                    canvas.drawRoundRect(rectF, f7, f7, paint);
                }
                if (z2) {
                    canvas.restore();
                }
                canvas.clipRect(rectF);
                if (this.B == this.i) {
                    z3 = false;
                }
                if (this.p != null) {
                    canvas.save();
                    float f8 = this.z;
                    float M3 = nm.M(4.0f) + M2;
                    int M4 = nm.M(13.0f);
                    if (!z3) {
                        M4 = -M4;
                    }
                    canvas.translate(f8, sh4.z(1.0f, f3, M4, M3));
                    this.e.setAlpha((int) (f3 * 255.0f));
                    this.p.draw(canvas);
                    canvas.restore();
                } else if (this.m != null) {
                    canvas.save();
                    float f9 = this.z;
                    float M5 = nm.M(4.0f) + M2;
                    int M6 = nm.M(13.0f);
                    if (!z3) {
                        M6 = -M6;
                    }
                    canvas.translate(f9, sh4.z(1.0f, f3, M6, M5));
                    this.e.setAlpha((int) (f3 * 255.0f));
                    this.m.draw(canvas);
                    canvas.restore();
                }
                if (this.n != null) {
                    canvas.save();
                    float f10 = this.z;
                    float M7 = nm.M(4.0f) + M2;
                    if (z3) {
                        M = -nm.M(13.0f);
                    } else {
                        M = nm.M(13.0f);
                    }
                    canvas.translate(f10, (M * f3) + M7);
                    this.e.setAlpha((int) ((1.0f - f3) * 255.0f));
                    this.n.draw(canvas);
                    canvas.restore();
                }
                if (this.o != null) {
                    canvas.save();
                    canvas.translate(this.z, M2 + nm.M(4.0f));
                    this.e.setAlpha(255);
                    this.o.draw(canvas);
                    canvas.restore();
                }
                this.e.setAlpha(255);
                canvas.restore();
                return;
            }
            e(this.r);
            float f11 = (this.r / 2.0f) + this.z;
            float f12 = this.w / 2.0f;
            canvas.save();
            int i5 = this.c;
            float f13 = this.k;
            if (i5 != 0) {
                f13 = 1.0f - f13;
            }
            canvas.scale(f13, f13, f11, f12);
            b(canvas);
            canvas.restore();
            return;
        }
        b(canvas);
    }

    public final void b(Canvas canvas) {
        boolean z;
        float M = (this.w - nm.M(23.0f)) / 2.0f;
        e(this.r);
        float f = this.A;
        RectF rectF = this.f;
        rectF.set(f, M, this.r + f + nm.M(11.0f), nm.M(23.0f) + M);
        if (this.d != null && this.D) {
            if (this.b != 1.0f) {
                canvas.save();
                float f2 = this.b;
                canvas.scale(f2, f2, rectF.centerX(), rectF.centerY());
                z = true;
            } else {
                z = false;
            }
            float f3 = 11.5f * nm.p;
            canvas.drawRoundRect(rectF, f3, f3, this.d);
            if (z) {
                canvas.restore();
            }
        }
        if (this.m != null) {
            canvas.save();
            canvas.translate(this.z, M + nm.M(4.0f));
            this.m.draw(canvas);
            canvas.restore();
        }
    }

    public final void c(int i, boolean z) {
        String valueOf;
        boolean z2;
        boolean z3;
        View view;
        View view2;
        if (this.a) {
            valueOf = nm.p0(i, 0);
        } else {
            valueOf = String.valueOf(i);
        }
        String str = valueOf;
        if (!TextUtils.equals(str, this.h)) {
            ValueAnimator valueAnimator = this.j;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            if (i > 0 && this.E && (view2 = this.F) != null) {
                view2.setVisibility(0);
            }
            if (Math.abs(i - this.g) > 99) {
                z2 = false;
            } else {
                z2 = z;
            }
            float f = 0.0f;
            if (!z2) {
                this.g = i;
                this.h = str;
                if (i == 0) {
                    if (this.E && (view = this.F) != null) {
                        view.setVisibility(8);
                        return;
                    }
                    return;
                }
                this.r = Math.max(nm.M(12.0f), (int) Math.ceil(this.e.measureText(str.toString())));
                StaticLayout staticLayout = new StaticLayout(str, this.e, this.r, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
                this.m = staticLayout;
                if (staticLayout.getLineCount() >= 1) {
                    f = this.m.getLineWidth(0);
                }
                this.l = f;
                View view3 = this.F;
                if (view3 != null) {
                    view3.invalidate();
                    return;
                }
                return;
            }
            if (z2) {
                ValueAnimator valueAnimator2 = this.j;
                if (valueAnimator2 != null) {
                    valueAnimator2.cancel();
                }
                this.k = 0.0f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.j = ofFloat;
                ofFloat.addUpdateListener(new jt1(this, (byte) 19));
                this.j.addListener(new dh2(this, (byte) 5));
                if (this.g <= 0) {
                    this.c = 0;
                    this.j.setDuration(220L);
                    this.j.setInterpolator(new OvershootInterpolator());
                } else if (i == 0) {
                    this.c = 1;
                    this.j.setDuration(150L);
                    this.j.setInterpolator(i63.f);
                } else {
                    this.c = 2;
                    this.j.setDuration(430L);
                    this.j.setInterpolator(i63.f);
                }
                if (this.m != null) {
                    String str2 = this.h;
                    if (str2.length() == str.length()) {
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str2);
                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(str);
                        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(str);
                        for (int i2 = 0; i2 < str2.length(); i2++) {
                            if (str2.charAt(i2) == str.charAt(i2)) {
                                int i3 = i2 + 1;
                                spannableStringBuilder.setSpan(new c03((byte) 1), i2, i3, 0);
                                spannableStringBuilder2.setSpan(new c03((byte) 1), i2, i3, 0);
                            } else {
                                spannableStringBuilder3.setSpan(new c03((byte) 1), i2, i2 + 1, 0);
                            }
                        }
                        int max = Math.max(nm.M(12.0f), (int) Math.ceil(this.e.measureText(str2.toString())));
                        TextPaint textPaint = this.e;
                        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
                        this.n = new StaticLayout(spannableStringBuilder, textPaint, max, alignment, 1.0f, 0.0f, false);
                        this.o = new StaticLayout(spannableStringBuilder3, this.e, max, alignment, 1.0f, 0.0f, false);
                        this.p = new StaticLayout(spannableStringBuilder2, this.e, max, alignment, 1.0f, 0.0f, false);
                    } else {
                        this.n = this.m;
                    }
                }
                this.q = this.r;
                if (i > this.g) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                this.i = z3;
                this.j.start();
            }
            if (i > 0) {
                this.r = Math.max(nm.M(12.0f), (int) Math.ceil(this.e.measureText(str.toString())));
                StaticLayout staticLayout2 = new StaticLayout(str, this.e, this.r, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
                this.m = staticLayout2;
                if (staticLayout2.getLineCount() >= 1) {
                    f = this.m.getLineWidth(0);
                }
                this.l = f;
            }
            this.g = i;
            this.h = str;
            View view4 = this.F;
            if (view4 != null) {
                view4.invalidate();
            }
        }
    }

    public final void d(int i, int i2) {
        boolean z;
        if (i != this.w) {
            int i3 = this.g;
            this.g = -1;
            if (this.c == 0) {
                z = true;
            } else {
                z = false;
            }
            c(i3, z);
            this.g = i3;
            this.w = i;
        }
        this.x = i2;
    }

    public final void e(float f) {
        float f2;
        float f3;
        if (this.D) {
            f2 = nm.M(5.5f);
        } else {
            f2 = 0.0f;
        }
        int i = this.y;
        if (i == 5) {
            float f4 = this.x - f2;
            this.z = f4;
            float f5 = this.C;
            if (f5 != 0.0f) {
                f3 = f4 - Math.max((f / 2.0f) + f5, f);
                this.z = f3;
            } else {
                f3 = f4 - f;
                this.z = f3;
            }
        } else if (i == 3) {
            this.z = f2;
            f3 = f2;
        } else {
            f3 = (int) ((this.x - f) / 2.0f);
            this.z = f3;
        }
        this.A = f3 - f2;
    }
}
