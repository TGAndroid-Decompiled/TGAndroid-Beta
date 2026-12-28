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
public class tfe extends FrameLayout implements tie {
    public static final int d0 = 0;
    public boolean H;
    public boolean I;
    public final wie J;
    public boolean K;
    public byte L;
    public boolean M;
    public float N;
    public float O;
    public an P;
    public int Q;
    public boolean R;
    public boolean S;
    public int T;
    public PorterDuffColorFilter U;
    public CharSequence V;
    public boolean W;
    public final hua a;
    public Paint a0;
    public final hua b;
    public boolean b0;
    public final vo c;
    public int c0;
    public final hua d;
    public final sa9 e;
    public Switch f;
    public final ImageView h;
    public byte n;
    public boolean r;
    public int s;
    public boolean w;
    public byte x;
    public int y;

    public tfe(int i, wie wieVar, Context context, boolean z, boolean z2) {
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
        this.J = wieVar;
        this.n = i;
        hua huaVar = new hua(context);
        this.a = huaVar;
        if (z) {
            i2 = aje.d5;
        } else {
            i2 = aje.A6;
        }
        cke.W(huaVar, i2, wieVar);
        huaVar.setTextSize(16);
        if (ki6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        huaVar.setGravity(i3);
        huaVar.setImportantForAccessibility(2);
        addView(huaVar, nqh.c(-1.0f, -2));
        hua huaVar2 = new hua(context);
        this.b = huaVar2;
        if (z) {
            i4 = aje.j5;
        } else {
            i4 = aje.s6;
        }
        cke.W(huaVar2, i4, wieVar);
        huaVar2.setTextSize(13);
        if (ki6.a0) {
            i5 = 5;
        } else {
            i5 = 3;
        }
        huaVar2.setGravity(i5);
        huaVar2.setImportantForAccessibility(2);
        addView(huaVar2, nqh.c(-1.0f, -2));
        vo voVar = new vo(context, false, true, true);
        this.c = voVar;
        if (z) {
            i6 = aje.h5;
        } else {
            i6 = aje.C6;
        }
        cke.U(voVar, i6, wieVar);
        voVar.setPadding(0, nm.M(18.0f), 0, nm.M(18.0f));
        voVar.setTextSize(nm.M(16.0f));
        if (ki6.a0) {
            i7 = 3;
        } else {
            i7 = 5;
        }
        voVar.setGravity(i7);
        voVar.setImportantForAccessibility(2);
        voVar.setTranslationY(nm.M(-2.0f));
        addView(voVar);
        hua huaVar3 = new hua(context);
        this.d = huaVar3;
        Boolean bool = Boolean.FALSE;
        if (!huaVar3.T) {
            huaVar3.s0 = true;
            huaVar3.u0 = bool;
            huaVar3.m();
            huaVar3.b();
        }
        huaVar3.v0 = 18;
        huaVar3.m();
        if (z) {
            i8 = aje.h5;
        } else {
            i8 = aje.C6;
        }
        cke.W(huaVar3, i8, wieVar);
        if (ki6.a0) {
            i9 = 3;
        } else {
            i9 = 5;
        }
        huaVar3.setGravity(i9);
        huaVar3.setTextSize(16);
        huaVar3.setImportantForAccessibility(2);
        huaVar3.setVisibility(8);
        addView(huaVar3);
        ?? imageView = new ImageView(context);
        this.e = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        if (z) {
            i10 = aje.D5;
        } else {
            i10 = aje.g6;
        }
        cke.s(imageView, i10, wieVar, PorterDuff.Mode.SRC_IN);
        addView(imageView);
        ImageView imageView2 = new ImageView(context);
        this.h = imageView2;
        imageView2.setScaleType(scaleType);
        addView(imageView2);
        if (z2) {
            Switch r3 = new Switch(context, wieVar);
            this.f = r3;
            int i11 = aje.G6;
            int i12 = aje.H6;
            int i13 = aje.X5;
            r3.d(i11, i12, i13, i13);
            addView(this.f, nqh.d(37, 20.0f, (ki6.a0 ? 3 : 5) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
        }
        setFocusable(true);
    }

    public static SpannableStringBuilder b(String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        spannableStringBuilder.append((CharSequence) "  d");
        fk4 fk4Var = new fk4();
        fk4Var.f = aje.v0(null, aje.uk, false);
        fk4Var.n = false;
        spannableStringBuilder.setSpan(fk4Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
        return spannableStringBuilder;
    }

    public final void a() {
        int i;
        hua huaVar = this.a;
        if (huaVar.getTag() instanceof Integer) {
            i = ((Integer) huaVar.getTag()).intValue();
        } else {
            i = aje.A6;
        }
        wie wieVar = this.J;
        int u0 = aje.u0(i, wieVar);
        if (i != aje.d5 && i != aje.A6) {
            u0 = e(u0);
        }
        if (this.R) {
            huaVar.setTextColor(u0);
        }
        if (this.S) {
            sa9 sa9Var = this.e;
            if (sa9Var.getTag() instanceof Integer) {
                int intValue = ((Integer) sa9Var.getTag()).intValue();
                int u02 = aje.u0(intValue, wieVar);
                if (intValue != aje.D5 && intValue != aje.g6) {
                    u02 = e(u02);
                }
                if (u02 != this.T || sa9Var.getColorFilter() != this.U) {
                    this.T = u02;
                    PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(u02, PorterDuff.Mode.SRC_IN);
                    this.U = porterDuffColorFilter;
                    sa9Var.setColorFilter(porterDuffColorFilter);
                }
            }
        }
        this.b.setTextColor(e(aje.u0(aje.s6, wieVar)));
        int i2 = aje.C6;
        this.c.setTextColor(e(aje.u0(i2, wieVar)));
        this.d.setTextColor(e(aje.u0(i2, wieVar)));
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
                paint.setColor(aje.u0(aje.I5, this.J));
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
            RectF rectF = nm.P;
            rectF.set((getMeasuredWidth() - nm.M(21.0f)) - nm.M(this.L), measuredHeight - nm.M(3.0f), getMeasuredWidth() - nm.M(21.0f), nm.M(3.0f) + measuredHeight);
            if (ki6.a0) {
                rectF.left = getMeasuredWidth() - rectF.left;
                rectF.right = getMeasuredWidth() - rectF.right;
            }
            canvas.drawRoundRect(rectF, nm.M(3.0f), nm.M(3.0f), this.a0);
            invalidate();
        }
        float f8 = 1.0f - this.O;
        an anVar = this.P;
        if (anVar == null) {
            e = 1.0f;
        } else {
            e = 1.0f - anVar.e();
        }
        float f9 = f8 * e;
        if (isEnabled()) {
            f2 = 1.0f;
        } else {
            f2 = 0.5f;
        }
        this.c.setAlpha(f9 * f2);
        float f10 = 1.0f - this.O;
        an anVar2 = this.P;
        if (anVar2 == null) {
            e2 = 1.0f;
        } else {
            e2 = 1.0f - anVar2.e();
        }
        float f11 = f10 * e2;
        if (!isEnabled()) {
            f3 = 0.5f;
        }
        this.d.setAlpha(f11 * f3);
        super.dispatchDraw(canvas);
        an anVar3 = this.P;
        if (anVar3 != null) {
            anVar3.setBounds((getWidth() - this.P.s) - nm.M(18.0f), (getHeight() - this.P.s) / 2, getWidth() - nm.M(18.0f), (getHeight() + this.P.s) / 2);
            this.P.draw(canvas);
        }
    }

    public final void f(int i, int i2, int i3) {
        float f;
        boolean o;
        this.s = c(true);
        sa9 sa9Var = this.e;
        sa9Var.setVisibility(0);
        sa9Var.setPadding(nm.M(2.0f), nm.M(2.0f), nm.M(2.0f), nm.M(2.0f));
        if (ki6.a0) {
            f = 0.0f;
        } else {
            f = -3.0f;
        }
        sa9Var.setTranslationX(nm.M(f));
        sa9Var.setImageResource(i3);
        this.S = false;
        sa9Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        wie wieVar = this.J;
        if (wieVar != null) {
            o = wieVar.a();
        } else {
            o = aje.I.o();
        }
        rb7 rb7Var = new rb7((byte) 1);
        rb7Var.b(i, i2);
        rb7Var.b = o;
        sa9Var.setBackground(rb7Var);
    }

    public final void g(int i, int i2) {
        wie wieVar = this.J;
        int u0 = aje.u0(i2, wieVar);
        hua huaVar = this.a;
        huaVar.setTextColor(u0);
        huaVar.setTag(Integer.valueOf(i2));
        this.R = true;
        if (i >= 0) {
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(aje.u0(i, wieVar), PorterDuff.Mode.SRC_IN);
            sa9 sa9Var = this.e;
            sa9Var.setColorFilter(porterDuffColorFilter);
            sa9Var.setTag(Integer.valueOf(i));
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

    public sa9 getImageView() {
        return this.e;
    }

    public hua getTextView() {
        return this.a;
    }

    public ImageView getValueImageView() {
        return this.h;
    }

    public vo getValueTextView() {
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
        hua huaVar = this.a;
        if (i <= 0) {
            huaVar.i(null);
            return;
        }
        huaVar.i(new qd(i, this.J, getContext(), false));
        huaVar.setDrawablePadding(nm.M(6.0f));
    }

    public final void k(CharSequence charSequence, boolean z) {
        this.y = getDefaultImageLeft();
        hua huaVar = this.a;
        huaVar.l(charSequence, false);
        huaVar.i(null);
        this.V = null;
        vo voVar = this.c;
        voVar.c(null, false, true);
        this.e.setVisibility(8);
        voVar.setVisibility(8);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        this.r = z;
        setWillNotDraw(!z);
        an anVar = this.P;
        if (anVar != null) {
            anVar.g(null, false);
        }
    }

    public final void l(CharSequence charSequence, boolean z, boolean z2) {
        this.y = getDefaultImageLeft();
        this.s = c(false);
        hua huaVar = this.a;
        huaVar.l(charSequence, false);
        huaVar.i(null);
        this.e.setVisibility(8);
        this.h.setVisibility(8);
        this.r = z2;
        Switch r6 = this.f;
        if (r6 != null) {
            r6.setVisibility(0);
            this.f.c(z, false);
        }
        setWillNotDraw(!this.r);
        an anVar = this.P;
        if (anVar != null) {
            anVar.g(null, false);
        }
    }

    public final void m(String str, boolean z, int i, int i2, boolean z2) {
        int i3;
        this.y = getDefaultImageLeft();
        this.s = c(false);
        hua huaVar = this.a;
        huaVar.l(str, false);
        huaVar.i(null);
        this.c.setVisibility(8);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        f(i2, i2, i);
        if (this.f == null) {
            Switch r11 = new Switch(getContext(), this.J);
            this.f = r11;
            int i4 = aje.G6;
            int i5 = aje.H6;
            int i6 = aje.X5;
            r11.d(i4, i5, i6, i6);
            Switch r112 = this.f;
            if (ki6.a0) {
                i3 = 3;
            } else {
                i3 = 5;
            }
            addView(r112, nqh.d(37, 20.0f, i3 | 16, 22.0f, 0.0f, 22.0f, 0.0f));
        }
        Switch r113 = this.f;
        if (r113 != null) {
            r113.setVisibility(0);
            this.f.c(z, false);
        }
        this.r = z2;
        setWillNotDraw(!z2);
        an anVar = this.P;
        if (anVar != null) {
            anVar.g(null, false);
        }
    }

    public final void n(int i, String str, boolean z) {
        this.y = getDefaultImageLeft();
        this.s = c(false);
        hua huaVar = this.a;
        huaVar.l(str, false);
        huaVar.i(null);
        this.c.setVisibility(8);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        Switch r1 = this.f;
        if (r1 != null) {
            r1.setVisibility(0);
            this.f.c(z, false);
        }
        sa9 sa9Var = this.e;
        sa9Var.setVisibility(0);
        sa9Var.setPadding(0, nm.M(7.0f), 0, 0);
        sa9Var.setImageResource(i);
        this.r = false;
        setWillNotDraw(true);
        an anVar = this.P;
        if (anVar != null) {
            anVar.g(null, false);
        }
    }

    public final void o(int i, CharSequence charSequence, boolean z) {
        this.y = getDefaultImageLeft();
        this.s = c(false);
        hua huaVar = this.a;
        huaVar.l(charSequence, false);
        huaVar.i(null);
        this.V = null;
        vo voVar = this.c;
        voVar.c(null, false, true);
        sa9 sa9Var = this.e;
        sa9Var.setImageResource(i);
        sa9Var.setVisibility(0);
        voVar.setVisibility(8);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        sa9Var.setPadding(0, nm.M(7.0f), 0, 0);
        this.r = z;
        setWillNotDraw(!z);
        an anVar = this.P;
        if (anVar != null) {
            anVar.g(null, false);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.K = true;
        an anVar = this.P;
        if (anVar != null) {
            anVar.a();
        }
    }

    @Override
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.K = false;
        an anVar = this.P;
        if (anVar != null) {
            anVar.b();
        }
    }

    @Override
    public void onDraw(Canvas canvas) {
        Paint paint;
        int i;
        float f;
        if (this.r) {
            wie wieVar = this.J;
            if (wieVar != null) {
                paint = wieVar.c("paintDivider");
            } else {
                paint = null;
            }
            if (paint == null) {
                paint = aje.h0;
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
            int M = nm.M(i);
            if (ki6.a0) {
                f = 0.0f;
            } else {
                f = M;
            }
            float f2 = f;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (!ki6.a0) {
                M = 0;
            }
            canvas.drawLine(f2, measuredHeight, measuredWidth - M, getMeasuredHeight() - 1, paint2);
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        hua huaVar = this.a;
        CharSequence text = huaVar.getText();
        boolean isEmpty = TextUtils.isEmpty(text);
        vo voVar = this.c;
        if (!isEmpty) {
            CharSequence text2 = voVar.getText();
            if (!TextUtils.isEmpty(text2)) {
                text = TextUtils.concat(text, ": ", text2);
            }
        }
        if (this.f != null) {
            accessibilityNodeInfo.setClassName("android.widget.Switch");
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(this.f.h);
            StringBuilder sb = new StringBuilder();
            sb.append(huaVar.getText());
            if (!TextUtils.isEmpty(voVar.getText())) {
                sb.append('\n');
                sb.append(voVar.getText());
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
        hua huaVar = this.d;
        int textHeight = huaVar.getTextHeight();
        vo voVar = this.c;
        int max = ((i8 - Math.max(textHeight, voVar.getTextHeight())) / 2) + 1;
        if (ki6.a0) {
            measuredWidth = nm.M(this.n - 6);
        } else {
            measuredWidth = (i9 - voVar.getMeasuredWidth()) - nm.M(this.n - 6);
        }
        if (this.I && !ki6.a0) {
            measuredWidth = (i9 - voVar.getMeasuredWidth()) - nm.M(this.n);
        }
        voVar.layout(measuredWidth, max, voVar.getMeasuredWidth() + measuredWidth, voVar.getMeasuredHeight() + max);
        if (ki6.a0) {
            measuredWidth2 = nm.M(this.n - 6);
        } else {
            measuredWidth2 = (i9 - huaVar.getMeasuredWidth()) - nm.M(this.n - 6);
        }
        huaVar.layout(measuredWidth2, max, huaVar.getMeasuredWidth() + measuredWidth2, huaVar.getMeasuredHeight() + max);
        boolean z2 = ki6.a0;
        sa9 sa9Var = this.e;
        hua huaVar2 = this.a;
        if (z2) {
            int measuredWidth5 = getMeasuredWidth() - huaVar2.getMeasuredWidth();
            if (sa9Var.getVisibility() == 0) {
                i7 = this.s;
            } else {
                i7 = this.n;
            }
            M = measuredWidth5 - nm.M(i7);
        } else {
            if (sa9Var.getVisibility() == 0) {
                i5 = this.s;
            } else {
                i5 = this.n;
            }
            M = nm.M(i5);
        }
        hua huaVar3 = this.b;
        if (huaVar3.getVisibility() == 0) {
            if (this.x > 50) {
                i6 = 4;
            } else {
                i6 = 2;
            }
            float f3 = i6;
            int M2 = nm.M(1.0f) + vs8.E(f3, (i8 - huaVar2.getTextHeight()) - huaVar3.getTextHeight(), 2);
            huaVar2.layout(M, M2, huaVar2.getMeasuredWidth() + M, huaVar2.getMeasuredHeight() + M2);
            int M3 = nm.M(f3) + huaVar2.getTextHeight() + M2;
            huaVar3.layout(M, M3, huaVar3.getMeasuredWidth() + M, huaVar3.getMeasuredHeight() + M3);
        } else {
            int M4 = nm.M(1.0f) + ((i8 - huaVar2.getTextHeight()) / 2);
            huaVar2.layout(M, M4, huaVar2.getMeasuredWidth() + M, huaVar2.getMeasuredHeight() + M4);
        }
        if (sa9Var.getVisibility() == 0) {
            if (this.x > 50) {
                f2 = 0.0f;
            } else {
                f2 = 2.0f;
            }
            int M5 = nm.M(1.0f) + ((((i8 - sa9Var.getMeasuredHeight()) / 2) + nm.M(f2)) - sa9Var.getPaddingTop());
            if (!ki6.a0) {
                measuredWidth4 = nm.M(this.y);
            } else {
                measuredWidth4 = (i9 - sa9Var.getMeasuredWidth()) - nm.M(this.y);
            }
            sa9Var.layout(measuredWidth4, M5, sa9Var.getMeasuredWidth() + measuredWidth4, sa9Var.getMeasuredHeight() + M5);
        }
        ImageView imageView = this.h;
        if (imageView.getVisibility() == 0) {
            int M6 = nm.M(1.0f) + ((i8 - imageView.getMeasuredHeight()) / 2);
            if (this.w) {
                f = this.n - 6;
            } else {
                f = 23.0f;
            }
            int M7 = nm.M(f);
            if (!ki6.a0) {
                M7 = (i9 - imageView.getMeasuredWidth()) - M7;
            }
            imageView.layout(M7, M6, imageView.getMeasuredWidth() + M7, imageView.getMeasuredHeight() + M6);
        }
        Switch r9 = this.f;
        if (r9 != null && r9.getVisibility() == 0) {
            int measuredHeight = (i8 - this.f.getMeasuredHeight()) / 2;
            if (ki6.a0) {
                measuredWidth3 = nm.M(22.0f);
            } else {
                measuredWidth3 = (i9 - this.f.getMeasuredWidth()) - nm.M(22.0f);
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
        int M = nm.M(this.x);
        int i9 = this.Q;
        vo voVar = this.c;
        if (i9 != 0 && i9 != size && (charSequence = this.V) != null) {
            voVar.c(TextUtils.ellipsize(charSequence, voVar.getPaint(), nm.q.x / 2.5f, TextUtils.TruncateAt.END), false, true);
        }
        this.Q = size;
        boolean z = this.I;
        byte b = this.n;
        hua huaVar = this.b;
        hua huaVar2 = this.d;
        hua huaVar3 = this.a;
        if (z) {
            huaVar3.measure(vs8.g(b + 71, size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(nm.M(20.0f), 1073741824));
            huaVar.measure(vs8.g(this.n + 71, size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(nm.M(20.0f), 1073741824));
            int M2 = (size - nm.M(this.n + 103)) - huaVar3.getTextWidth();
            if (ki6.a0) {
                i7 = Integer.MIN_VALUE;
            } else {
                i7 = 1073741824;
            }
            voVar.measure(View.MeasureSpec.makeMeasureSpec(M2, i7), View.MeasureSpec.makeMeasureSpec(nm.M(20.0f), 1073741824));
            int M3 = (size - nm.M(this.n + 103)) - huaVar3.getTextWidth();
            if (ki6.a0) {
                i8 = Integer.MIN_VALUE;
            } else {
                i8 = 1073741824;
            }
            huaVar2.measure(View.MeasureSpec.makeMeasureSpec(M3, i8), View.MeasureSpec.makeMeasureSpec(nm.M(20.0f), 1073741824));
        } else {
            int M4 = size - nm.M(b);
            if (ki6.a0) {
                i3 = Integer.MIN_VALUE;
            } else {
                i3 = 1073741824;
            }
            voVar.measure(View.MeasureSpec.makeMeasureSpec(M4, i3), View.MeasureSpec.makeMeasureSpec(nm.M(20.0f), 1073741824));
            int M5 = size - nm.M(this.n);
            if (ki6.a0) {
                i4 = Integer.MIN_VALUE;
            } else {
                i4 = 1073741824;
            }
            huaVar2.measure(View.MeasureSpec.makeMeasureSpec(M5, i4), View.MeasureSpec.makeMeasureSpec(nm.M(20.0f), 1073741824));
            if (voVar.getVisibility() == 0) {
                i5 = voVar.d();
            } else {
                i5 = 0;
            }
            if (huaVar2.getVisibility() == 0) {
                i6 = huaVar2.getTextWidth();
            } else {
                i6 = 0;
            }
            int max = Math.max(i5, i6);
            huaVar3.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, (size - nm.M(this.n + 71)) - max), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(nm.M(20.0f), 1073741824));
            huaVar.measure(View.MeasureSpec.makeMeasureSpec((size - nm.M(this.n + 71)) - max, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(nm.M(20.0f), 1073741824));
        }
        sa9 sa9Var = this.e;
        if (sa9Var.getVisibility() == 0) {
            sa9Var.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(M, Integer.MIN_VALUE));
        }
        ImageView imageView = this.h;
        if (imageView.getVisibility() == 0) {
            imageView.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(M, Integer.MIN_VALUE));
        }
        Switch r0 = this.f;
        if (r0 != null) {
            r0.measure(View.MeasureSpec.makeMeasureSpec(nm.M(37.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(20.0f), 1073741824));
        }
        setMeasuredDimension(size, M + (this.r ? 1 : 0));
    }

    public final void p(CharSequence charSequence, Drawable drawable, boolean z) {
        this.s = c(false);
        this.y = 18;
        hua huaVar = this.a;
        huaVar.l(charSequence, false);
        huaVar.i(null);
        this.V = null;
        vo voVar = this.c;
        voVar.c(null, false, true);
        sa9 sa9Var = this.e;
        sa9Var.setColorFilter((ColorFilter) null);
        if (drawable instanceof pa9) {
            sa9Var.setAnimation((pa9) drawable);
        } else {
            sa9Var.setImageDrawable(drawable);
        }
        sa9Var.setVisibility(0);
        voVar.setVisibility(8);
        this.h.setVisibility(8);
        sa9Var.setPadding(0, nm.M(6.0f), 0, 0);
        this.r = z;
        setWillNotDraw(!z);
        an anVar = this.P;
        if (anVar != null) {
            anVar.g(null, false);
        }
    }

    public final void q(CharSequence charSequence, CharSequence charSequence2, boolean z, boolean z2) {
        CharSequence ellipsize;
        this.y = getDefaultImageLeft();
        this.s = c(false);
        hua huaVar = this.a;
        huaVar.l(charSequence, false);
        huaVar.i(null);
        this.V = charSequence2;
        vo voVar = this.c;
        if (charSequence2 == null) {
            ellipsize = null;
        } else {
            ellipsize = TextUtils.ellipsize(charSequence2, voVar.getPaint(), nm.q.x / 2.5f, TextUtils.TruncateAt.END);
        }
        voVar.c(ellipsize, z, true);
        voVar.setVisibility(0);
        this.d.setVisibility(8);
        this.e.setVisibility(8);
        this.h.setVisibility(8);
        this.r = z2;
        setWillNotDraw(!z2);
        Switch r7 = this.f;
        if (r7 != null) {
            r7.setVisibility(8);
        }
        an anVar = this.P;
        if (anVar != null) {
            anVar.g(null, false);
        }
    }

    public final void r(String str, String str2, boolean z, int i, int i2, int i3, boolean z2) {
        this.y = getDefaultImageLeft();
        this.s = c(false);
        hua huaVar = this.a;
        huaVar.l(str, false);
        huaVar.i(null);
        this.V = str2;
        vo voVar = this.c;
        voVar.c(TextUtils.ellipsize(str2, voVar.getPaint(), nm.q.x / 2.5f, TextUtils.TruncateAt.END), z, true);
        voVar.setVisibility(0);
        this.d.setVisibility(8);
        f(i2, i3, i);
        this.h.setVisibility(8);
        this.r = z2;
        setWillNotDraw(!z2);
        Switch r7 = this.f;
        if (r7 != null) {
            r7.setVisibility(8);
        }
        an anVar = this.P;
        if (anVar != null) {
            anVar.g(null, false);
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
        hua huaVar = this.b;
        if (!isEmpty) {
            huaVar.setVisibility(0);
            huaVar.l(charSequence, false);
            return;
        }
        huaVar.setVisibility(8);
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
            an anVar = new an(nm.M(30.0f), this);
            this.P = anVar;
            if (this.K) {
                anVar.a();
            }
        }
        ImageReceiver imageReceiver = new ImageReceiver(this);
        if (isAttachedToWindow()) {
            imageReceiver.H();
        }
        addOnAttachStateChangeListener(new rp8(imageReceiver, (byte) 1));
        imageReceiver.c0(str, "30_30", null, null, 0L);
        this.P.g(new xm5(imageReceiver, (byte) 8), true);
        invalidate();
    }

    public final void t(CharSequence charSequence, CharSequence charSequence2, Drawable drawable, boolean z) {
        this.s = c(false);
        this.y = 18;
        hua huaVar = this.a;
        huaVar.l(charSequence, false);
        huaVar.i(null);
        this.V = charSequence2;
        vo voVar = this.c;
        voVar.c(charSequence2, false, true);
        sa9 sa9Var = this.e;
        sa9Var.setColorFilter((ColorFilter) null);
        if (drawable instanceof pa9) {
            sa9Var.setAnimation((pa9) drawable);
        } else {
            sa9Var.setImageDrawable(drawable);
        }
        sa9Var.setVisibility(0);
        voVar.setVisibility(0);
        this.h.setVisibility(8);
        sa9Var.setPadding(0, nm.M(6.0f), 0, 0);
        this.r = z;
        setWillNotDraw(!z);
        an anVar = this.P;
        if (anVar != null) {
            anVar.g(null, false);
        }
    }

    public final void u(CharSequence charSequence, CharSequence charSequence2, boolean z, int i, boolean z2) {
        this.y = getDefaultImageLeft();
        this.s = c(false);
        hua huaVar = this.a;
        huaVar.l(charSequence, false);
        huaVar.i(null);
        sa9 sa9Var = this.e;
        sa9Var.setVisibility(0);
        vo voVar = this.c;
        if (charSequence2 != null) {
            float h = ym5.h(charSequence, huaVar.getTextPaint());
            this.V = charSequence2;
            voVar.c(TextUtils.ellipsize(charSequence2, voVar.getPaint(), (int) Math.max(1.0f, nm.q.x - ((h + nm.M(this.s)) + nm.M(16.0f))), TextUtils.TruncateAt.END), z, true);
        } else {
            voVar.c("", z, true);
        }
        voVar.setVisibility(0);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        sa9Var.setTranslationX(0.0f);
        sa9Var.setTranslationY(0.0f);
        sa9Var.setPadding(0, nm.M(7.0f), 0, 0);
        sa9Var.setImageResource(i);
        this.r = z2;
        setWillNotDraw(!z2);
        Switch r9 = this.f;
        if (r9 != null) {
            r9.setVisibility(8);
        }
        an anVar = this.P;
        if (anVar != null) {
            anVar.g(null, false);
        }
    }

    @Override
    public final void updateColors() {
        wie wieVar = this.J;
        if (!this.R && !this.S) {
            try {
                int u0 = aje.u0(aje.s6, wieVar);
                int u02 = aje.u0(aje.C6, wieVar);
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
                tg4.g(e3, true);
                return;
            }
        }
        try {
            a();
        } catch (Exception e4) {
            tg4.g(e4, true);
        }
    }

    public final void v(CharSequence charSequence, Drawable drawable, boolean z) {
        this.y = getDefaultImageLeft();
        this.s = c(false);
        hua huaVar = this.a;
        huaVar.l(charSequence, false);
        huaVar.i(null);
        this.V = null;
        vo voVar = this.c;
        voVar.c(null, false, true);
        ImageView imageView = this.h;
        imageView.setVisibility(0);
        imageView.setImageDrawable(drawable);
        voVar.setVisibility(8);
        this.d.setVisibility(8);
        sa9 sa9Var = this.e;
        sa9Var.setVisibility(8);
        sa9Var.setPadding(0, nm.M(7.0f), 0, 0);
        this.r = z;
        setWillNotDraw(!z);
        Switch r7 = this.f;
        if (r7 != null) {
            r7.setVisibility(8);
        }
        an anVar = this.P;
        if (anVar != null) {
            anVar.g(null, false);
        }
    }

    public final void w(CharSequence charSequence, boolean z) {
        CharSequence ellipsize;
        vo voVar = this.c;
        if (charSequence == null) {
            ellipsize = "";
        } else {
            this.V = charSequence;
            ellipsize = TextUtils.ellipsize(charSequence, voVar.getPaint(), nm.q.x / 2.5f, TextUtils.TruncateAt.END);
        }
        voVar.c(ellipsize, z, true);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public int e(int i) {
        return i;
    }

    public void setValueSticker(TLRPC.Document document) {
        if (this.P == null) {
            an anVar = new an(nm.M(30.0f), this);
            this.P = anVar;
            if (this.K) {
                anVar.a();
            }
        }
        this.P.h(document, 1, true);
        invalidate();
    }

    public tfe(Context context, wie wieVar) {
        this(20, wieVar, context, false, false);
    }

    public tfe(int i, Context context, boolean z) {
        this(i, null, context, z, false);
    }

    public tfe(Context context) {
        this(20, null, context, false, false);
    }
}
