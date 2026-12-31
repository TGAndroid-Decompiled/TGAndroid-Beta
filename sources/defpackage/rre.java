package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.Switch;
public class rre extends FrameLayout implements tue {
    public static final int d0 = 0;
    public boolean H;
    public boolean I;
    public final wue J;
    public boolean K;
    public byte L;
    public boolean M;
    public float N;
    public float O;
    public cn P;
    public int Q;
    public boolean R;
    public boolean S;
    public int T;
    public PorterDuffColorFilter U;
    public CharSequence V;
    public boolean W;
    public final kpa a;
    public Paint a0;
    public final kpa b;
    public boolean b0;
    public final xo c;
    public int c0;
    public final kpa d;
    public final d79 e;
    public Switch f;
    public final ImageView h;
    public byte n;
    public boolean r;
    public int s;
    public boolean w;
    public byte x;
    public int y;

    public rre(int i, wue wueVar, Context context, boolean z, boolean z2) {
        super(context);
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        this.s = 71;
        this.x = (byte) 50;
        this.y = 21;
        this.J = wueVar;
        this.n = i;
        kpa kpaVar = new kpa(context);
        this.a = kpaVar;
        if (z) {
            i2 = ave.d5;
        } else {
            i2 = ave.A6;
        }
        bwe.W(kpaVar, i2, wueVar);
        kpaVar.setTextSize(16);
        if (rf6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        kpaVar.setGravity(i3);
        kpaVar.setImportantForAccessibility(2);
        addView(kpaVar, g2i.c(-1.0f, -2));
        kpa kpaVar2 = new kpa(context);
        this.b = kpaVar2;
        if (z) {
            i4 = ave.j5;
        } else {
            i4 = ave.s6;
        }
        bwe.W(kpaVar2, i4, wueVar);
        kpaVar2.setTextSize(13);
        if (rf6.a0) {
            i5 = 5;
        } else {
            i5 = 3;
        }
        kpaVar2.setGravity(i5);
        kpaVar2.setImportantForAccessibility(2);
        addView(kpaVar2, g2i.c(-1.0f, -2));
        xo xoVar = new xo(context, false, true, true);
        this.c = xoVar;
        if (z) {
            i6 = ave.h5;
        } else {
            i6 = ave.C6;
        }
        bwe.U(xoVar, i6, wueVar);
        xoVar.setPadding(0, pm.M(18.0f), 0, pm.M(18.0f));
        xoVar.setTextSize(pm.M(16.0f));
        if (rf6.a0) {
            i7 = 3;
        } else {
            i7 = 5;
        }
        xoVar.setGravity(i7);
        xoVar.setImportantForAccessibility(2);
        xoVar.setTranslationY(pm.M(-2.0f));
        addView(xoVar);
        kpa kpaVar3 = new kpa(context);
        this.d = kpaVar3;
        Boolean bool = Boolean.FALSE;
        if (!kpaVar3.T) {
            kpaVar3.s0 = true;
            kpaVar3.u0 = bool;
            kpaVar3.m();
            kpaVar3.b();
        }
        kpaVar3.v0 = 18;
        kpaVar3.m();
        if (z) {
            i8 = ave.h5;
        } else {
            i8 = ave.C6;
        }
        bwe.W(kpaVar3, i8, wueVar);
        if (rf6.a0) {
            i9 = 3;
        } else {
            i9 = 5;
        }
        kpaVar3.setGravity(i9);
        kpaVar3.setTextSize(16);
        kpaVar3.setImportantForAccessibility(2);
        kpaVar3.setVisibility(8);
        addView(kpaVar3);
        ?? imageView = new ImageView(context);
        this.e = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        if (z) {
            i10 = ave.D5;
        } else {
            i10 = ave.g6;
        }
        bwe.s(imageView, i10, wueVar, PorterDuff.Mode.SRC_IN);
        addView(imageView);
        ImageView imageView2 = new ImageView(context);
        this.h = imageView2;
        imageView2.setScaleType(scaleType);
        addView(imageView2);
        if (z2) {
            Switch r3 = new Switch(context, wueVar);
            this.f = r3;
            int i11 = ave.G6;
            int i12 = ave.H6;
            int i13 = ave.X5;
            r3.d(i11, i12, i13, i13);
            addView(this.f, g2i.d(37, 20.0f, (rf6.a0 ? 3 : 5) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
        }
        setFocusable(true);
    }

    public static SpannableStringBuilder b(String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        spannableStringBuilder.append((CharSequence) "  d");
        wh4 wh4Var = new wh4();
        wh4Var.f = ave.v0(null, ave.uk, false);
        wh4Var.n = false;
        spannableStringBuilder.setSpan(wh4Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
        return spannableStringBuilder;
    }

    public final void a() {
        int i;
        kpa kpaVar = this.a;
        if (kpaVar.getTag() instanceof Integer) {
            i = ((Integer) kpaVar.getTag()).intValue();
        } else {
            i = ave.A6;
        }
        wue wueVar = this.J;
        int u0 = ave.u0(i, wueVar);
        if (i != ave.d5 && i != ave.A6) {
            u0 = e(u0);
        }
        if (this.R) {
            kpaVar.setTextColor(u0);
        }
        if (this.S) {
            d79 d79Var = this.e;
            if (d79Var.getTag() instanceof Integer) {
                int intValue = ((Integer) d79Var.getTag()).intValue();
                int u02 = ave.u0(intValue, wueVar);
                if (intValue != ave.D5 && intValue != ave.g6) {
                    u02 = e(u02);
                }
                if (u02 != this.T || d79Var.getColorFilter() != this.U) {
                    this.T = u02;
                    PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(u02, PorterDuff.Mode.SRC_IN);
                    this.U = porterDuffColorFilter;
                    d79Var.setColorFilter(porterDuffColorFilter);
                }
            }
        }
        this.b.setTextColor(e(ave.u0(ave.s6, wueVar)));
        int i2 = ave.C6;
        this.c.setTextColor(e(ave.u0(i2, wueVar)));
        this.d.setTextColor(e(ave.u0(i2, wueVar)));
    }

    public final int c(boolean z) {
        if (this.W) {
            if (z) {
                return 52;
            }
            return 58;
        } else if (z) {
            return 65;
        } else {
            return 71;
        }
    }

    public final boolean d() {
        Switch r0 = this.f;
        if (r0 != null && r0.h) {
            return true;
        }
        return false;
    }

    @Override
    public void dispatchDraw(Canvas canvas) {
        float f;
        float e;
        float f2;
        float e2;
        float f3 = 1.0f;
        if (this.M || this.O != 0.0f) {
            if (this.a0 == null) {
                Paint paint = new Paint(1);
                this.a0 = paint;
                paint.setColor(ave.u0(ave.I5, this.J));
            }
            boolean z = this.b0;
            float f4 = this.N;
            if (z) {
                f = f4 + 0.016f;
                this.N = f;
                if (f > 1.0f) {
                    this.N = 1.0f;
                    this.b0 = false;
                    f = 1.0f;
                }
            } else {
                f = f4 - 0.016f;
                this.N = f;
                if (f < 0.0f) {
                    this.N = 0.0f;
                    this.b0 = true;
                    f = 0.0f;
                }
            }
            int i = this.c0;
            if (i > 0) {
                this.c0 = i - 15;
            } else {
                boolean z2 = this.M;
                float f5 = this.O;
                if (z2) {
                    if (f5 != 1.0f) {
                        float f6 = f5 + 0.10666667f;
                        this.O = f6;
                        if (f6 > 1.0f) {
                            this.O = 1.0f;
                        }
                    }
                } else if (f5 != 0.0f) {
                    float f7 = f5 - 0.10666667f;
                    this.O = f7;
                    if (f7 < 0.0f) {
                        this.O = 0.0f;
                    }
                }
            }
            this.a0.setAlpha((int) (((f * 0.4f) + 0.6f) * this.O * 255.0f));
            int measuredHeight = getMeasuredHeight() >> 1;
            RectF rectF = pm.P;
            rectF.set((getMeasuredWidth() - pm.M(21.0f)) - pm.M(this.L), measuredHeight - pm.M(3.0f), getMeasuredWidth() - pm.M(21.0f), pm.M(3.0f) + measuredHeight);
            if (rf6.a0) {
                rectF.left = getMeasuredWidth() - rectF.left;
                rectF.right = getMeasuredWidth() - rectF.right;
            }
            canvas.drawRoundRect(rectF, pm.M(3.0f), pm.M(3.0f), this.a0);
            invalidate();
        }
        float f8 = 1.0f - this.O;
        cn cnVar = this.P;
        if (cnVar == null) {
            e = 1.0f;
        } else {
            e = 1.0f - cnVar.e();
        }
        float f9 = f8 * e;
        if (isEnabled()) {
            f2 = 1.0f;
        } else {
            f2 = 0.5f;
        }
        this.c.setAlpha(f9 * f2);
        float f10 = 1.0f - this.O;
        cn cnVar2 = this.P;
        if (cnVar2 == null) {
            e2 = 1.0f;
        } else {
            e2 = 1.0f - cnVar2.e();
        }
        float f11 = f10 * e2;
        if (!isEnabled()) {
            f3 = 0.5f;
        }
        this.d.setAlpha(f11 * f3);
        super.dispatchDraw(canvas);
        cn cnVar3 = this.P;
        if (cnVar3 != null) {
            cnVar3.setBounds((getWidth() - this.P.s) - pm.M(18.0f), (getHeight() - this.P.s) / 2, getWidth() - pm.M(18.0f), (getHeight() + this.P.s) / 2);
            this.P.draw(canvas);
        }
    }

    public final void f(int i, int i2, int i3) {
        float f;
        boolean o;
        this.s = c(true);
        d79 d79Var = this.e;
        d79Var.setVisibility(0);
        d79Var.setPadding(pm.M(2.0f), pm.M(2.0f), pm.M(2.0f), pm.M(2.0f));
        if (rf6.a0) {
            f = 0.0f;
        } else {
            f = -3.0f;
        }
        d79Var.setTranslationX(pm.M(f));
        d79Var.setImageResource(i3);
        this.S = false;
        d79Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        wue wueVar = this.J;
        if (wueVar != null) {
            o = wueVar.a();
        } else {
            o = ave.I.o();
        }
        t87 t87Var = new t87((byte) 1);
        t87Var.b(i, i2);
        t87Var.b = o;
        d79Var.setBackground(t87Var);
    }

    public final void g(int i, int i2) {
        wue wueVar = this.J;
        int u0 = ave.u0(i2, wueVar);
        kpa kpaVar = this.a;
        kpaVar.setTextColor(u0);
        kpaVar.setTag(Integer.valueOf(i2));
        this.R = true;
        if (i >= 0) {
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(ave.u0(i, wueVar), PorterDuff.Mode.SRC_IN);
            d79 d79Var = this.e;
            d79Var.setColorFilter(porterDuffColorFilter);
            d79Var.setTag(Integer.valueOf(i));
            this.S = true;
        }
        a();
    }

    public Switch getCheckBox() {
        return this.f;
    }

    public int getDefaultImageLeft() {
        if (this.W) {
            return 16;
        }
        return 21;
    }

    public d79 getImageView() {
        return this.e;
    }

    public kpa getTextView() {
        return this.a;
    }

    public ImageView getValueImageView() {
        return this.h;
    }

    public xo getValueTextView() {
        return this.c;
    }

    public final void h(int i, boolean z, boolean z2) {
        float f;
        this.M = z;
        this.L = i;
        if (!z2) {
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            this.O = f;
        }
        invalidate();
    }

    public final void i(boolean z, boolean z2) {
        float f;
        float f2;
        float f3;
        super.setEnabled(z);
        Switch r5 = this.f;
        if (r5 != null) {
            r5.setEnabled(z);
        }
        ViewPropertyAnimator animate = this.a.animate();
        float f4 = 0.5f;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.5f;
        }
        animate.alpha(f).start();
        ViewPropertyAnimator animate2 = this.b.animate();
        if (z) {
            f2 = 1.0f;
        } else {
            f2 = 0.5f;
        }
        animate2.alpha(f2).start();
        ViewPropertyAnimator animate3 = this.c.animate();
        if (z) {
            f3 = 1.0f;
        } else {
            f3 = 0.5f;
        }
        animate3.alpha(f3).start();
        ViewPropertyAnimator animate4 = this.d.animate();
        if (z) {
            f4 = 1.0f;
        }
        animate4.alpha(f4).start();
    }

    public final void j(int i) {
        kpa kpaVar = this.a;
        if (i <= 0) {
            kpaVar.i(null);
            return;
        }
        kpaVar.i(new sd(i, this.J, getContext(), false));
        kpaVar.setDrawablePadding(pm.M(6.0f));
    }

    public final void k(CharSequence charSequence, boolean z) {
        this.y = getDefaultImageLeft();
        kpa kpaVar = this.a;
        kpaVar.l(charSequence, false);
        kpaVar.i(null);
        this.V = null;
        xo xoVar = this.c;
        xoVar.c(null, false, true);
        this.e.setVisibility(8);
        xoVar.setVisibility(8);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        this.r = z;
        setWillNotDraw(!z);
        cn cnVar = this.P;
        if (cnVar != null) {
            cnVar.g(null, false);
        }
    }

    public final void l(CharSequence charSequence, boolean z, boolean z2) {
        this.y = getDefaultImageLeft();
        this.s = c(false);
        kpa kpaVar = this.a;
        kpaVar.l(charSequence, false);
        kpaVar.i(null);
        this.e.setVisibility(8);
        this.h.setVisibility(8);
        this.r = z2;
        Switch r6 = this.f;
        if (r6 != null) {
            r6.setVisibility(0);
            this.f.c(z, false);
        }
        setWillNotDraw(!this.r);
        cn cnVar = this.P;
        if (cnVar != null) {
            cnVar.g(null, false);
        }
    }

    public final void m(String str, boolean z, int i, int i2, boolean z2) {
        int i3;
        this.y = getDefaultImageLeft();
        this.s = c(false);
        kpa kpaVar = this.a;
        kpaVar.l(str, false);
        kpaVar.i(null);
        this.c.setVisibility(8);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        f(i2, i2, i);
        if (this.f == null) {
            Switch r11 = new Switch(getContext(), this.J);
            this.f = r11;
            int i4 = ave.G6;
            int i5 = ave.H6;
            int i6 = ave.X5;
            r11.d(i4, i5, i6, i6);
            Switch r112 = this.f;
            if (rf6.a0) {
                i3 = 3;
            } else {
                i3 = 5;
            }
            addView(r112, g2i.d(37, 20.0f, i3 | 16, 22.0f, 0.0f, 22.0f, 0.0f));
        }
        Switch r113 = this.f;
        if (r113 != null) {
            r113.setVisibility(0);
            this.f.c(z, false);
        }
        this.r = z2;
        setWillNotDraw(!z2);
        cn cnVar = this.P;
        if (cnVar != null) {
            cnVar.g(null, false);
        }
    }

    public final void n(int i, String str, boolean z) {
        this.y = getDefaultImageLeft();
        this.s = c(false);
        kpa kpaVar = this.a;
        kpaVar.l(str, false);
        kpaVar.i(null);
        this.c.setVisibility(8);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        Switch r1 = this.f;
        if (r1 != null) {
            r1.setVisibility(0);
            this.f.c(z, false);
        }
        d79 d79Var = this.e;
        d79Var.setVisibility(0);
        d79Var.setPadding(0, pm.M(7.0f), 0, 0);
        d79Var.setImageResource(i);
        this.r = false;
        setWillNotDraw(true);
        cn cnVar = this.P;
        if (cnVar != null) {
            cnVar.g(null, false);
        }
    }

    public final void o(int i, CharSequence charSequence, boolean z) {
        this.y = getDefaultImageLeft();
        this.s = c(false);
        kpa kpaVar = this.a;
        kpaVar.l(charSequence, false);
        kpaVar.i(null);
        this.V = null;
        xo xoVar = this.c;
        xoVar.c(null, false, true);
        d79 d79Var = this.e;
        d79Var.setImageResource(i);
        d79Var.setVisibility(0);
        xoVar.setVisibility(8);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        d79Var.setPadding(0, pm.M(7.0f), 0, 0);
        this.r = z;
        setWillNotDraw(!z);
        cn cnVar = this.P;
        if (cnVar != null) {
            cnVar.g(null, false);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.K = true;
        cn cnVar = this.P;
        if (cnVar != null) {
            cnVar.a();
        }
    }

    @Override
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.K = false;
        cn cnVar = this.P;
        if (cnVar != null) {
            cnVar.b();
        }
    }

    @Override
    public void onDraw(Canvas canvas) {
        Paint paint;
        int i;
        float f;
        if (this.r) {
            wue wueVar = this.J;
            if (wueVar != null) {
                paint = wueVar.c("paintDivider");
            } else {
                paint = null;
            }
            if (paint == null) {
                paint = ave.h0;
            }
            Paint paint2 = paint;
            if (this.e.getVisibility() == 0) {
                if (this.H) {
                    i = 72;
                } else {
                    i = this.s;
                }
            } else {
                i = this.n;
            }
            int M = pm.M(i);
            if (rf6.a0) {
                f = 0.0f;
            } else {
                f = M;
            }
            float f2 = f;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (!rf6.a0) {
                M = 0;
            }
            canvas.drawLine(f2, measuredHeight, measuredWidth - M, getMeasuredHeight() - 1, paint2);
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        kpa kpaVar = this.a;
        CharSequence text = kpaVar.getText();
        boolean isEmpty = TextUtils.isEmpty(text);
        xo xoVar = this.c;
        if (!isEmpty) {
            CharSequence text2 = xoVar.getText();
            if (!TextUtils.isEmpty(text2)) {
                text = TextUtils.concat(text, ": ", text2);
            }
        }
        if (this.f != null) {
            accessibilityNodeInfo.setClassName("android.widget.Switch");
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(this.f.h);
            StringBuilder sb = new StringBuilder();
            sb.append(kpaVar.getText());
            if (!TextUtils.isEmpty(xoVar.getText())) {
                sb.append('\n');
                sb.append(xoVar.getText());
            }
            accessibilityNodeInfo.setContentDescription(sb);
        } else if (!TextUtils.isEmpty(text)) {
            accessibilityNodeInfo.setText(text);
        }
        accessibilityNodeInfo.addAction(16);
    }

    @Override
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int measuredWidth;
        int measuredWidth2;
        int i5;
        int M;
        int measuredWidth3;
        float f;
        float f2;
        int measuredWidth4;
        int i6;
        int i7;
        int i8 = i4 - i2;
        int i9 = i3 - i;
        kpa kpaVar = this.d;
        int textHeight = kpaVar.getTextHeight();
        xo xoVar = this.c;
        int max = ((i8 - Math.max(textHeight, xoVar.getTextHeight())) / 2) + 1;
        if (rf6.a0) {
            measuredWidth = pm.M(this.n - 6);
        } else {
            measuredWidth = (i9 - xoVar.getMeasuredWidth()) - pm.M(this.n - 6);
        }
        if (this.I && !rf6.a0) {
            measuredWidth = (i9 - xoVar.getMeasuredWidth()) - pm.M(this.n);
        }
        xoVar.layout(measuredWidth, max, xoVar.getMeasuredWidth() + measuredWidth, xoVar.getMeasuredHeight() + max);
        if (rf6.a0) {
            measuredWidth2 = pm.M(this.n - 6);
        } else {
            measuredWidth2 = (i9 - kpaVar.getMeasuredWidth()) - pm.M(this.n - 6);
        }
        kpaVar.layout(measuredWidth2, max, kpaVar.getMeasuredWidth() + measuredWidth2, kpaVar.getMeasuredHeight() + max);
        boolean z2 = rf6.a0;
        d79 d79Var = this.e;
        kpa kpaVar2 = this.a;
        if (z2) {
            int measuredWidth5 = getMeasuredWidth() - kpaVar2.getMeasuredWidth();
            if (d79Var.getVisibility() == 0) {
                i7 = this.s;
            } else {
                i7 = this.n;
            }
            M = measuredWidth5 - pm.M(i7);
        } else {
            if (d79Var.getVisibility() == 0) {
                i5 = this.s;
            } else {
                i5 = this.n;
            }
            M = pm.M(i5);
        }
        kpa kpaVar3 = this.b;
        if (kpaVar3.getVisibility() == 0) {
            if (this.x > 50) {
                i6 = 4;
            } else {
                i6 = 2;
            }
            float f3 = i6;
            int M2 = pm.M(1.0f) + qp8.E(f3, (i8 - kpaVar2.getTextHeight()) - kpaVar3.getTextHeight(), 2);
            kpaVar2.layout(M, M2, kpaVar2.getMeasuredWidth() + M, kpaVar2.getMeasuredHeight() + M2);
            int M3 = pm.M(f3) + kpaVar2.getTextHeight() + M2;
            kpaVar3.layout(M, M3, kpaVar3.getMeasuredWidth() + M, kpaVar3.getMeasuredHeight() + M3);
        } else {
            int M4 = pm.M(1.0f) + ((i8 - kpaVar2.getTextHeight()) / 2);
            kpaVar2.layout(M, M4, kpaVar2.getMeasuredWidth() + M, kpaVar2.getMeasuredHeight() + M4);
        }
        if (d79Var.getVisibility() == 0) {
            if (this.x > 50) {
                f2 = 0.0f;
            } else {
                f2 = 2.0f;
            }
            int M5 = pm.M(1.0f) + ((((i8 - d79Var.getMeasuredHeight()) / 2) + pm.M(f2)) - d79Var.getPaddingTop());
            if (!rf6.a0) {
                measuredWidth4 = pm.M(this.y);
            } else {
                measuredWidth4 = (i9 - d79Var.getMeasuredWidth()) - pm.M(this.y);
            }
            d79Var.layout(measuredWidth4, M5, d79Var.getMeasuredWidth() + measuredWidth4, d79Var.getMeasuredHeight() + M5);
        }
        ImageView imageView = this.h;
        if (imageView.getVisibility() == 0) {
            int M6 = pm.M(1.0f) + ((i8 - imageView.getMeasuredHeight()) / 2);
            if (this.w) {
                f = this.n - 6;
            } else {
                f = 23.0f;
            }
            int M7 = pm.M(f);
            if (!rf6.a0) {
                M7 = (i9 - imageView.getMeasuredWidth()) - M7;
            }
            imageView.layout(M7, M6, imageView.getMeasuredWidth() + M7, imageView.getMeasuredHeight() + M6);
        }
        Switch r9 = this.f;
        if (r9 != null && r9.getVisibility() == 0) {
            int measuredHeight = (i8 - this.f.getMeasuredHeight()) / 2;
            if (rf6.a0) {
                measuredWidth3 = pm.M(22.0f);
            } else {
                measuredWidth3 = (i9 - this.f.getMeasuredWidth()) - pm.M(22.0f);
            }
            Switch r10 = this.f;
            r10.layout(measuredWidth3, measuredHeight, r10.getMeasuredWidth() + measuredWidth3, this.f.getMeasuredHeight() + measuredHeight);
        }
    }

    @Override
    public void onMeasure(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        CharSequence charSequence;
        int size = View.MeasureSpec.getSize(i);
        int M = pm.M(this.x);
        int i9 = this.Q;
        xo xoVar = this.c;
        if (i9 != 0 && i9 != size && (charSequence = this.V) != null) {
            xoVar.c(TextUtils.ellipsize(charSequence, xoVar.getPaint(), pm.q.x / 2.5f, TextUtils.TruncateAt.END), false, true);
        }
        this.Q = size;
        boolean z = this.I;
        byte b = this.n;
        kpa kpaVar = this.b;
        kpa kpaVar2 = this.d;
        kpa kpaVar3 = this.a;
        if (z) {
            kpaVar3.measure(qp8.g(b + 71, size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(pm.M(20.0f), 1073741824));
            kpaVar.measure(qp8.g(this.n + 71, size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(pm.M(20.0f), 1073741824));
            int M2 = (size - pm.M(this.n + 103)) - kpaVar3.getTextWidth();
            if (rf6.a0) {
                i7 = Integer.MIN_VALUE;
            } else {
                i7 = 1073741824;
            }
            xoVar.measure(View.MeasureSpec.makeMeasureSpec(M2, i7), View.MeasureSpec.makeMeasureSpec(pm.M(20.0f), 1073741824));
            int M3 = (size - pm.M(this.n + 103)) - kpaVar3.getTextWidth();
            if (rf6.a0) {
                i8 = Integer.MIN_VALUE;
            } else {
                i8 = 1073741824;
            }
            kpaVar2.measure(View.MeasureSpec.makeMeasureSpec(M3, i8), View.MeasureSpec.makeMeasureSpec(pm.M(20.0f), 1073741824));
        } else {
            int M4 = size - pm.M(b);
            if (rf6.a0) {
                i3 = Integer.MIN_VALUE;
            } else {
                i3 = 1073741824;
            }
            xoVar.measure(View.MeasureSpec.makeMeasureSpec(M4, i3), View.MeasureSpec.makeMeasureSpec(pm.M(20.0f), 1073741824));
            int M5 = size - pm.M(this.n);
            if (rf6.a0) {
                i4 = Integer.MIN_VALUE;
            } else {
                i4 = 1073741824;
            }
            kpaVar2.measure(View.MeasureSpec.makeMeasureSpec(M5, i4), View.MeasureSpec.makeMeasureSpec(pm.M(20.0f), 1073741824));
            if (xoVar.getVisibility() == 0) {
                i5 = xoVar.d();
            } else {
                i5 = 0;
            }
            if (kpaVar2.getVisibility() == 0) {
                i6 = kpaVar2.getTextWidth();
            } else {
                i6 = 0;
            }
            int max = Math.max(i5, i6);
            kpaVar3.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, (size - pm.M(this.n + 71)) - max), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(pm.M(20.0f), 1073741824));
            kpaVar.measure(View.MeasureSpec.makeMeasureSpec((size - pm.M(this.n + 71)) - max, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(pm.M(20.0f), 1073741824));
        }
        d79 d79Var = this.e;
        if (d79Var.getVisibility() == 0) {
            d79Var.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(M, Integer.MIN_VALUE));
        }
        ImageView imageView = this.h;
        if (imageView.getVisibility() == 0) {
            imageView.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(M, Integer.MIN_VALUE));
        }
        Switch r0 = this.f;
        if (r0 != null) {
            r0.measure(View.MeasureSpec.makeMeasureSpec(pm.M(37.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(pm.M(20.0f), 1073741824));
        }
        setMeasuredDimension(size, M + (this.r ? 1 : 0));
    }

    public final void p(CharSequence charSequence, Drawable drawable, boolean z) {
        this.s = c(false);
        this.y = 18;
        kpa kpaVar = this.a;
        kpaVar.l(charSequence, false);
        kpaVar.i(null);
        this.V = null;
        xo xoVar = this.c;
        xoVar.c(null, false, true);
        d79 d79Var = this.e;
        d79Var.setColorFilter((ColorFilter) null);
        if (drawable instanceof a79) {
            d79Var.setAnimation((a79) drawable);
        } else {
            d79Var.setImageDrawable(drawable);
        }
        d79Var.setVisibility(0);
        xoVar.setVisibility(8);
        this.h.setVisibility(8);
        d79Var.setPadding(0, pm.M(6.0f), 0, 0);
        this.r = z;
        setWillNotDraw(!z);
        cn cnVar = this.P;
        if (cnVar != null) {
            cnVar.g(null, false);
        }
    }

    public final void q(CharSequence charSequence, CharSequence charSequence2, boolean z, boolean z2) {
        CharSequence ellipsize;
        this.y = getDefaultImageLeft();
        this.s = c(false);
        kpa kpaVar = this.a;
        kpaVar.l(charSequence, false);
        kpaVar.i(null);
        this.V = charSequence2;
        xo xoVar = this.c;
        if (charSequence2 == null) {
            ellipsize = null;
        } else {
            ellipsize = TextUtils.ellipsize(charSequence2, xoVar.getPaint(), pm.q.x / 2.5f, TextUtils.TruncateAt.END);
        }
        xoVar.c(ellipsize, z, true);
        xoVar.setVisibility(0);
        this.d.setVisibility(8);
        this.e.setVisibility(8);
        this.h.setVisibility(8);
        this.r = z2;
        setWillNotDraw(!z2);
        Switch r7 = this.f;
        if (r7 != null) {
            r7.setVisibility(8);
        }
        cn cnVar = this.P;
        if (cnVar != null) {
            cnVar.g(null, false);
        }
    }

    public final void r(String str, String str2, boolean z, int i, int i2, int i3, boolean z2) {
        this.y = getDefaultImageLeft();
        this.s = c(false);
        kpa kpaVar = this.a;
        kpaVar.l(str, false);
        kpaVar.i(null);
        this.V = str2;
        xo xoVar = this.c;
        xoVar.c(TextUtils.ellipsize(str2, xoVar.getPaint(), pm.q.x / 2.5f, TextUtils.TruncateAt.END), z, true);
        xoVar.setVisibility(0);
        this.d.setVisibility(8);
        f(i2, i3, i);
        this.h.setVisibility(8);
        this.r = z2;
        setWillNotDraw(!z2);
        Switch r7 = this.f;
        if (r7 != null) {
            r7.setVisibility(8);
        }
        cn cnVar = this.P;
        if (cnVar != null) {
            cnVar.g(null, false);
        }
    }

    public final void s(CharSequence charSequence, CharSequence charSequence2, int i, boolean z) {
        u(charSequence, charSequence2, false, i, z);
    }

    public void setChecked(boolean z) {
        this.f.c(z, true);
    }

    public void setCompactLayout(boolean z) {
        this.W = z;
    }

    @Override
    public void setEnabled(boolean z) {
        i(z, true);
    }

    public void setImageLeft(int i) {
        this.y = i;
    }

    public void setNeedDivider(boolean z) {
        if (this.r != z) {
            this.r = z;
            setWillNotDraw(!z);
            invalidate();
        }
    }

    public void setOffsetFromImage(int i) {
        this.s = i;
    }

    public void setPrioritizeTitleOverValue(boolean z) {
        if (this.I != z) {
            this.I = z;
            requestLayout();
        }
    }

    public void setSubtitle(CharSequence charSequence) {
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        kpa kpaVar = this.b;
        if (!isEmpty) {
            kpaVar.setVisibility(0);
            kpaVar.l(charSequence, false);
            return;
        }
        kpaVar.setVisibility(8);
    }

    public void setTextColor(int i) {
        this.R = false;
        this.a.setTextColor(i);
    }

    public void setValueImageAlignedToValue(boolean z) {
        if (this.w != z) {
            this.w = z;
            requestLayout();
        }
    }

    public void setValueSticker(String str) {
        if (this.P == null) {
            cn cnVar = new cn(pm.M(30.0f), this);
            this.P = cnVar;
            if (this.K) {
                cnVar.a();
            }
        }
        ImageReceiver imageReceiver = new ImageReceiver(this);
        if (isAttachedToWindow()) {
            imageReceiver.H();
        }
        addOnAttachStateChangeListener(new pm8(imageReceiver, (byte) 1));
        imageReceiver.c0(str, "30_30", null, null, 0L);
        this.P.g(new vj5(imageReceiver, (byte) 8), true);
        invalidate();
    }

    public final void t(CharSequence charSequence, CharSequence charSequence2, Drawable drawable, boolean z) {
        this.s = c(false);
        this.y = 18;
        kpa kpaVar = this.a;
        kpaVar.l(charSequence, false);
        kpaVar.i(null);
        this.V = charSequence2;
        xo xoVar = this.c;
        xoVar.c(charSequence2, false, true);
        d79 d79Var = this.e;
        d79Var.setColorFilter((ColorFilter) null);
        if (drawable instanceof a79) {
            d79Var.setAnimation((a79) drawable);
        } else {
            d79Var.setImageDrawable(drawable);
        }
        d79Var.setVisibility(0);
        xoVar.setVisibility(0);
        this.h.setVisibility(8);
        d79Var.setPadding(0, pm.M(6.0f), 0, 0);
        this.r = z;
        setWillNotDraw(!z);
        cn cnVar = this.P;
        if (cnVar != null) {
            cnVar.g(null, false);
        }
    }

    public final void u(CharSequence charSequence, CharSequence charSequence2, boolean z, int i, boolean z2) {
        this.y = getDefaultImageLeft();
        this.s = c(false);
        kpa kpaVar = this.a;
        kpaVar.l(charSequence, false);
        kpaVar.i(null);
        d79 d79Var = this.e;
        d79Var.setVisibility(0);
        xo xoVar = this.c;
        if (charSequence2 != null) {
            float h = wj5.h(charSequence, kpaVar.getTextPaint());
            this.V = charSequence2;
            xoVar.c(TextUtils.ellipsize(charSequence2, xoVar.getPaint(), (int) Math.max(1.0f, pm.q.x - ((h + pm.M(this.s)) + pm.M(16.0f))), TextUtils.TruncateAt.END), z, true);
        } else {
            xoVar.c("", z, true);
        }
        xoVar.setVisibility(0);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        d79Var.setTranslationX(0.0f);
        d79Var.setTranslationY(0.0f);
        d79Var.setPadding(0, pm.M(7.0f), 0, 0);
        d79Var.setImageResource(i);
        this.r = z2;
        setWillNotDraw(!z2);
        Switch r9 = this.f;
        if (r9 != null) {
            r9.setVisibility(8);
        }
        cn cnVar = this.P;
        if (cnVar != null) {
            cnVar.g(null, false);
        }
    }

    @Override
    public final void updateColors() {
        wue wueVar = this.J;
        if (!this.R && !this.S) {
            try {
                int u0 = ave.u0(ave.s6, wueVar);
                int u02 = ave.u0(ave.C6, wueVar);
                int e = e(u0);
                int e2 = e(u02);
                if (e == u0 && e2 == u02) {
                    return;
                }
                this.b.setTextColor(e);
                this.c.setTextColor(e2);
                this.d.setTextColor(e2);
                return;
            } catch (Exception e3) {
                qe4.g(e3, true);
                return;
            }
        }
        try {
            a();
        } catch (Exception e4) {
            qe4.g(e4, true);
        }
    }

    public final void v(CharSequence charSequence, Drawable drawable, boolean z) {
        this.y = getDefaultImageLeft();
        this.s = c(false);
        kpa kpaVar = this.a;
        kpaVar.l(charSequence, false);
        kpaVar.i(null);
        this.V = null;
        xo xoVar = this.c;
        xoVar.c(null, false, true);
        ImageView imageView = this.h;
        imageView.setVisibility(0);
        imageView.setImageDrawable(drawable);
        xoVar.setVisibility(8);
        this.d.setVisibility(8);
        d79 d79Var = this.e;
        d79Var.setVisibility(8);
        d79Var.setPadding(0, pm.M(7.0f), 0, 0);
        this.r = z;
        setWillNotDraw(!z);
        Switch r7 = this.f;
        if (r7 != null) {
            r7.setVisibility(8);
        }
        cn cnVar = this.P;
        if (cnVar != null) {
            cnVar.g(null, false);
        }
    }

    public final void w(CharSequence charSequence, boolean z) {
        CharSequence ellipsize;
        xo xoVar = this.c;
        if (charSequence == null) {
            ellipsize = "";
        } else {
            this.V = charSequence;
            ellipsize = TextUtils.ellipsize(charSequence, xoVar.getPaint(), pm.q.x / 2.5f, TextUtils.TruncateAt.END);
        }
        xoVar.c(ellipsize, z, true);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public int e(int i) {
        return i;
    }

    public void setValueSticker(TLRPC.Document document) {
        if (this.P == null) {
            cn cnVar = new cn(pm.M(30.0f), this);
            this.P = cnVar;
            if (this.K) {
                cnVar.a();
            }
        }
        this.P.h(document, 1, true);
        invalidate();
    }

    public rre(Context context, wue wueVar) {
        this(20, wueVar, context, false, false);
    }

    public rre(int i, Context context, boolean z) {
        this(i, null, context, z, false);
    }

    public rre(Context context) {
        this(20, null, context, false, false);
    }
}
