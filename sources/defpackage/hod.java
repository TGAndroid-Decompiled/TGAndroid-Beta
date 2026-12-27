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
public class hod extends FrameLayout implements hrd {
    public static final int d0 = 0;
    public boolean H;
    public boolean I;
    public final krd J;
    public boolean K;
    public byte L;
    public boolean M;
    public float N;
    public float O;
    public nn P;
    public int Q;
    public boolean R;
    public boolean S;
    public int T;
    public PorterDuffColorFilter U;
    public CharSequence V;
    public boolean W;
    public final i5b a;
    public Paint a0;
    public final i5b b;
    public boolean b0;
    public final ip c;
    public int c0;
    public final i5b d;
    public final tj9 e;
    public Switch f;
    public final ImageView h;
    public byte n;
    public boolean r;
    public int s;
    public boolean w;
    public byte x;
    public int y;

    public hod(int i, krd krdVar, Context context, boolean z, boolean z2) {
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
        this.J = krdVar;
        this.n = i;
        i5b i5bVar = new i5b(context);
        this.a = i5bVar;
        if (z) {
            i2 = ord.d5;
        } else {
            i2 = ord.A6;
        }
        qsd.W(i5bVar, i2, krdVar);
        i5bVar.setTextSize(16);
        if (qo6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        i5bVar.setGravity(i3);
        i5bVar.setImportantForAccessibility(2);
        addView(i5bVar, tzg.c(-1.0f, -2));
        i5b i5bVar2 = new i5b(context);
        this.b = i5bVar2;
        if (z) {
            i4 = ord.j5;
        } else {
            i4 = ord.s6;
        }
        qsd.W(i5bVar2, i4, krdVar);
        i5bVar2.setTextSize(13);
        if (qo6.a0) {
            i5 = 5;
        } else {
            i5 = 3;
        }
        i5bVar2.setGravity(i5);
        i5bVar2.setImportantForAccessibility(2);
        addView(i5bVar2, tzg.c(-1.0f, -2));
        ip ipVar = new ip(context, false, true, true);
        this.c = ipVar;
        if (z) {
            i6 = ord.h5;
        } else {
            i6 = ord.C6;
        }
        qsd.U(ipVar, i6, krdVar);
        ipVar.setPadding(0, an.M(18.0f), 0, an.M(18.0f));
        ipVar.setTextSize(an.M(16.0f));
        if (qo6.a0) {
            i7 = 3;
        } else {
            i7 = 5;
        }
        ipVar.setGravity(i7);
        ipVar.setImportantForAccessibility(2);
        ipVar.setTranslationY(an.M(-2.0f));
        addView(ipVar);
        i5b i5bVar3 = new i5b(context);
        this.d = i5bVar3;
        Boolean bool = Boolean.FALSE;
        if (!i5bVar3.T) {
            i5bVar3.s0 = true;
            i5bVar3.u0 = bool;
            i5bVar3.m();
            i5bVar3.b();
        }
        i5bVar3.v0 = 18;
        i5bVar3.m();
        if (z) {
            i8 = ord.h5;
        } else {
            i8 = ord.C6;
        }
        qsd.W(i5bVar3, i8, krdVar);
        if (qo6.a0) {
            i9 = 3;
        } else {
            i9 = 5;
        }
        i5bVar3.setGravity(i9);
        i5bVar3.setTextSize(16);
        i5bVar3.setImportantForAccessibility(2);
        i5bVar3.setVisibility(8);
        addView(i5bVar3);
        ?? imageView = new ImageView(context);
        this.e = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        if (z) {
            i10 = ord.D5;
        } else {
            i10 = ord.g6;
        }
        qsd.s(imageView, i10, krdVar, PorterDuff.Mode.SRC_IN);
        addView(imageView);
        ImageView imageView2 = new ImageView(context);
        this.h = imageView2;
        imageView2.setScaleType(scaleType);
        addView(imageView2);
        if (z2) {
            Switch r3 = new Switch(context, krdVar);
            this.f = r3;
            int i11 = ord.G6;
            int i12 = ord.H6;
            int i13 = ord.X5;
            r3.d(i11, i12, i13, i13);
            addView(this.f, tzg.d(37, 20.0f, (qo6.a0 ? 3 : 5) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
        }
        setFocusable(true);
    }

    public static SpannableStringBuilder b(String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        spannableStringBuilder.append((CharSequence) "  d");
        xn4 xn4Var = new xn4();
        xn4Var.f = ord.v0(null, ord.uk, false);
        xn4Var.n = false;
        spannableStringBuilder.setSpan(xn4Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
        return spannableStringBuilder;
    }

    public final void a() {
        int i;
        i5b i5bVar = this.a;
        if (i5bVar.getTag() instanceof Integer) {
            i = ((Integer) i5bVar.getTag()).intValue();
        } else {
            i = ord.A6;
        }
        krd krdVar = this.J;
        int u0 = ord.u0(i, krdVar);
        if (i != ord.d5 && i != ord.A6) {
            u0 = e(u0);
        }
        if (this.R) {
            i5bVar.setTextColor(u0);
        }
        if (this.S) {
            tj9 tj9Var = this.e;
            if (tj9Var.getTag() instanceof Integer) {
                int intValue = ((Integer) tj9Var.getTag()).intValue();
                int u02 = ord.u0(intValue, krdVar);
                if (intValue != ord.D5 && intValue != ord.g6) {
                    u02 = e(u02);
                }
                if (u02 != this.T || tj9Var.getColorFilter() != this.U) {
                    this.T = u02;
                    PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(u02, PorterDuff.Mode.SRC_IN);
                    this.U = porterDuffColorFilter;
                    tj9Var.setColorFilter(porterDuffColorFilter);
                }
            }
        }
        this.b.setTextColor(e(ord.u0(ord.s6, krdVar)));
        int i2 = ord.C6;
        this.c.setTextColor(e(ord.u0(i2, krdVar)));
        this.d.setTextColor(e(ord.u0(i2, krdVar)));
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
                paint.setColor(ord.u0(ord.I5, this.J));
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
            RectF rectF = an.P;
            rectF.set((getMeasuredWidth() - an.M(21.0f)) - an.M(this.L), measuredHeight - an.M(3.0f), getMeasuredWidth() - an.M(21.0f), an.M(3.0f) + measuredHeight);
            if (qo6.a0) {
                rectF.left = getMeasuredWidth() - rectF.left;
                rectF.right = getMeasuredWidth() - rectF.right;
            }
            canvas.drawRoundRect(rectF, an.M(3.0f), an.M(3.0f), this.a0);
            invalidate();
        }
        float f8 = 1.0f - this.O;
        nn nnVar = this.P;
        if (nnVar == null) {
            e = 1.0f;
        } else {
            e = 1.0f - nnVar.e();
        }
        float f9 = f8 * e;
        if (isEnabled()) {
            f2 = 1.0f;
        } else {
            f2 = 0.5f;
        }
        this.c.setAlpha(f9 * f2);
        float f10 = 1.0f - this.O;
        nn nnVar2 = this.P;
        if (nnVar2 == null) {
            e2 = 1.0f;
        } else {
            e2 = 1.0f - nnVar2.e();
        }
        float f11 = f10 * e2;
        if (!isEnabled()) {
            f3 = 0.5f;
        }
        this.d.setAlpha(f11 * f3);
        super.dispatchDraw(canvas);
        nn nnVar3 = this.P;
        if (nnVar3 != null) {
            nnVar3.setBounds((getWidth() - this.P.s) - an.M(18.0f), (getHeight() - this.P.s) / 2, getWidth() - an.M(18.0f), (getHeight() + this.P.s) / 2);
            this.P.draw(canvas);
        }
    }

    public final void f(int i, int i2, int i3) {
        float f;
        boolean o;
        this.s = c(true);
        tj9 tj9Var = this.e;
        tj9Var.setVisibility(0);
        tj9Var.setPadding(an.M(2.0f), an.M(2.0f), an.M(2.0f), an.M(2.0f));
        if (qo6.a0) {
            f = 0.0f;
        } else {
            f = -3.0f;
        }
        tj9Var.setTranslationX(an.M(f));
        tj9Var.setImageResource(i3);
        this.S = false;
        tj9Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        krd krdVar = this.J;
        if (krdVar != null) {
            o = krdVar.a();
        } else {
            o = ord.I.o();
        }
        si7 si7Var = new si7((byte) 1);
        si7Var.b(i, i2);
        si7Var.b = o;
        tj9Var.setBackground(si7Var);
    }

    public final void g(int i, int i2) {
        krd krdVar = this.J;
        int u0 = ord.u0(i2, krdVar);
        i5b i5bVar = this.a;
        i5bVar.setTextColor(u0);
        i5bVar.setTag(Integer.valueOf(i2));
        this.R = true;
        if (i >= 0) {
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(ord.u0(i, krdVar), PorterDuff.Mode.SRC_IN);
            tj9 tj9Var = this.e;
            tj9Var.setColorFilter(porterDuffColorFilter);
            tj9Var.setTag(Integer.valueOf(i));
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

    public tj9 getImageView() {
        return this.e;
    }

    public i5b getTextView() {
        return this.a;
    }

    public ImageView getValueImageView() {
        return this.h;
    }

    public ip getValueTextView() {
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
        i5b i5bVar = this.a;
        if (i <= 0) {
            i5bVar.i(null);
            return;
        }
        i5bVar.i(new ud(i, this.J, getContext(), false));
        i5bVar.setDrawablePadding(an.M(6.0f));
    }

    public final void k(CharSequence charSequence, boolean z) {
        this.y = getDefaultImageLeft();
        i5b i5bVar = this.a;
        i5bVar.l(charSequence, false);
        i5bVar.i(null);
        this.V = null;
        ip ipVar = this.c;
        ipVar.c(null, false, true);
        this.e.setVisibility(8);
        ipVar.setVisibility(8);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        this.r = z;
        setWillNotDraw(!z);
        nn nnVar = this.P;
        if (nnVar != null) {
            nnVar.g(null, false);
        }
    }

    public final void l(CharSequence charSequence, boolean z, boolean z2) {
        this.y = getDefaultImageLeft();
        this.s = c(false);
        i5b i5bVar = this.a;
        i5bVar.l(charSequence, false);
        i5bVar.i(null);
        this.e.setVisibility(8);
        this.h.setVisibility(8);
        this.r = z2;
        Switch r6 = this.f;
        if (r6 != null) {
            r6.setVisibility(0);
            this.f.c(z, false);
        }
        setWillNotDraw(!this.r);
        nn nnVar = this.P;
        if (nnVar != null) {
            nnVar.g(null, false);
        }
    }

    public final void m(String str, boolean z, int i, int i2, boolean z2) {
        int i3;
        this.y = getDefaultImageLeft();
        this.s = c(false);
        i5b i5bVar = this.a;
        i5bVar.l(str, false);
        i5bVar.i(null);
        this.c.setVisibility(8);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        f(i2, i2, i);
        if (this.f == null) {
            Switch r11 = new Switch(getContext(), this.J);
            this.f = r11;
            int i4 = ord.G6;
            int i5 = ord.H6;
            int i6 = ord.X5;
            r11.d(i4, i5, i6, i6);
            Switch r112 = this.f;
            if (qo6.a0) {
                i3 = 3;
            } else {
                i3 = 5;
            }
            addView(r112, tzg.d(37, 20.0f, i3 | 16, 22.0f, 0.0f, 22.0f, 0.0f));
        }
        Switch r113 = this.f;
        if (r113 != null) {
            r113.setVisibility(0);
            this.f.c(z, false);
        }
        this.r = z2;
        setWillNotDraw(!z2);
        nn nnVar = this.P;
        if (nnVar != null) {
            nnVar.g(null, false);
        }
    }

    public final void n(int i, String str, boolean z) {
        this.y = getDefaultImageLeft();
        this.s = c(false);
        i5b i5bVar = this.a;
        i5bVar.l(str, false);
        i5bVar.i(null);
        this.c.setVisibility(8);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        Switch r1 = this.f;
        if (r1 != null) {
            r1.setVisibility(0);
            this.f.c(z, false);
        }
        tj9 tj9Var = this.e;
        tj9Var.setVisibility(0);
        tj9Var.setPadding(0, an.M(7.0f), 0, 0);
        tj9Var.setImageResource(i);
        this.r = false;
        setWillNotDraw(true);
        nn nnVar = this.P;
        if (nnVar != null) {
            nnVar.g(null, false);
        }
    }

    public final void o(int i, CharSequence charSequence, boolean z) {
        this.y = getDefaultImageLeft();
        this.s = c(false);
        i5b i5bVar = this.a;
        i5bVar.l(charSequence, false);
        i5bVar.i(null);
        this.V = null;
        ip ipVar = this.c;
        ipVar.c(null, false, true);
        tj9 tj9Var = this.e;
        tj9Var.setImageResource(i);
        tj9Var.setVisibility(0);
        ipVar.setVisibility(8);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        tj9Var.setPadding(0, an.M(7.0f), 0, 0);
        this.r = z;
        setWillNotDraw(!z);
        nn nnVar = this.P;
        if (nnVar != null) {
            nnVar.g(null, false);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.K = true;
        nn nnVar = this.P;
        if (nnVar != null) {
            nnVar.a();
        }
    }

    @Override
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.K = false;
        nn nnVar = this.P;
        if (nnVar != null) {
            nnVar.b();
        }
    }

    @Override
    public void onDraw(Canvas canvas) {
        Paint paint;
        int i;
        float f;
        if (this.r) {
            krd krdVar = this.J;
            if (krdVar != null) {
                paint = krdVar.c("paintDivider");
            } else {
                paint = null;
            }
            if (paint == null) {
                paint = ord.h0;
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
            int M = an.M(i);
            if (qo6.a0) {
                f = 0.0f;
            } else {
                f = M;
            }
            float f2 = f;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (!qo6.a0) {
                M = 0;
            }
            canvas.drawLine(f2, measuredHeight, measuredWidth - M, getMeasuredHeight() - 1, paint2);
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        i5b i5bVar = this.a;
        CharSequence text = i5bVar.getText();
        boolean isEmpty = TextUtils.isEmpty(text);
        ip ipVar = this.c;
        if (!isEmpty) {
            CharSequence text2 = ipVar.getText();
            if (!TextUtils.isEmpty(text2)) {
                text = TextUtils.concat(text, ": ", text2);
            }
        }
        if (this.f != null) {
            accessibilityNodeInfo.setClassName("android.widget.Switch");
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(this.f.h);
            StringBuilder sb = new StringBuilder();
            sb.append(i5bVar.getText());
            if (!TextUtils.isEmpty(ipVar.getText())) {
                sb.append('\n');
                sb.append(ipVar.getText());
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
        i5b i5bVar = this.d;
        int textHeight = i5bVar.getTextHeight();
        ip ipVar = this.c;
        int max = ((i8 - Math.max(textHeight, ipVar.getTextHeight())) / 2) + 1;
        if (qo6.a0) {
            measuredWidth = an.M(this.n - 6);
        } else {
            measuredWidth = (i9 - ipVar.getMeasuredWidth()) - an.M(this.n - 6);
        }
        if (this.I && !qo6.a0) {
            measuredWidth = (i9 - ipVar.getMeasuredWidth()) - an.M(this.n);
        }
        ipVar.layout(measuredWidth, max, ipVar.getMeasuredWidth() + measuredWidth, ipVar.getMeasuredHeight() + max);
        if (qo6.a0) {
            measuredWidth2 = an.M(this.n - 6);
        } else {
            measuredWidth2 = (i9 - i5bVar.getMeasuredWidth()) - an.M(this.n - 6);
        }
        i5bVar.layout(measuredWidth2, max, i5bVar.getMeasuredWidth() + measuredWidth2, i5bVar.getMeasuredHeight() + max);
        boolean z2 = qo6.a0;
        tj9 tj9Var = this.e;
        i5b i5bVar2 = this.a;
        if (z2) {
            int measuredWidth5 = getMeasuredWidth() - i5bVar2.getMeasuredWidth();
            if (tj9Var.getVisibility() == 0) {
                i7 = this.s;
            } else {
                i7 = this.n;
            }
            M = measuredWidth5 - an.M(i7);
        } else {
            if (tj9Var.getVisibility() == 0) {
                i5 = this.s;
            } else {
                i5 = this.n;
            }
            M = an.M(i5);
        }
        i5b i5bVar3 = this.b;
        if (i5bVar3.getVisibility() == 0) {
            if (this.x > 50) {
                i6 = 4;
            } else {
                i6 = 2;
            }
            float f3 = i6;
            int M2 = an.M(1.0f) + g19.E(f3, (i8 - i5bVar2.getTextHeight()) - i5bVar3.getTextHeight(), 2);
            i5bVar2.layout(M, M2, i5bVar2.getMeasuredWidth() + M, i5bVar2.getMeasuredHeight() + M2);
            int M3 = an.M(f3) + i5bVar2.getTextHeight() + M2;
            i5bVar3.layout(M, M3, i5bVar3.getMeasuredWidth() + M, i5bVar3.getMeasuredHeight() + M3);
        } else {
            int M4 = an.M(1.0f) + ((i8 - i5bVar2.getTextHeight()) / 2);
            i5bVar2.layout(M, M4, i5bVar2.getMeasuredWidth() + M, i5bVar2.getMeasuredHeight() + M4);
        }
        if (tj9Var.getVisibility() == 0) {
            if (this.x > 50) {
                f2 = 0.0f;
            } else {
                f2 = 2.0f;
            }
            int M5 = an.M(1.0f) + ((((i8 - tj9Var.getMeasuredHeight()) / 2) + an.M(f2)) - tj9Var.getPaddingTop());
            if (!qo6.a0) {
                measuredWidth4 = an.M(this.y);
            } else {
                measuredWidth4 = (i9 - tj9Var.getMeasuredWidth()) - an.M(this.y);
            }
            tj9Var.layout(measuredWidth4, M5, tj9Var.getMeasuredWidth() + measuredWidth4, tj9Var.getMeasuredHeight() + M5);
        }
        ImageView imageView = this.h;
        if (imageView.getVisibility() == 0) {
            int M6 = an.M(1.0f) + ((i8 - imageView.getMeasuredHeight()) / 2);
            if (this.w) {
                f = this.n - 6;
            } else {
                f = 23.0f;
            }
            int M7 = an.M(f);
            if (!qo6.a0) {
                M7 = (i9 - imageView.getMeasuredWidth()) - M7;
            }
            imageView.layout(M7, M6, imageView.getMeasuredWidth() + M7, imageView.getMeasuredHeight() + M6);
        }
        Switch r9 = this.f;
        if (r9 != null && r9.getVisibility() == 0) {
            int measuredHeight = (i8 - this.f.getMeasuredHeight()) / 2;
            if (qo6.a0) {
                measuredWidth3 = an.M(22.0f);
            } else {
                measuredWidth3 = (i9 - this.f.getMeasuredWidth()) - an.M(22.0f);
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
        int M = an.M(this.x);
        int i9 = this.Q;
        ip ipVar = this.c;
        if (i9 != 0 && i9 != size && (charSequence = this.V) != null) {
            ipVar.c(TextUtils.ellipsize(charSequence, ipVar.getPaint(), an.q.x / 2.5f, TextUtils.TruncateAt.END), false, true);
        }
        this.Q = size;
        boolean z = this.I;
        byte b = this.n;
        i5b i5bVar = this.b;
        i5b i5bVar2 = this.d;
        i5b i5bVar3 = this.a;
        if (z) {
            i5bVar3.measure(g19.g(b + 71, size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(an.M(20.0f), 1073741824));
            i5bVar.measure(g19.g(this.n + 71, size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(an.M(20.0f), 1073741824));
            int M2 = (size - an.M(this.n + 103)) - i5bVar3.getTextWidth();
            if (qo6.a0) {
                i7 = Integer.MIN_VALUE;
            } else {
                i7 = 1073741824;
            }
            ipVar.measure(View.MeasureSpec.makeMeasureSpec(M2, i7), View.MeasureSpec.makeMeasureSpec(an.M(20.0f), 1073741824));
            int M3 = (size - an.M(this.n + 103)) - i5bVar3.getTextWidth();
            if (qo6.a0) {
                i8 = Integer.MIN_VALUE;
            } else {
                i8 = 1073741824;
            }
            i5bVar2.measure(View.MeasureSpec.makeMeasureSpec(M3, i8), View.MeasureSpec.makeMeasureSpec(an.M(20.0f), 1073741824));
        } else {
            int M4 = size - an.M(b);
            if (qo6.a0) {
                i3 = Integer.MIN_VALUE;
            } else {
                i3 = 1073741824;
            }
            ipVar.measure(View.MeasureSpec.makeMeasureSpec(M4, i3), View.MeasureSpec.makeMeasureSpec(an.M(20.0f), 1073741824));
            int M5 = size - an.M(this.n);
            if (qo6.a0) {
                i4 = Integer.MIN_VALUE;
            } else {
                i4 = 1073741824;
            }
            i5bVar2.measure(View.MeasureSpec.makeMeasureSpec(M5, i4), View.MeasureSpec.makeMeasureSpec(an.M(20.0f), 1073741824));
            if (ipVar.getVisibility() == 0) {
                i5 = ipVar.d();
            } else {
                i5 = 0;
            }
            if (i5bVar2.getVisibility() == 0) {
                i6 = i5bVar2.getTextWidth();
            } else {
                i6 = 0;
            }
            int max = Math.max(i5, i6);
            i5bVar3.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, (size - an.M(this.n + 71)) - max), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(an.M(20.0f), 1073741824));
            i5bVar.measure(View.MeasureSpec.makeMeasureSpec((size - an.M(this.n + 71)) - max, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(an.M(20.0f), 1073741824));
        }
        tj9 tj9Var = this.e;
        if (tj9Var.getVisibility() == 0) {
            tj9Var.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(M, Integer.MIN_VALUE));
        }
        ImageView imageView = this.h;
        if (imageView.getVisibility() == 0) {
            imageView.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(M, Integer.MIN_VALUE));
        }
        Switch r0 = this.f;
        if (r0 != null) {
            r0.measure(View.MeasureSpec.makeMeasureSpec(an.M(37.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(an.M(20.0f), 1073741824));
        }
        setMeasuredDimension(size, M + (this.r ? 1 : 0));
    }

    public final void p(CharSequence charSequence, Drawable drawable, boolean z) {
        this.s = c(false);
        this.y = 18;
        i5b i5bVar = this.a;
        i5bVar.l(charSequence, false);
        i5bVar.i(null);
        this.V = null;
        ip ipVar = this.c;
        ipVar.c(null, false, true);
        tj9 tj9Var = this.e;
        tj9Var.setColorFilter((ColorFilter) null);
        if (drawable instanceof qj9) {
            tj9Var.setAnimation((qj9) drawable);
        } else {
            tj9Var.setImageDrawable(drawable);
        }
        tj9Var.setVisibility(0);
        ipVar.setVisibility(8);
        this.h.setVisibility(8);
        tj9Var.setPadding(0, an.M(6.0f), 0, 0);
        this.r = z;
        setWillNotDraw(!z);
        nn nnVar = this.P;
        if (nnVar != null) {
            nnVar.g(null, false);
        }
    }

    public final void q(CharSequence charSequence, CharSequence charSequence2, boolean z, boolean z2) {
        CharSequence ellipsize;
        this.y = getDefaultImageLeft();
        this.s = c(false);
        i5b i5bVar = this.a;
        i5bVar.l(charSequence, false);
        i5bVar.i(null);
        this.V = charSequence2;
        ip ipVar = this.c;
        if (charSequence2 == null) {
            ellipsize = null;
        } else {
            ellipsize = TextUtils.ellipsize(charSequence2, ipVar.getPaint(), an.q.x / 2.5f, TextUtils.TruncateAt.END);
        }
        ipVar.c(ellipsize, z, true);
        ipVar.setVisibility(0);
        this.d.setVisibility(8);
        this.e.setVisibility(8);
        this.h.setVisibility(8);
        this.r = z2;
        setWillNotDraw(!z2);
        Switch r7 = this.f;
        if (r7 != null) {
            r7.setVisibility(8);
        }
        nn nnVar = this.P;
        if (nnVar != null) {
            nnVar.g(null, false);
        }
    }

    public final void r(String str, String str2, boolean z, int i, int i2, int i3, boolean z2) {
        this.y = getDefaultImageLeft();
        this.s = c(false);
        i5b i5bVar = this.a;
        i5bVar.l(str, false);
        i5bVar.i(null);
        this.V = str2;
        ip ipVar = this.c;
        ipVar.c(TextUtils.ellipsize(str2, ipVar.getPaint(), an.q.x / 2.5f, TextUtils.TruncateAt.END), z, true);
        ipVar.setVisibility(0);
        this.d.setVisibility(8);
        f(i2, i3, i);
        this.h.setVisibility(8);
        this.r = z2;
        setWillNotDraw(!z2);
        Switch r7 = this.f;
        if (r7 != null) {
            r7.setVisibility(8);
        }
        nn nnVar = this.P;
        if (nnVar != null) {
            nnVar.g(null, false);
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
        i5b i5bVar = this.b;
        if (!isEmpty) {
            i5bVar.setVisibility(0);
            i5bVar.l(charSequence, false);
            return;
        }
        i5bVar.setVisibility(8);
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
            nn nnVar = new nn(an.M(30.0f), this);
            this.P = nnVar;
            if (this.K) {
                nnVar.a();
            }
        }
        ImageReceiver imageReceiver = new ImageReceiver(this);
        if (isAttachedToWindow()) {
            imageReceiver.H();
        }
        addOnAttachStateChangeListener(new by8(imageReceiver, (byte) 1));
        imageReceiver.d0(str, "30_30", null, null, 0L);
        this.P.g(new ms5(imageReceiver, (byte) 8), true);
        invalidate();
    }

    public final void t(CharSequence charSequence, CharSequence charSequence2, Drawable drawable, boolean z) {
        this.s = c(false);
        this.y = 18;
        i5b i5bVar = this.a;
        i5bVar.l(charSequence, false);
        i5bVar.i(null);
        this.V = charSequence2;
        ip ipVar = this.c;
        ipVar.c(charSequence2, false, true);
        tj9 tj9Var = this.e;
        tj9Var.setColorFilter((ColorFilter) null);
        if (drawable instanceof qj9) {
            tj9Var.setAnimation((qj9) drawable);
        } else {
            tj9Var.setImageDrawable(drawable);
        }
        tj9Var.setVisibility(0);
        ipVar.setVisibility(0);
        this.h.setVisibility(8);
        tj9Var.setPadding(0, an.M(6.0f), 0, 0);
        this.r = z;
        setWillNotDraw(!z);
        nn nnVar = this.P;
        if (nnVar != null) {
            nnVar.g(null, false);
        }
    }

    public final void u(CharSequence charSequence, CharSequence charSequence2, boolean z, int i, boolean z2) {
        this.y = getDefaultImageLeft();
        this.s = c(false);
        i5b i5bVar = this.a;
        i5bVar.l(charSequence, false);
        i5bVar.i(null);
        tj9 tj9Var = this.e;
        tj9Var.setVisibility(0);
        ip ipVar = this.c;
        if (charSequence2 != null) {
            float h = ns5.h(charSequence, i5bVar.getTextPaint());
            this.V = charSequence2;
            ipVar.c(TextUtils.ellipsize(charSequence2, ipVar.getPaint(), (int) Math.max(1.0f, an.q.x - ((h + an.M(this.s)) + an.M(16.0f))), TextUtils.TruncateAt.END), z, true);
        } else {
            ipVar.c("", z, true);
        }
        ipVar.setVisibility(0);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        tj9Var.setTranslationX(0.0f);
        tj9Var.setTranslationY(0.0f);
        tj9Var.setPadding(0, an.M(7.0f), 0, 0);
        tj9Var.setImageResource(i);
        this.r = z2;
        setWillNotDraw(!z2);
        Switch r9 = this.f;
        if (r9 != null) {
            r9.setVisibility(8);
        }
        nn nnVar = this.P;
        if (nnVar != null) {
            nnVar.g(null, false);
        }
    }

    @Override
    public final void updateColors() {
        krd krdVar = this.J;
        if (!this.R && !this.S) {
            try {
                int u0 = ord.u0(ord.s6, krdVar);
                int u02 = ord.u0(ord.C6, krdVar);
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
                mk4.g(e3, true);
                return;
            }
        }
        try {
            a();
        } catch (Exception e4) {
            mk4.g(e4, true);
        }
    }

    public final void v(CharSequence charSequence, Drawable drawable, boolean z) {
        this.y = getDefaultImageLeft();
        this.s = c(false);
        i5b i5bVar = this.a;
        i5bVar.l(charSequence, false);
        i5bVar.i(null);
        this.V = null;
        ip ipVar = this.c;
        ipVar.c(null, false, true);
        ImageView imageView = this.h;
        imageView.setVisibility(0);
        imageView.setImageDrawable(drawable);
        ipVar.setVisibility(8);
        this.d.setVisibility(8);
        tj9 tj9Var = this.e;
        tj9Var.setVisibility(8);
        tj9Var.setPadding(0, an.M(7.0f), 0, 0);
        this.r = z;
        setWillNotDraw(!z);
        Switch r7 = this.f;
        if (r7 != null) {
            r7.setVisibility(8);
        }
        nn nnVar = this.P;
        if (nnVar != null) {
            nnVar.g(null, false);
        }
    }

    public final void w(CharSequence charSequence, boolean z) {
        CharSequence ellipsize;
        ip ipVar = this.c;
        if (charSequence == null) {
            ellipsize = "";
        } else {
            this.V = charSequence;
            ellipsize = TextUtils.ellipsize(charSequence, ipVar.getPaint(), an.q.x / 2.5f, TextUtils.TruncateAt.END);
        }
        ipVar.c(ellipsize, z, true);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public int e(int i) {
        return i;
    }

    public void setValueSticker(TLRPC.Document document) {
        if (this.P == null) {
            nn nnVar = new nn(an.M(30.0f), this);
            this.P = nnVar;
            if (this.K) {
                nnVar.a();
            }
        }
        this.P.h(document, 1, true);
        invalidate();
    }

    public hod(Context context, krd krdVar) {
        this(20, krdVar, context, false, false);
    }

    public hod(int i, Context context, boolean z) {
        this(i, null, context, z, false);
    }

    public hod(Context context) {
        this(20, null, context, false, false);
    }
}
