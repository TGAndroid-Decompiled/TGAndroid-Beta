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
public class gxb extends FrameLayout implements h0c {
    public static final int a0 = 0;
    public boolean E;
    public boolean F;
    public final k0c G;
    public boolean H;
    public byte I;
    public boolean J;
    public float K;
    public float L;
    public om M;
    public int N;
    public boolean O;
    public boolean P;
    public int Q;
    public PorterDuffColorFilter R;
    public CharSequence S;
    public boolean T;
    public Paint U;
    public boolean V;
    public int W;
    public final xxa a;
    public final xxa b;
    public final jo c;
    public final xxa d;
    public final fd9 e;
    public Switch f;
    public final ImageView h;
    public byte n;
    public boolean r;
    public int s;
    public boolean w;
    public byte x;
    public int y;

    public gxb(int i, k0c k0cVar, Context context, boolean z, boolean z2) {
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
        this.G = k0cVar;
        this.n = i;
        xxa xxaVar = new xxa(context);
        this.a = xxaVar;
        if (z) {
            i2 = p0c.d5;
        } else {
            i2 = p0c.A6;
        }
        r1c.W(xxaVar, i2, k0cVar);
        xxaVar.setTextSize(16);
        if (wi6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        xxaVar.setGravity(i3);
        xxaVar.setImportantForAccessibility(2);
        addView(xxaVar, o6f.c(-1.0f, -2));
        xxa xxaVar2 = new xxa(context);
        this.b = xxaVar2;
        if (z) {
            i4 = p0c.j5;
        } else {
            i4 = p0c.s6;
        }
        r1c.W(xxaVar2, i4, k0cVar);
        xxaVar2.setTextSize(13);
        if (wi6.a0) {
            i5 = 5;
        } else {
            i5 = 3;
        }
        xxaVar2.setGravity(i5);
        xxaVar2.setImportantForAccessibility(2);
        addView(xxaVar2, o6f.c(-1.0f, -2));
        jo joVar = new jo(context, false, true, true);
        this.c = joVar;
        if (z) {
            i6 = p0c.h5;
        } else {
            i6 = p0c.C6;
        }
        r1c.U(joVar, i6, k0cVar);
        joVar.setPadding(0, bm.M(18.0f), 0, bm.M(18.0f));
        joVar.setTextSize(bm.M(16.0f));
        if (wi6.a0) {
            i7 = 3;
        } else {
            i7 = 5;
        }
        joVar.setGravity(i7);
        joVar.setImportantForAccessibility(2);
        joVar.setTranslationY(bm.M(-2.0f));
        addView(joVar);
        xxa xxaVar3 = new xxa(context);
        this.d = xxaVar3;
        Boolean bool = Boolean.FALSE;
        if (!xxaVar3.Q) {
            xxaVar3.p0 = true;
            xxaVar3.r0 = bool;
            xxaVar3.m();
            xxaVar3.b();
        }
        xxaVar3.s0 = 18;
        xxaVar3.m();
        if (z) {
            i8 = p0c.h5;
        } else {
            i8 = p0c.C6;
        }
        r1c.W(xxaVar3, i8, k0cVar);
        if (wi6.a0) {
            i9 = 3;
        } else {
            i9 = 5;
        }
        xxaVar3.setGravity(i9);
        xxaVar3.setTextSize(16);
        xxaVar3.setImportantForAccessibility(2);
        xxaVar3.setVisibility(8);
        addView(xxaVar3);
        ?? imageView = new ImageView(context);
        this.e = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        if (z) {
            i10 = p0c.D5;
        } else {
            i10 = p0c.g6;
        }
        r1c.s(imageView, i10, k0cVar, PorterDuff.Mode.SRC_IN);
        addView(imageView);
        ImageView imageView2 = new ImageView(context);
        this.h = imageView2;
        imageView2.setScaleType(scaleType);
        addView(imageView2);
        if (z2) {
            Switch r3 = new Switch(context, k0cVar);
            this.f = r3;
            int i11 = p0c.G6;
            int i12 = p0c.H6;
            int i13 = p0c.X5;
            r3.d(i11, i12, i13, i13);
            addView(this.f, o6f.d(37, 20.0f, (wi6.a0 ? 3 : 5) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
        }
        setFocusable(true);
    }

    public static SpannableStringBuilder b(String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        spannableStringBuilder.append((CharSequence) "  d");
        ij4 ij4Var = new ij4();
        ij4Var.f = p0c.v0(null, p0c.uk, false);
        ij4Var.n = false;
        spannableStringBuilder.setSpan(ij4Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
        return spannableStringBuilder;
    }

    public final void a() {
        int i;
        xxa xxaVar = this.a;
        if (xxaVar.getTag() instanceof Integer) {
            i = ((Integer) xxaVar.getTag()).intValue();
        } else {
            i = p0c.A6;
        }
        k0c k0cVar = this.G;
        int u0 = p0c.u0(i, k0cVar);
        if (i != p0c.d5 && i != p0c.A6) {
            u0 = e(u0);
        }
        if (this.O) {
            xxaVar.setTextColor(u0);
        }
        if (this.P) {
            fd9 fd9Var = this.e;
            if (fd9Var.getTag() instanceof Integer) {
                int intValue = ((Integer) fd9Var.getTag()).intValue();
                int u02 = p0c.u0(intValue, k0cVar);
                if (intValue != p0c.D5 && intValue != p0c.g6) {
                    u02 = e(u02);
                }
                if (u02 != this.Q || fd9Var.getColorFilter() != this.R) {
                    this.Q = u02;
                    PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(u02, PorterDuff.Mode.SRC_IN);
                    this.R = porterDuffColorFilter;
                    fd9Var.setColorFilter(porterDuffColorFilter);
                }
            }
        }
        this.b.setTextColor(e(p0c.u0(p0c.s6, k0cVar)));
        int i2 = p0c.C6;
        this.c.setTextColor(e(p0c.u0(i2, k0cVar)));
        this.d.setTextColor(e(p0c.u0(i2, k0cVar)));
    }

    public final int c(boolean z) {
        if (this.T) {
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
        if (this.J || this.L != 0.0f) {
            if (this.U == null) {
                Paint paint = new Paint(1);
                this.U = paint;
                paint.setColor(p0c.u0(p0c.I5, this.G));
            }
            boolean z = this.V;
            float f4 = this.K;
            if (z) {
                f = f4 + 0.016f;
                this.K = f;
                if (f > 1.0f) {
                    this.K = 1.0f;
                    this.V = false;
                    f = 1.0f;
                }
            } else {
                f = f4 - 0.016f;
                this.K = f;
                if (f < 0.0f) {
                    this.K = 0.0f;
                    this.V = true;
                    f = 0.0f;
                }
            }
            int i = this.W;
            if (i > 0) {
                this.W = i - 15;
            } else {
                boolean z2 = this.J;
                float f5 = this.L;
                if (z2) {
                    if (f5 != 1.0f) {
                        float f6 = f5 + 0.10666667f;
                        this.L = f6;
                        if (f6 > 1.0f) {
                            this.L = 1.0f;
                        }
                    }
                } else if (f5 != 0.0f) {
                    float f7 = f5 - 0.10666667f;
                    this.L = f7;
                    if (f7 < 0.0f) {
                        this.L = 0.0f;
                    }
                }
            }
            this.U.setAlpha((int) (((f * 0.4f) + 0.6f) * this.L * 255.0f));
            int measuredHeight = getMeasuredHeight() >> 1;
            RectF rectF = bm.P;
            rectF.set((getMeasuredWidth() - bm.M(21.0f)) - bm.M(this.I), measuredHeight - bm.M(3.0f), getMeasuredWidth() - bm.M(21.0f), bm.M(3.0f) + measuredHeight);
            if (wi6.a0) {
                rectF.left = getMeasuredWidth() - rectF.left;
                rectF.right = getMeasuredWidth() - rectF.right;
            }
            canvas.drawRoundRect(rectF, bm.M(3.0f), bm.M(3.0f), this.U);
            invalidate();
        }
        float f8 = 1.0f - this.L;
        om omVar = this.M;
        if (omVar == null) {
            e = 1.0f;
        } else {
            e = 1.0f - omVar.e();
        }
        float f9 = f8 * e;
        if (isEnabled()) {
            f2 = 1.0f;
        } else {
            f2 = 0.5f;
        }
        this.c.setAlpha(f9 * f2);
        float f10 = 1.0f - this.L;
        om omVar2 = this.M;
        if (omVar2 == null) {
            e2 = 1.0f;
        } else {
            e2 = 1.0f - omVar2.e();
        }
        float f11 = f10 * e2;
        if (!isEnabled()) {
            f3 = 0.5f;
        }
        this.d.setAlpha(f11 * f3);
        super.dispatchDraw(canvas);
        om omVar3 = this.M;
        if (omVar3 != null) {
            omVar3.setBounds((getWidth() - this.M.s) - bm.M(18.0f), (getHeight() - this.M.s) / 2, getWidth() - bm.M(18.0f), (getHeight() + this.M.s) / 2);
            this.M.draw(canvas);
        }
    }

    public final void f(int i, int i2, int i3) {
        float f;
        boolean o;
        this.s = c(true);
        fd9 fd9Var = this.e;
        fd9Var.setVisibility(0);
        fd9Var.setPadding(bm.M(2.0f), bm.M(2.0f), bm.M(2.0f), bm.M(2.0f));
        if (wi6.a0) {
            f = 0.0f;
        } else {
            f = -3.0f;
        }
        fd9Var.setTranslationX(bm.M(f));
        fd9Var.setImageResource(i3);
        this.P = false;
        fd9Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        k0c k0cVar = this.G;
        if (k0cVar != null) {
            o = k0cVar.a();
        } else {
            o = p0c.I.o();
        }
        cd7 cd7Var = new cd7((byte) 1);
        cd7Var.b(i, i2);
        cd7Var.b = o;
        fd9Var.setBackground(cd7Var);
    }

    public final void g(int i, int i2) {
        k0c k0cVar = this.G;
        int u0 = p0c.u0(i2, k0cVar);
        xxa xxaVar = this.a;
        xxaVar.setTextColor(u0);
        xxaVar.setTag(Integer.valueOf(i2));
        this.O = true;
        if (i >= 0) {
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(p0c.u0(i, k0cVar), PorterDuff.Mode.SRC_IN);
            fd9 fd9Var = this.e;
            fd9Var.setColorFilter(porterDuffColorFilter);
            fd9Var.setTag(Integer.valueOf(i));
            this.P = true;
        }
        a();
    }

    public Switch getCheckBox() {
        return this.f;
    }

    public int getDefaultImageLeft() {
        if (this.T) {
            return 16;
        }
        return 21;
    }

    public fd9 getImageView() {
        return this.e;
    }

    public xxa getTextView() {
        return this.a;
    }

    public ImageView getValueImageView() {
        return this.h;
    }

    public jo getValueTextView() {
        return this.c;
    }

    public final void h(int i, boolean z, boolean z2) {
        float f;
        this.J = z;
        this.I = i;
        if (!z2) {
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            this.L = f;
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
        xxa xxaVar = this.a;
        if (i <= 0) {
            xxaVar.i(null);
            return;
        }
        xxaVar.i(new sc(i, this.G, getContext(), false));
        xxaVar.setDrawablePadding(bm.M(6.0f));
    }

    public final void k(CharSequence charSequence, boolean z) {
        this.y = getDefaultImageLeft();
        xxa xxaVar = this.a;
        xxaVar.l(charSequence, false);
        xxaVar.i(null);
        this.S = null;
        jo joVar = this.c;
        joVar.c(null, false, true);
        this.e.setVisibility(8);
        joVar.setVisibility(8);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        this.r = z;
        setWillNotDraw(!z);
        om omVar = this.M;
        if (omVar != null) {
            omVar.g(null, false);
        }
    }

    public final void l(CharSequence charSequence, boolean z, boolean z2) {
        this.y = getDefaultImageLeft();
        this.s = c(false);
        xxa xxaVar = this.a;
        xxaVar.l(charSequence, false);
        xxaVar.i(null);
        this.e.setVisibility(8);
        this.h.setVisibility(8);
        this.r = z2;
        Switch r6 = this.f;
        if (r6 != null) {
            r6.setVisibility(0);
            this.f.c(z, false);
        }
        setWillNotDraw(!this.r);
        om omVar = this.M;
        if (omVar != null) {
            omVar.g(null, false);
        }
    }

    public final void m(String str, boolean z, int i, int i2, boolean z2) {
        int i3;
        this.y = getDefaultImageLeft();
        this.s = c(false);
        xxa xxaVar = this.a;
        xxaVar.l(str, false);
        xxaVar.i(null);
        this.c.setVisibility(8);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        f(i2, i2, i);
        if (this.f == null) {
            Switch r11 = new Switch(getContext(), this.G);
            this.f = r11;
            int i4 = p0c.G6;
            int i5 = p0c.H6;
            int i6 = p0c.X5;
            r11.d(i4, i5, i6, i6);
            Switch r112 = this.f;
            if (wi6.a0) {
                i3 = 3;
            } else {
                i3 = 5;
            }
            addView(r112, o6f.d(37, 20.0f, i3 | 16, 22.0f, 0.0f, 22.0f, 0.0f));
        }
        Switch r113 = this.f;
        if (r113 != null) {
            r113.setVisibility(0);
            this.f.c(z, false);
        }
        this.r = z2;
        setWillNotDraw(!z2);
        om omVar = this.M;
        if (omVar != null) {
            omVar.g(null, false);
        }
    }

    public final void n(int i, String str, boolean z) {
        this.y = getDefaultImageLeft();
        this.s = c(false);
        xxa xxaVar = this.a;
        xxaVar.l(str, false);
        xxaVar.i(null);
        this.c.setVisibility(8);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        Switch r1 = this.f;
        if (r1 != null) {
            r1.setVisibility(0);
            this.f.c(z, false);
        }
        fd9 fd9Var = this.e;
        fd9Var.setVisibility(0);
        fd9Var.setPadding(0, bm.M(7.0f), 0, 0);
        fd9Var.setImageResource(i);
        this.r = false;
        setWillNotDraw(true);
        om omVar = this.M;
        if (omVar != null) {
            omVar.g(null, false);
        }
    }

    public final void o(int i, CharSequence charSequence, boolean z) {
        this.y = getDefaultImageLeft();
        this.s = c(false);
        xxa xxaVar = this.a;
        xxaVar.l(charSequence, false);
        xxaVar.i(null);
        this.S = null;
        jo joVar = this.c;
        joVar.c(null, false, true);
        fd9 fd9Var = this.e;
        fd9Var.setImageResource(i);
        fd9Var.setVisibility(0);
        joVar.setVisibility(8);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        fd9Var.setPadding(0, bm.M(7.0f), 0, 0);
        this.r = z;
        setWillNotDraw(!z);
        om omVar = this.M;
        if (omVar != null) {
            omVar.g(null, false);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.H = true;
        om omVar = this.M;
        if (omVar != null) {
            omVar.a();
        }
    }

    @Override
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.H = false;
        om omVar = this.M;
        if (omVar != null) {
            omVar.b();
        }
    }

    @Override
    public void onDraw(Canvas canvas) {
        Paint paint;
        int i;
        float f;
        if (this.r) {
            k0c k0cVar = this.G;
            if (k0cVar != null) {
                paint = k0cVar.c("paintDivider");
            } else {
                paint = null;
            }
            if (paint == null) {
                paint = p0c.h0;
            }
            Paint paint2 = paint;
            if (this.e.getVisibility() == 0) {
                if (this.E) {
                    i = 72;
                } else {
                    i = this.s;
                }
            } else {
                i = this.n;
            }
            int M = bm.M(i);
            if (wi6.a0) {
                f = 0.0f;
            } else {
                f = M;
            }
            float f2 = f;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (!wi6.a0) {
                M = 0;
            }
            canvas.drawLine(f2, measuredHeight, measuredWidth - M, getMeasuredHeight() - 1, paint2);
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        xxa xxaVar = this.a;
        CharSequence text = xxaVar.getText();
        boolean isEmpty = TextUtils.isEmpty(text);
        jo joVar = this.c;
        if (!isEmpty) {
            CharSequence text2 = joVar.getText();
            if (!TextUtils.isEmpty(text2)) {
                text = TextUtils.concat(text, ": ", text2);
            }
        }
        if (this.f != null) {
            accessibilityNodeInfo.setClassName("android.widget.Switch");
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(this.f.h);
            StringBuilder sb = new StringBuilder();
            sb.append(xxaVar.getText());
            if (!TextUtils.isEmpty(joVar.getText())) {
                sb.append('\n');
                sb.append(joVar.getText());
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
        xxa xxaVar = this.d;
        int textHeight = xxaVar.getTextHeight();
        jo joVar = this.c;
        int max = ((i8 - Math.max(textHeight, joVar.getTextHeight())) / 2) + 1;
        if (wi6.a0) {
            measuredWidth = bm.M(this.n - 6);
        } else {
            measuredWidth = (i9 - joVar.getMeasuredWidth()) - bm.M(this.n - 6);
        }
        if (this.F && !wi6.a0) {
            measuredWidth = (i9 - joVar.getMeasuredWidth()) - bm.M(this.n);
        }
        joVar.layout(measuredWidth, max, joVar.getMeasuredWidth() + measuredWidth, joVar.getMeasuredHeight() + max);
        if (wi6.a0) {
            measuredWidth2 = bm.M(this.n - 6);
        } else {
            measuredWidth2 = (i9 - xxaVar.getMeasuredWidth()) - bm.M(this.n - 6);
        }
        xxaVar.layout(measuredWidth2, max, xxaVar.getMeasuredWidth() + measuredWidth2, xxaVar.getMeasuredHeight() + max);
        boolean z2 = wi6.a0;
        fd9 fd9Var = this.e;
        xxa xxaVar2 = this.a;
        if (z2) {
            int measuredWidth5 = getMeasuredWidth() - xxaVar2.getMeasuredWidth();
            if (fd9Var.getVisibility() == 0) {
                i7 = this.s;
            } else {
                i7 = this.n;
            }
            M = measuredWidth5 - bm.M(i7);
        } else {
            if (fd9Var.getVisibility() == 0) {
                i5 = this.s;
            } else {
                i5 = this.n;
            }
            M = bm.M(i5);
        }
        xxa xxaVar3 = this.b;
        if (xxaVar3.getVisibility() == 0) {
            if (this.x > 50) {
                i6 = 4;
            } else {
                i6 = 2;
            }
            float f3 = i6;
            int M2 = bm.M(1.0f) + vu8.E(f3, (i8 - xxaVar2.getTextHeight()) - xxaVar3.getTextHeight(), 2);
            xxaVar2.layout(M, M2, xxaVar2.getMeasuredWidth() + M, xxaVar2.getMeasuredHeight() + M2);
            int M3 = bm.M(f3) + xxaVar2.getTextHeight() + M2;
            xxaVar3.layout(M, M3, xxaVar3.getMeasuredWidth() + M, xxaVar3.getMeasuredHeight() + M3);
        } else {
            int M4 = bm.M(1.0f) + ((i8 - xxaVar2.getTextHeight()) / 2);
            xxaVar2.layout(M, M4, xxaVar2.getMeasuredWidth() + M, xxaVar2.getMeasuredHeight() + M4);
        }
        if (fd9Var.getVisibility() == 0) {
            if (this.x > 50) {
                f2 = 0.0f;
            } else {
                f2 = 2.0f;
            }
            int M5 = bm.M(1.0f) + ((((i8 - fd9Var.getMeasuredHeight()) / 2) + bm.M(f2)) - fd9Var.getPaddingTop());
            if (!wi6.a0) {
                measuredWidth4 = bm.M(this.y);
            } else {
                measuredWidth4 = (i9 - fd9Var.getMeasuredWidth()) - bm.M(this.y);
            }
            fd9Var.layout(measuredWidth4, M5, fd9Var.getMeasuredWidth() + measuredWidth4, fd9Var.getMeasuredHeight() + M5);
        }
        ImageView imageView = this.h;
        if (imageView.getVisibility() == 0) {
            int M6 = bm.M(1.0f) + ((i8 - imageView.getMeasuredHeight()) / 2);
            if (this.w) {
                f = this.n - 6;
            } else {
                f = 23.0f;
            }
            int M7 = bm.M(f);
            if (!wi6.a0) {
                M7 = (i9 - imageView.getMeasuredWidth()) - M7;
            }
            imageView.layout(M7, M6, imageView.getMeasuredWidth() + M7, imageView.getMeasuredHeight() + M6);
        }
        Switch r9 = this.f;
        if (r9 != null && r9.getVisibility() == 0) {
            int measuredHeight = (i8 - this.f.getMeasuredHeight()) / 2;
            if (wi6.a0) {
                measuredWidth3 = bm.M(22.0f);
            } else {
                measuredWidth3 = (i9 - this.f.getMeasuredWidth()) - bm.M(22.0f);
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
        int M = bm.M(this.x);
        int i9 = this.N;
        jo joVar = this.c;
        if (i9 != 0 && i9 != size && (charSequence = this.S) != null) {
            joVar.c(TextUtils.ellipsize(charSequence, joVar.getPaint(), bm.q.x / 2.5f, TextUtils.TruncateAt.END), false, true);
        }
        this.N = size;
        boolean z = this.F;
        byte b = this.n;
        xxa xxaVar = this.b;
        xxa xxaVar2 = this.d;
        xxa xxaVar3 = this.a;
        if (z) {
            xxaVar3.measure(vu8.g(b + 71, size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), 1073741824));
            xxaVar.measure(vu8.g(this.n + 71, size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), 1073741824));
            int M2 = (size - bm.M(this.n + 103)) - xxaVar3.getTextWidth();
            if (wi6.a0) {
                i7 = Integer.MIN_VALUE;
            } else {
                i7 = 1073741824;
            }
            joVar.measure(View.MeasureSpec.makeMeasureSpec(M2, i7), View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), 1073741824));
            int M3 = (size - bm.M(this.n + 103)) - xxaVar3.getTextWidth();
            if (wi6.a0) {
                i8 = Integer.MIN_VALUE;
            } else {
                i8 = 1073741824;
            }
            xxaVar2.measure(View.MeasureSpec.makeMeasureSpec(M3, i8), View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), 1073741824));
        } else {
            int M4 = size - bm.M(b);
            if (wi6.a0) {
                i3 = Integer.MIN_VALUE;
            } else {
                i3 = 1073741824;
            }
            joVar.measure(View.MeasureSpec.makeMeasureSpec(M4, i3), View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), 1073741824));
            int M5 = size - bm.M(this.n);
            if (wi6.a0) {
                i4 = Integer.MIN_VALUE;
            } else {
                i4 = 1073741824;
            }
            xxaVar2.measure(View.MeasureSpec.makeMeasureSpec(M5, i4), View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), 1073741824));
            if (joVar.getVisibility() == 0) {
                i5 = joVar.d();
            } else {
                i5 = 0;
            }
            if (xxaVar2.getVisibility() == 0) {
                i6 = xxaVar2.getTextWidth();
            } else {
                i6 = 0;
            }
            int max = Math.max(i5, i6);
            xxaVar3.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, (size - bm.M(this.n + 71)) - max), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), 1073741824));
            xxaVar.measure(View.MeasureSpec.makeMeasureSpec((size - bm.M(this.n + 71)) - max, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), 1073741824));
        }
        fd9 fd9Var = this.e;
        if (fd9Var.getVisibility() == 0) {
            fd9Var.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(M, Integer.MIN_VALUE));
        }
        ImageView imageView = this.h;
        if (imageView.getVisibility() == 0) {
            imageView.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(M, Integer.MIN_VALUE));
        }
        Switch r0 = this.f;
        if (r0 != null) {
            r0.measure(View.MeasureSpec.makeMeasureSpec(bm.M(37.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), 1073741824));
        }
        setMeasuredDimension(size, M + (this.r ? 1 : 0));
    }

    public final void p(CharSequence charSequence, Drawable drawable, boolean z) {
        this.s = c(false);
        this.y = 18;
        xxa xxaVar = this.a;
        xxaVar.l(charSequence, false);
        xxaVar.i(null);
        this.S = null;
        jo joVar = this.c;
        joVar.c(null, false, true);
        fd9 fd9Var = this.e;
        fd9Var.setColorFilter((ColorFilter) null);
        if (drawable instanceof cd9) {
            fd9Var.setAnimation((cd9) drawable);
        } else {
            fd9Var.setImageDrawable(drawable);
        }
        fd9Var.setVisibility(0);
        joVar.setVisibility(8);
        this.h.setVisibility(8);
        fd9Var.setPadding(0, bm.M(6.0f), 0, 0);
        this.r = z;
        setWillNotDraw(!z);
        om omVar = this.M;
        if (omVar != null) {
            omVar.g(null, false);
        }
    }

    public final void q(CharSequence charSequence, CharSequence charSequence2, boolean z, boolean z2) {
        CharSequence ellipsize;
        this.y = getDefaultImageLeft();
        this.s = c(false);
        xxa xxaVar = this.a;
        xxaVar.l(charSequence, false);
        xxaVar.i(null);
        this.S = charSequence2;
        jo joVar = this.c;
        if (charSequence2 == null) {
            ellipsize = null;
        } else {
            ellipsize = TextUtils.ellipsize(charSequence2, joVar.getPaint(), bm.q.x / 2.5f, TextUtils.TruncateAt.END);
        }
        joVar.c(ellipsize, z, true);
        joVar.setVisibility(0);
        this.d.setVisibility(8);
        this.e.setVisibility(8);
        this.h.setVisibility(8);
        this.r = z2;
        setWillNotDraw(!z2);
        Switch r7 = this.f;
        if (r7 != null) {
            r7.setVisibility(8);
        }
        om omVar = this.M;
        if (omVar != null) {
            omVar.g(null, false);
        }
    }

    public final void r(String str, String str2, boolean z, int i, int i2, int i3, boolean z2) {
        this.y = getDefaultImageLeft();
        this.s = c(false);
        xxa xxaVar = this.a;
        xxaVar.l(str, false);
        xxaVar.i(null);
        this.S = str2;
        jo joVar = this.c;
        joVar.c(TextUtils.ellipsize(str2, joVar.getPaint(), bm.q.x / 2.5f, TextUtils.TruncateAt.END), z, true);
        joVar.setVisibility(0);
        this.d.setVisibility(8);
        f(i2, i3, i);
        this.h.setVisibility(8);
        this.r = z2;
        setWillNotDraw(!z2);
        Switch r7 = this.f;
        if (r7 != null) {
            r7.setVisibility(8);
        }
        om omVar = this.M;
        if (omVar != null) {
            omVar.g(null, false);
        }
    }

    public final void s(CharSequence charSequence, CharSequence charSequence2, int i, boolean z) {
        u(charSequence, charSequence2, false, i, z);
    }

    public void setChecked(boolean z) {
        this.f.c(z, true);
    }

    public void setCompactLayout(boolean z) {
        this.T = z;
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
        if (this.F != z) {
            this.F = z;
            requestLayout();
        }
    }

    public void setSubtitle(CharSequence charSequence) {
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        xxa xxaVar = this.b;
        if (!isEmpty) {
            xxaVar.setVisibility(0);
            xxaVar.l(charSequence, false);
            return;
        }
        xxaVar.setVisibility(8);
    }

    public void setTextColor(int i) {
        this.O = false;
        this.a.setTextColor(i);
    }

    public void setValueImageAlignedToValue(boolean z) {
        if (this.w != z) {
            this.w = z;
            requestLayout();
        }
    }

    public void setValueSticker(String str) {
        if (this.M == null) {
            om omVar = new om(bm.M(30.0f), this);
            this.M = omVar;
            if (this.H) {
                omVar.a();
            }
        }
        ImageReceiver imageReceiver = new ImageReceiver(this);
        if (isAttachedToWindow()) {
            imageReceiver.H();
        }
        addOnAttachStateChangeListener(new sr8(imageReceiver, (byte) 1));
        imageReceiver.c0(str, "30_30", null, null, 0L);
        this.M.g(new hn5(imageReceiver, (byte) 8), true);
        invalidate();
    }

    public final void t(CharSequence charSequence, CharSequence charSequence2, Drawable drawable, boolean z) {
        this.s = c(false);
        this.y = 18;
        xxa xxaVar = this.a;
        xxaVar.l(charSequence, false);
        xxaVar.i(null);
        this.S = charSequence2;
        jo joVar = this.c;
        joVar.c(charSequence2, false, true);
        fd9 fd9Var = this.e;
        fd9Var.setColorFilter((ColorFilter) null);
        if (drawable instanceof cd9) {
            fd9Var.setAnimation((cd9) drawable);
        } else {
            fd9Var.setImageDrawable(drawable);
        }
        fd9Var.setVisibility(0);
        joVar.setVisibility(0);
        this.h.setVisibility(8);
        fd9Var.setPadding(0, bm.M(6.0f), 0, 0);
        this.r = z;
        setWillNotDraw(!z);
        om omVar = this.M;
        if (omVar != null) {
            omVar.g(null, false);
        }
    }

    public final void u(CharSequence charSequence, CharSequence charSequence2, boolean z, int i, boolean z2) {
        this.y = getDefaultImageLeft();
        this.s = c(false);
        xxa xxaVar = this.a;
        xxaVar.l(charSequence, false);
        xxaVar.i(null);
        fd9 fd9Var = this.e;
        fd9Var.setVisibility(0);
        jo joVar = this.c;
        if (charSequence2 != null) {
            float h = in5.h(charSequence, xxaVar.getTextPaint());
            this.S = charSequence2;
            joVar.c(TextUtils.ellipsize(charSequence2, joVar.getPaint(), (int) Math.max(1.0f, bm.q.x - ((h + bm.M(this.s)) + bm.M(16.0f))), TextUtils.TruncateAt.END), z, true);
        } else {
            joVar.c("", z, true);
        }
        joVar.setVisibility(0);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        fd9Var.setTranslationX(0.0f);
        fd9Var.setTranslationY(0.0f);
        fd9Var.setPadding(0, bm.M(7.0f), 0, 0);
        fd9Var.setImageResource(i);
        this.r = z2;
        setWillNotDraw(!z2);
        Switch r9 = this.f;
        if (r9 != null) {
            r9.setVisibility(8);
        }
        om omVar = this.M;
        if (omVar != null) {
            omVar.g(null, false);
        }
    }

    @Override
    public final void updateColors() {
        k0c k0cVar = this.G;
        if (!this.O && !this.P) {
            try {
                int u0 = p0c.u0(p0c.s6, k0cVar);
                int u02 = p0c.u0(p0c.C6, k0cVar);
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
                zf4.g(e3, true);
                return;
            }
        }
        try {
            a();
        } catch (Exception e4) {
            zf4.g(e4, true);
        }
    }

    public final void v(CharSequence charSequence, Drawable drawable, boolean z) {
        this.y = getDefaultImageLeft();
        this.s = c(false);
        xxa xxaVar = this.a;
        xxaVar.l(charSequence, false);
        xxaVar.i(null);
        this.S = null;
        jo joVar = this.c;
        joVar.c(null, false, true);
        ImageView imageView = this.h;
        imageView.setVisibility(0);
        imageView.setImageDrawable(drawable);
        joVar.setVisibility(8);
        this.d.setVisibility(8);
        fd9 fd9Var = this.e;
        fd9Var.setVisibility(8);
        fd9Var.setPadding(0, bm.M(7.0f), 0, 0);
        this.r = z;
        setWillNotDraw(!z);
        Switch r7 = this.f;
        if (r7 != null) {
            r7.setVisibility(8);
        }
        om omVar = this.M;
        if (omVar != null) {
            omVar.g(null, false);
        }
    }

    public final void w(CharSequence charSequence, boolean z) {
        CharSequence ellipsize;
        jo joVar = this.c;
        if (charSequence == null) {
            ellipsize = "";
        } else {
            this.S = charSequence;
            ellipsize = TextUtils.ellipsize(charSequence, joVar.getPaint(), bm.q.x / 2.5f, TextUtils.TruncateAt.END);
        }
        joVar.c(ellipsize, z, true);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public int e(int i) {
        return i;
    }

    public void setValueSticker(TLRPC.Document document) {
        if (this.M == null) {
            om omVar = new om(bm.M(30.0f), this);
            this.M = omVar;
            if (this.H) {
                omVar.a();
            }
        }
        this.M.h(document, 1, true);
        invalidate();
    }

    public gxb(Context context, k0c k0cVar) {
        this(20, k0cVar, context, false, false);
    }

    public gxb(int i, Context context, boolean z) {
        this(i, null, context, z, false);
    }

    public gxb(Context context) {
        this(20, null, context, false, false);
    }
}
