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
public class btb extends FrameLayout implements bwb {
    public static final int a0 = 0;
    public boolean E;
    public boolean F;
    public final ewb G;
    public boolean H;
    public byte I;
    public boolean J;
    public float K;
    public float L;
    public nm M;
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
    public final kua a;
    public final kua b;
    public final io c;
    public final kua d;
    public final ca9 e;
    public Switch f;
    public final ImageView h;
    public byte n;
    public boolean r;
    public int s;
    public boolean w;
    public byte x;
    public int y;

    public btb(int i, ewb ewbVar, Context context, boolean z, boolean z2) {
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
        this.G = ewbVar;
        this.n = i;
        kua kuaVar = new kua(context);
        this.a = kuaVar;
        if (z) {
            i2 = jwb.j5;
        } else {
            i2 = jwb.G6;
        }
        hxb.W(kuaVar, i2, ewbVar);
        kuaVar.setTextSize(16);
        if (jh6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        kuaVar.setGravity(i3);
        kuaVar.setImportantForAccessibility(2);
        addView(kuaVar, b1f.c(-1.0f, -2));
        kua kuaVar2 = new kua(context);
        this.b = kuaVar2;
        if (z) {
            i4 = jwb.p5;
        } else {
            i4 = jwb.y6;
        }
        hxb.W(kuaVar2, i4, ewbVar);
        kuaVar2.setTextSize(13);
        if (jh6.a0) {
            i5 = 5;
        } else {
            i5 = 3;
        }
        kuaVar2.setGravity(i5);
        kuaVar2.setImportantForAccessibility(2);
        addView(kuaVar2, b1f.c(-1.0f, -2));
        io ioVar = new io(context, false, true, true);
        this.c = ioVar;
        if (z) {
            i6 = jwb.n5;
        } else {
            i6 = jwb.I6;
        }
        hxb.U(ioVar, i6, ewbVar);
        ioVar.setPadding(0, am.M(18.0f), 0, am.M(18.0f));
        ioVar.setTextSize(am.M(16.0f));
        if (jh6.a0) {
            i7 = 3;
        } else {
            i7 = 5;
        }
        ioVar.setGravity(i7);
        ioVar.setImportantForAccessibility(2);
        ioVar.setTranslationY(am.M(-2.0f));
        addView(ioVar);
        kua kuaVar3 = new kua(context);
        this.d = kuaVar3;
        Boolean bool = Boolean.FALSE;
        if (!kuaVar3.Q) {
            kuaVar3.p0 = true;
            kuaVar3.r0 = bool;
            kuaVar3.m();
            kuaVar3.b();
        }
        kuaVar3.s0 = 18;
        kuaVar3.m();
        if (z) {
            i8 = jwb.n5;
        } else {
            i8 = jwb.I6;
        }
        hxb.W(kuaVar3, i8, ewbVar);
        if (jh6.a0) {
            i9 = 3;
        } else {
            i9 = 5;
        }
        kuaVar3.setGravity(i9);
        kuaVar3.setTextSize(16);
        kuaVar3.setImportantForAccessibility(2);
        kuaVar3.setVisibility(8);
        addView(kuaVar3);
        ?? imageView = new ImageView(context);
        this.e = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        if (z) {
            i10 = jwb.J5;
        } else {
            i10 = jwb.m6;
        }
        hxb.s(imageView, i10, ewbVar, PorterDuff.Mode.SRC_IN);
        addView(imageView);
        ImageView imageView2 = new ImageView(context);
        this.h = imageView2;
        imageView2.setScaleType(scaleType);
        addView(imageView2);
        if (z2) {
            Switch r3 = new Switch(context, ewbVar);
            this.f = r3;
            int i11 = jwb.M6;
            int i12 = jwb.N6;
            int i13 = jwb.d6;
            r3.d(i11, i12, i13, i13);
            addView(this.f, b1f.d(37, 20.0f, (jh6.a0 ? 3 : 5) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
        }
        setFocusable(true);
    }

    public static SpannableStringBuilder b(String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        spannableStringBuilder.append((CharSequence) "  d");
        wi4 wi4Var = new wi4();
        wi4Var.f = jwb.x0(null, jwb.Ak, false);
        wi4Var.n = false;
        spannableStringBuilder.setSpan(wi4Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
        return spannableStringBuilder;
    }

    public final void a() {
        int i;
        kua kuaVar = this.a;
        if (kuaVar.getTag() instanceof Integer) {
            i = ((Integer) kuaVar.getTag()).intValue();
        } else {
            i = jwb.G6;
        }
        ewb ewbVar = this.G;
        int w0 = jwb.w0(i, ewbVar);
        if (i != jwb.j5 && i != jwb.G6) {
            w0 = e(w0);
        }
        if (this.O) {
            kuaVar.setTextColor(w0);
        }
        if (this.P) {
            ca9 ca9Var = this.e;
            if (ca9Var.getTag() instanceof Integer) {
                int intValue = ((Integer) ca9Var.getTag()).intValue();
                int w02 = jwb.w0(intValue, ewbVar);
                if (intValue != jwb.J5 && intValue != jwb.m6) {
                    w02 = e(w02);
                }
                if (w02 != this.Q || ca9Var.getColorFilter() != this.R) {
                    this.Q = w02;
                    PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(w02, PorterDuff.Mode.SRC_IN);
                    this.R = porterDuffColorFilter;
                    ca9Var.setColorFilter(porterDuffColorFilter);
                }
            }
        }
        this.b.setTextColor(e(jwb.w0(jwb.y6, ewbVar)));
        int i2 = jwb.I6;
        this.c.setTextColor(e(jwb.w0(i2, ewbVar)));
        this.d.setTextColor(e(jwb.w0(i2, ewbVar)));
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
                paint.setColor(jwb.w0(jwb.O5, this.G));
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
            RectF rectF = am.P;
            rectF.set((getMeasuredWidth() - am.M(21.0f)) - am.M(this.I), measuredHeight - am.M(3.0f), getMeasuredWidth() - am.M(21.0f), am.M(3.0f) + measuredHeight);
            if (jh6.a0) {
                rectF.left = getMeasuredWidth() - rectF.left;
                rectF.right = getMeasuredWidth() - rectF.right;
            }
            canvas.drawRoundRect(rectF, am.M(3.0f), am.M(3.0f), this.U);
            invalidate();
        }
        float f8 = 1.0f - this.L;
        nm nmVar = this.M;
        if (nmVar == null) {
            e = 1.0f;
        } else {
            e = 1.0f - nmVar.e();
        }
        float f9 = f8 * e;
        if (isEnabled()) {
            f2 = 1.0f;
        } else {
            f2 = 0.5f;
        }
        this.c.setAlpha(f9 * f2);
        float f10 = 1.0f - this.L;
        nm nmVar2 = this.M;
        if (nmVar2 == null) {
            e2 = 1.0f;
        } else {
            e2 = 1.0f - nmVar2.e();
        }
        float f11 = f10 * e2;
        if (!isEnabled()) {
            f3 = 0.5f;
        }
        this.d.setAlpha(f11 * f3);
        super.dispatchDraw(canvas);
        nm nmVar3 = this.M;
        if (nmVar3 != null) {
            nmVar3.setBounds((getWidth() - this.M.s) - am.M(18.0f), (getHeight() - this.M.s) / 2, getWidth() - am.M(18.0f), (getHeight() + this.M.s) / 2);
            this.M.draw(canvas);
        }
    }

    public final void f(int i, int i2, int i3) {
        float f;
        boolean o;
        this.s = c(true);
        ca9 ca9Var = this.e;
        ca9Var.setVisibility(0);
        ca9Var.setPadding(am.M(2.0f), am.M(2.0f), am.M(2.0f), am.M(2.0f));
        if (jh6.a0) {
            f = 0.0f;
        } else {
            f = -3.0f;
        }
        ca9Var.setTranslationX(am.M(f));
        ca9Var.setImageResource(i3);
        this.P = false;
        ca9Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        ewb ewbVar = this.G;
        if (ewbVar != null) {
            o = ewbVar.b();
        } else {
            o = jwb.I.o();
        }
        za7 za7Var = new za7((byte) 1);
        za7Var.b(i, i2);
        za7Var.b = o;
        ca9Var.setBackground(za7Var);
    }

    public final void g(int i, int i2) {
        ewb ewbVar = this.G;
        int w0 = jwb.w0(i2, ewbVar);
        kua kuaVar = this.a;
        kuaVar.setTextColor(w0);
        kuaVar.setTag(Integer.valueOf(i2));
        this.O = true;
        if (i >= 0) {
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(jwb.w0(i, ewbVar), PorterDuff.Mode.SRC_IN);
            ca9 ca9Var = this.e;
            ca9Var.setColorFilter(porterDuffColorFilter);
            ca9Var.setTag(Integer.valueOf(i));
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

    public ca9 getImageView() {
        return this.e;
    }

    public kua getTextView() {
        return this.a;
    }

    public ImageView getValueImageView() {
        return this.h;
    }

    public io getValueTextView() {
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
        kua kuaVar = this.a;
        if (i <= 0) {
            kuaVar.i(null);
            return;
        }
        kuaVar.i(new rc(i, this.G, getContext(), false));
        kuaVar.setDrawablePadding(am.M(6.0f));
    }

    public final void k(CharSequence charSequence, boolean z) {
        this.y = getDefaultImageLeft();
        kua kuaVar = this.a;
        kuaVar.l(charSequence, false);
        kuaVar.i(null);
        this.S = null;
        io ioVar = this.c;
        ioVar.c(null, false, true);
        this.e.setVisibility(8);
        ioVar.setVisibility(8);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        this.r = z;
        setWillNotDraw(!z);
        nm nmVar = this.M;
        if (nmVar != null) {
            nmVar.g(null, false);
        }
    }

    public final void l(CharSequence charSequence, boolean z, boolean z2) {
        this.y = getDefaultImageLeft();
        this.s = c(false);
        kua kuaVar = this.a;
        kuaVar.l(charSequence, false);
        kuaVar.i(null);
        this.e.setVisibility(8);
        this.h.setVisibility(8);
        this.r = z2;
        Switch r6 = this.f;
        if (r6 != null) {
            r6.setVisibility(0);
            this.f.c(z, false);
        }
        setWillNotDraw(!this.r);
        nm nmVar = this.M;
        if (nmVar != null) {
            nmVar.g(null, false);
        }
    }

    public final void m(String str, boolean z, int i, int i2, boolean z2) {
        int i3;
        this.y = getDefaultImageLeft();
        this.s = c(false);
        kua kuaVar = this.a;
        kuaVar.l(str, false);
        kuaVar.i(null);
        this.c.setVisibility(8);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        f(i2, i2, i);
        if (this.f == null) {
            Switch r11 = new Switch(getContext(), this.G);
            this.f = r11;
            int i4 = jwb.M6;
            int i5 = jwb.N6;
            int i6 = jwb.d6;
            r11.d(i4, i5, i6, i6);
            Switch r112 = this.f;
            if (jh6.a0) {
                i3 = 3;
            } else {
                i3 = 5;
            }
            addView(r112, b1f.d(37, 20.0f, i3 | 16, 22.0f, 0.0f, 22.0f, 0.0f));
        }
        Switch r113 = this.f;
        if (r113 != null) {
            r113.setVisibility(0);
            this.f.c(z, false);
        }
        this.r = z2;
        setWillNotDraw(!z2);
        nm nmVar = this.M;
        if (nmVar != null) {
            nmVar.g(null, false);
        }
    }

    public final void n(int i, String str, boolean z) {
        this.y = getDefaultImageLeft();
        this.s = c(false);
        kua kuaVar = this.a;
        kuaVar.l(str, false);
        kuaVar.i(null);
        this.c.setVisibility(8);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        Switch r1 = this.f;
        if (r1 != null) {
            r1.setVisibility(0);
            this.f.c(z, false);
        }
        ca9 ca9Var = this.e;
        ca9Var.setVisibility(0);
        ca9Var.setPadding(0, am.M(7.0f), 0, 0);
        ca9Var.setImageResource(i);
        this.r = false;
        setWillNotDraw(true);
        nm nmVar = this.M;
        if (nmVar != null) {
            nmVar.g(null, false);
        }
    }

    public final void o(int i, CharSequence charSequence, boolean z) {
        this.y = getDefaultImageLeft();
        this.s = c(false);
        kua kuaVar = this.a;
        kuaVar.l(charSequence, false);
        kuaVar.i(null);
        this.S = null;
        io ioVar = this.c;
        ioVar.c(null, false, true);
        ca9 ca9Var = this.e;
        ca9Var.setImageResource(i);
        ca9Var.setVisibility(0);
        ioVar.setVisibility(8);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        ca9Var.setPadding(0, am.M(7.0f), 0, 0);
        this.r = z;
        setWillNotDraw(!z);
        nm nmVar = this.M;
        if (nmVar != null) {
            nmVar.g(null, false);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.H = true;
        nm nmVar = this.M;
        if (nmVar != null) {
            nmVar.a();
        }
    }

    @Override
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.H = false;
        nm nmVar = this.M;
        if (nmVar != null) {
            nmVar.b();
        }
    }

    @Override
    public void onDraw(Canvas canvas) {
        Paint paint;
        int i;
        float f;
        if (this.r) {
            ewb ewbVar = this.G;
            if (ewbVar != null) {
                paint = ewbVar.e("paintDivider");
            } else {
                paint = null;
            }
            if (paint == null) {
                paint = jwb.j0;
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
            int M = am.M(i);
            if (jh6.a0) {
                f = 0.0f;
            } else {
                f = M;
            }
            float f2 = f;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (!jh6.a0) {
                M = 0;
            }
            canvas.drawLine(f2, measuredHeight, measuredWidth - M, getMeasuredHeight() - 1, paint2);
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        kua kuaVar = this.a;
        CharSequence text = kuaVar.getText();
        boolean isEmpty = TextUtils.isEmpty(text);
        io ioVar = this.c;
        if (!isEmpty) {
            CharSequence text2 = ioVar.getText();
            if (!TextUtils.isEmpty(text2)) {
                text = TextUtils.concat(text, ": ", text2);
            }
        }
        if (this.f != null) {
            accessibilityNodeInfo.setClassName("android.widget.Switch");
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(this.f.h);
            StringBuilder sb = new StringBuilder();
            sb.append(kuaVar.getText());
            if (!TextUtils.isEmpty(ioVar.getText())) {
                sb.append('\n');
                sb.append(ioVar.getText());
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
        kua kuaVar = this.d;
        int textHeight = kuaVar.getTextHeight();
        io ioVar = this.c;
        int max = ((i8 - Math.max(textHeight, ioVar.getTextHeight())) / 2) + 1;
        if (jh6.a0) {
            measuredWidth = am.M(this.n - 6);
        } else {
            measuredWidth = (i9 - ioVar.getMeasuredWidth()) - am.M(this.n - 6);
        }
        if (this.F && !jh6.a0) {
            measuredWidth = (i9 - ioVar.getMeasuredWidth()) - am.M(this.n);
        }
        ioVar.layout(measuredWidth, max, ioVar.getMeasuredWidth() + measuredWidth, ioVar.getMeasuredHeight() + max);
        if (jh6.a0) {
            measuredWidth2 = am.M(this.n - 6);
        } else {
            measuredWidth2 = (i9 - kuaVar.getMeasuredWidth()) - am.M(this.n - 6);
        }
        kuaVar.layout(measuredWidth2, max, kuaVar.getMeasuredWidth() + measuredWidth2, kuaVar.getMeasuredHeight() + max);
        boolean z2 = jh6.a0;
        ca9 ca9Var = this.e;
        kua kuaVar2 = this.a;
        if (z2) {
            int measuredWidth5 = getMeasuredWidth() - kuaVar2.getMeasuredWidth();
            if (ca9Var.getVisibility() == 0) {
                i7 = this.s;
            } else {
                i7 = this.n;
            }
            M = measuredWidth5 - am.M(i7);
        } else {
            if (ca9Var.getVisibility() == 0) {
                i5 = this.s;
            } else {
                i5 = this.n;
            }
            M = am.M(i5);
        }
        kua kuaVar3 = this.b;
        if (kuaVar3.getVisibility() == 0) {
            if (this.x > 50) {
                i6 = 4;
            } else {
                i6 = 2;
            }
            float f3 = i6;
            int M2 = am.M(1.0f) + zr8.E(f3, (i8 - kuaVar2.getTextHeight()) - kuaVar3.getTextHeight(), 2);
            kuaVar2.layout(M, M2, kuaVar2.getMeasuredWidth() + M, kuaVar2.getMeasuredHeight() + M2);
            int M3 = am.M(f3) + kuaVar2.getTextHeight() + M2;
            kuaVar3.layout(M, M3, kuaVar3.getMeasuredWidth() + M, kuaVar3.getMeasuredHeight() + M3);
        } else {
            int M4 = am.M(1.0f) + ((i8 - kuaVar2.getTextHeight()) / 2);
            kuaVar2.layout(M, M4, kuaVar2.getMeasuredWidth() + M, kuaVar2.getMeasuredHeight() + M4);
        }
        if (ca9Var.getVisibility() == 0) {
            if (this.x > 50) {
                f2 = 0.0f;
            } else {
                f2 = 2.0f;
            }
            int M5 = am.M(1.0f) + ((((i8 - ca9Var.getMeasuredHeight()) / 2) + am.M(f2)) - ca9Var.getPaddingTop());
            if (!jh6.a0) {
                measuredWidth4 = am.M(this.y);
            } else {
                measuredWidth4 = (i9 - ca9Var.getMeasuredWidth()) - am.M(this.y);
            }
            ca9Var.layout(measuredWidth4, M5, ca9Var.getMeasuredWidth() + measuredWidth4, ca9Var.getMeasuredHeight() + M5);
        }
        ImageView imageView = this.h;
        if (imageView.getVisibility() == 0) {
            int M6 = am.M(1.0f) + ((i8 - imageView.getMeasuredHeight()) / 2);
            if (this.w) {
                f = this.n - 6;
            } else {
                f = 23.0f;
            }
            int M7 = am.M(f);
            if (!jh6.a0) {
                M7 = (i9 - imageView.getMeasuredWidth()) - M7;
            }
            imageView.layout(M7, M6, imageView.getMeasuredWidth() + M7, imageView.getMeasuredHeight() + M6);
        }
        Switch r9 = this.f;
        if (r9 != null && r9.getVisibility() == 0) {
            int measuredHeight = (i8 - this.f.getMeasuredHeight()) / 2;
            if (jh6.a0) {
                measuredWidth3 = am.M(22.0f);
            } else {
                measuredWidth3 = (i9 - this.f.getMeasuredWidth()) - am.M(22.0f);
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
        CharSequence charSequence;
        int size = View.MeasureSpec.getSize(i);
        int M = am.M(this.x);
        int i7 = this.N;
        io ioVar = this.c;
        if (i7 != 0 && i7 != size && (charSequence = this.S) != null) {
            ioVar.c(TextUtils.ellipsize(charSequence, ioVar.getPaint(), am.q.x / 2.5f, TextUtils.TruncateAt.END), false, true);
        }
        this.N = size;
        boolean z = this.F;
        byte b = this.n;
        kua kuaVar = this.b;
        kua kuaVar2 = this.d;
        kua kuaVar3 = this.a;
        if (z) {
            kuaVar3.measure(zr8.f(b + 71, size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(am.M(20.0f), 1073741824));
            kuaVar.measure(zr8.f(this.n + 71, size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(am.M(20.0f), 1073741824));
            int M2 = (size - am.M(this.n + 103)) - kuaVar3.getTextWidth();
            if (jh6.a0) {
                i5 = Integer.MIN_VALUE;
            } else {
                i5 = 1073741824;
            }
            ioVar.measure(View.MeasureSpec.makeMeasureSpec(M2, i5), View.MeasureSpec.makeMeasureSpec(am.M(20.0f), 1073741824));
            int M3 = (size - am.M(this.n + 103)) - kuaVar3.getTextWidth();
            if (jh6.a0) {
                i6 = Integer.MIN_VALUE;
            } else {
                i6 = 1073741824;
            }
            kuaVar2.measure(View.MeasureSpec.makeMeasureSpec(M3, i6), View.MeasureSpec.makeMeasureSpec(am.M(20.0f), 1073741824));
        } else {
            int M4 = size - am.M(b);
            if (jh6.a0) {
                i3 = Integer.MIN_VALUE;
            } else {
                i3 = 1073741824;
            }
            ioVar.measure(View.MeasureSpec.makeMeasureSpec(M4, i3), View.MeasureSpec.makeMeasureSpec(am.M(20.0f), 1073741824));
            int M5 = size - am.M(this.n);
            if (jh6.a0) {
                i4 = Integer.MIN_VALUE;
            } else {
                i4 = 1073741824;
            }
            kuaVar2.measure(View.MeasureSpec.makeMeasureSpec(M5, i4), View.MeasureSpec.makeMeasureSpec(am.M(20.0f), 1073741824));
            int max = Math.max(ioVar.d(), kuaVar2.getTextWidth());
            kuaVar3.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, (size - am.M(this.n + 71)) - max), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(am.M(20.0f), 1073741824));
            kuaVar.measure(View.MeasureSpec.makeMeasureSpec((size - am.M(this.n + 71)) - max, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(am.M(20.0f), 1073741824));
        }
        ca9 ca9Var = this.e;
        if (ca9Var.getVisibility() == 0) {
            ca9Var.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(M, Integer.MIN_VALUE));
        }
        ImageView imageView = this.h;
        if (imageView.getVisibility() == 0) {
            imageView.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(M, Integer.MIN_VALUE));
        }
        Switch r0 = this.f;
        if (r0 != null) {
            r0.measure(View.MeasureSpec.makeMeasureSpec(am.M(37.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(am.M(20.0f), 1073741824));
        }
        setMeasuredDimension(size, M + (this.r ? 1 : 0));
    }

    public final void p(CharSequence charSequence, Drawable drawable, boolean z) {
        this.s = c(false);
        this.y = 18;
        kua kuaVar = this.a;
        kuaVar.l(charSequence, false);
        kuaVar.i(null);
        this.S = null;
        io ioVar = this.c;
        ioVar.c(null, false, true);
        ca9 ca9Var = this.e;
        ca9Var.setColorFilter((ColorFilter) null);
        if (drawable instanceof z99) {
            ca9Var.setAnimation((z99) drawable);
        } else {
            ca9Var.setImageDrawable(drawable);
        }
        ca9Var.setVisibility(0);
        ioVar.setVisibility(8);
        this.h.setVisibility(8);
        ca9Var.setPadding(0, am.M(6.0f), 0, 0);
        this.r = z;
        setWillNotDraw(!z);
        nm nmVar = this.M;
        if (nmVar != null) {
            nmVar.g(null, false);
        }
    }

    public final void q(CharSequence charSequence, CharSequence charSequence2, boolean z, boolean z2) {
        CharSequence ellipsize;
        this.y = getDefaultImageLeft();
        this.s = c(false);
        kua kuaVar = this.a;
        kuaVar.l(charSequence, false);
        kuaVar.i(null);
        this.S = charSequence2;
        io ioVar = this.c;
        if (charSequence2 == null) {
            ellipsize = null;
        } else {
            ellipsize = TextUtils.ellipsize(charSequence2, ioVar.getPaint(), am.q.x / 2.5f, TextUtils.TruncateAt.END);
        }
        ioVar.c(ellipsize, z, true);
        ioVar.setVisibility(0);
        this.d.setVisibility(8);
        this.e.setVisibility(8);
        this.h.setVisibility(8);
        this.r = z2;
        setWillNotDraw(!z2);
        Switch r7 = this.f;
        if (r7 != null) {
            r7.setVisibility(8);
        }
        nm nmVar = this.M;
        if (nmVar != null) {
            nmVar.g(null, false);
        }
    }

    public final void r(String str, String str2, boolean z, int i, int i2, int i3, boolean z2) {
        this.y = getDefaultImageLeft();
        this.s = c(false);
        kua kuaVar = this.a;
        kuaVar.l(str, false);
        kuaVar.i(null);
        this.S = str2;
        io ioVar = this.c;
        ioVar.c(TextUtils.ellipsize(str2, ioVar.getPaint(), am.q.x / 2.5f, TextUtils.TruncateAt.END), z, true);
        ioVar.setVisibility(0);
        this.d.setVisibility(8);
        f(i2, i3, i);
        this.h.setVisibility(8);
        this.r = z2;
        setWillNotDraw(!z2);
        Switch r7 = this.f;
        if (r7 != null) {
            r7.setVisibility(8);
        }
        nm nmVar = this.M;
        if (nmVar != null) {
            nmVar.g(null, false);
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
        kua kuaVar = this.b;
        if (!isEmpty) {
            kuaVar.setVisibility(0);
            kuaVar.l(charSequence, false);
            return;
        }
        kuaVar.setVisibility(8);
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
            nm nmVar = new nm(am.M(30.0f), this);
            this.M = nmVar;
            if (this.H) {
                nmVar.a();
            }
        }
        ImageReceiver imageReceiver = new ImageReceiver(this);
        if (isAttachedToWindow()) {
            imageReceiver.I();
        }
        addOnAttachStateChangeListener(new wo8(imageReceiver, (byte) 1));
        imageReceiver.e0(str, "30_30", null, null, 0L);
        this.M.g(new wl5(imageReceiver, (byte) 8), true);
        invalidate();
    }

    public final void t(CharSequence charSequence, CharSequence charSequence2, Drawable drawable, boolean z) {
        this.s = c(false);
        this.y = 18;
        kua kuaVar = this.a;
        kuaVar.l(charSequence, false);
        kuaVar.i(null);
        this.S = charSequence2;
        io ioVar = this.c;
        ioVar.c(charSequence2, false, true);
        ca9 ca9Var = this.e;
        ca9Var.setColorFilter((ColorFilter) null);
        if (drawable instanceof z99) {
            ca9Var.setAnimation((z99) drawable);
        } else {
            ca9Var.setImageDrawable(drawable);
        }
        ca9Var.setVisibility(0);
        ioVar.setVisibility(0);
        this.h.setVisibility(8);
        ca9Var.setPadding(0, am.M(6.0f), 0, 0);
        this.r = z;
        setWillNotDraw(!z);
        nm nmVar = this.M;
        if (nmVar != null) {
            nmVar.g(null, false);
        }
    }

    public final void u(CharSequence charSequence, CharSequence charSequence2, boolean z, int i, boolean z2) {
        this.y = getDefaultImageLeft();
        this.s = c(false);
        kua kuaVar = this.a;
        kuaVar.l(charSequence, false);
        kuaVar.i(null);
        ca9 ca9Var = this.e;
        ca9Var.setVisibility(0);
        io ioVar = this.c;
        if (charSequence2 != null) {
            float h = xl5.h(charSequence, kuaVar.getTextPaint());
            this.S = charSequence2;
            ioVar.c(TextUtils.ellipsize(charSequence2, ioVar.getPaint(), (int) Math.max(1.0f, am.q.x - ((h + am.M(this.s)) + am.M(16.0f))), TextUtils.TruncateAt.END), z, true);
        } else {
            ioVar.c("", z, true);
        }
        ioVar.setVisibility(0);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        ca9Var.setTranslationX(0.0f);
        ca9Var.setTranslationY(0.0f);
        ca9Var.setPadding(0, am.M(7.0f), 0, 0);
        ca9Var.setImageResource(i);
        this.r = z2;
        setWillNotDraw(!z2);
        Switch r9 = this.f;
        if (r9 != null) {
            r9.setVisibility(8);
        }
        nm nmVar = this.M;
        if (nmVar != null) {
            nmVar.g(null, false);
        }
    }

    @Override
    public final void updateColors() {
        ewb ewbVar = this.G;
        if (!this.O && !this.P) {
            try {
                int w0 = jwb.w0(jwb.y6, ewbVar);
                int w02 = jwb.w0(jwb.I6, ewbVar);
                int e = e(w0);
                int e2 = e(w02);
                if (e == w0 && e2 == w02) {
                    return;
                }
                this.b.setTextColor(e);
                this.c.setTextColor(e2);
                this.d.setTextColor(e2);
                return;
            } catch (Exception e3) {
                lf4.g(e3, true);
                return;
            }
        }
        try {
            a();
        } catch (Exception e4) {
            lf4.g(e4, true);
        }
    }

    public final void v(CharSequence charSequence, Drawable drawable, boolean z) {
        this.y = getDefaultImageLeft();
        this.s = c(false);
        kua kuaVar = this.a;
        kuaVar.l(charSequence, false);
        kuaVar.i(null);
        this.S = null;
        io ioVar = this.c;
        ioVar.c(null, false, true);
        ImageView imageView = this.h;
        imageView.setVisibility(0);
        imageView.setImageDrawable(drawable);
        ioVar.setVisibility(8);
        this.d.setVisibility(8);
        ca9 ca9Var = this.e;
        ca9Var.setVisibility(8);
        ca9Var.setPadding(0, am.M(7.0f), 0, 0);
        this.r = z;
        setWillNotDraw(!z);
        Switch r7 = this.f;
        if (r7 != null) {
            r7.setVisibility(8);
        }
        nm nmVar = this.M;
        if (nmVar != null) {
            nmVar.g(null, false);
        }
    }

    public final void w(CharSequence charSequence, boolean z) {
        CharSequence ellipsize;
        io ioVar = this.c;
        if (charSequence == null) {
            ellipsize = "";
        } else {
            this.S = charSequence;
            ellipsize = TextUtils.ellipsize(charSequence, ioVar.getPaint(), am.q.x / 2.5f, TextUtils.TruncateAt.END);
        }
        ioVar.c(ellipsize, z, true);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public int e(int i) {
        return i;
    }

    public void setValueSticker(TLRPC.Document document) {
        if (this.M == null) {
            nm nmVar = new nm(am.M(30.0f), this);
            this.M = nmVar;
            if (this.H) {
                nmVar.a();
            }
        }
        this.M.h(document, 1, true);
        invalidate();
    }

    public btb(Context context, ewb ewbVar) {
        this(20, ewbVar, context, false, false);
    }

    public btb(int i, Context context, boolean z) {
        this(i, null, context, z, false);
    }

    public btb(Context context) {
        this(20, null, context, false, false);
    }
}
