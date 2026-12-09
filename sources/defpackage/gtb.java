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
public class gtb extends FrameLayout implements fwb {
    public static final int W = 0;
    public boolean E;
    public final iwb F;
    public boolean G;
    public byte H;
    public boolean I;
    public float J;
    public float K;
    public om L;
    public int M;
    public boolean N;
    public boolean O;
    public int P;
    public PorterDuffColorFilter Q;
    public CharSequence R;
    public boolean S;
    public Paint T;
    public boolean U;
    public int V;
    public final qua a;
    public final qua b;
    public final io c;
    public final qua d;
    public final la9 e;
    public Switch f;
    public final ImageView h;
    public byte n;
    public boolean r;
    public int s;
    public byte w;
    public int x;
    public boolean y;

    public gtb(int i, iwb iwbVar, Context context, boolean z, boolean z2) {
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
        this.w = (byte) 50;
        this.x = 21;
        this.F = iwbVar;
        this.n = i;
        qua quaVar = new qua(context);
        this.a = quaVar;
        if (z) {
            i2 = nwb.j5;
        } else {
            i2 = nwb.G6;
        }
        lxb.W(quaVar, i2, iwbVar);
        quaVar.setTextSize(16);
        if (kh6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        quaVar.setGravity(i3);
        quaVar.setImportantForAccessibility(2);
        addView(quaVar, k1f.c(-1.0f, -2));
        qua quaVar2 = new qua(context);
        this.b = quaVar2;
        if (z) {
            i4 = nwb.p5;
        } else {
            i4 = nwb.y6;
        }
        lxb.W(quaVar2, i4, iwbVar);
        quaVar2.setTextSize(13);
        if (kh6.a0) {
            i5 = 5;
        } else {
            i5 = 3;
        }
        quaVar2.setGravity(i5);
        quaVar2.setImportantForAccessibility(2);
        addView(quaVar2, k1f.c(-1.0f, -2));
        io ioVar = new io(context, false, true, true);
        this.c = ioVar;
        if (z) {
            i6 = nwb.n5;
        } else {
            i6 = nwb.I6;
        }
        lxb.U(ioVar, i6, iwbVar);
        ioVar.setPadding(0, bm.M(18.0f), 0, bm.M(18.0f));
        ioVar.setTextSize(bm.M(16.0f));
        if (kh6.a0) {
            i7 = 3;
        } else {
            i7 = 5;
        }
        ioVar.setGravity(i7);
        ioVar.setImportantForAccessibility(2);
        ioVar.setTranslationY(bm.M(-2.0f));
        addView(ioVar);
        qua quaVar3 = new qua(context);
        this.d = quaVar3;
        Boolean bool = Boolean.FALSE;
        if (!quaVar3.Q) {
            quaVar3.p0 = true;
            quaVar3.r0 = bool;
            quaVar3.m();
            quaVar3.b();
        }
        quaVar3.s0 = 18;
        quaVar3.m();
        if (z) {
            i8 = nwb.n5;
        } else {
            i8 = nwb.I6;
        }
        lxb.W(quaVar3, i8, iwbVar);
        if (kh6.a0) {
            i9 = 3;
        } else {
            i9 = 5;
        }
        quaVar3.setGravity(i9);
        quaVar3.setTextSize(16);
        quaVar3.setImportantForAccessibility(2);
        quaVar3.setVisibility(8);
        addView(quaVar3);
        ?? imageView = new ImageView(context);
        this.e = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        if (z) {
            i10 = nwb.J5;
        } else {
            i10 = nwb.m6;
        }
        lxb.s(imageView, i10, iwbVar, PorterDuff.Mode.SRC_IN);
        addView(imageView);
        ImageView imageView2 = new ImageView(context);
        this.h = imageView2;
        imageView2.setScaleType(scaleType);
        addView(imageView2);
        if (z2) {
            Switch r3 = new Switch(context, iwbVar);
            this.f = r3;
            int i11 = nwb.M6;
            int i12 = nwb.N6;
            int i13 = nwb.d6;
            r3.d(i11, i12, i13, i13);
            addView(this.f, k1f.d(37, 20.0f, (kh6.a0 ? 3 : 5) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
        }
        setFocusable(true);
    }

    public static SpannableStringBuilder b(String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        spannableStringBuilder.append((CharSequence) "  d");
        xi4 xi4Var = new xi4();
        xi4Var.f = nwb.x0(null, nwb.Ak, false);
        xi4Var.n = false;
        spannableStringBuilder.setSpan(xi4Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
        return spannableStringBuilder;
    }

    public final void a() {
        int i;
        qua quaVar = this.a;
        if (quaVar.getTag() instanceof Integer) {
            i = ((Integer) quaVar.getTag()).intValue();
        } else {
            i = nwb.G6;
        }
        iwb iwbVar = this.F;
        int w0 = nwb.w0(i, iwbVar);
        if (i != nwb.j5 && i != nwb.G6) {
            w0 = e(w0);
        }
        if (this.N) {
            quaVar.setTextColor(w0);
        }
        if (this.O) {
            la9 la9Var = this.e;
            if (la9Var.getTag() instanceof Integer) {
                int intValue = ((Integer) la9Var.getTag()).intValue();
                int w02 = nwb.w0(intValue, iwbVar);
                if (intValue != nwb.J5 && intValue != nwb.m6) {
                    w02 = e(w02);
                }
                if (w02 != this.P || la9Var.getColorFilter() != this.Q) {
                    this.P = w02;
                    PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(w02, PorterDuff.Mode.SRC_IN);
                    this.Q = porterDuffColorFilter;
                    la9Var.setColorFilter(porterDuffColorFilter);
                }
            }
        }
        this.b.setTextColor(e(nwb.w0(nwb.y6, iwbVar)));
        int i2 = nwb.I6;
        this.c.setTextColor(e(nwb.w0(i2, iwbVar)));
        this.d.setTextColor(e(nwb.w0(i2, iwbVar)));
    }

    public final int c(boolean z) {
        if (this.S) {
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
        if (this.I || this.K != 0.0f) {
            if (this.T == null) {
                Paint paint = new Paint(1);
                this.T = paint;
                paint.setColor(nwb.w0(nwb.O5, this.F));
            }
            boolean z = this.U;
            float f4 = this.J;
            if (z) {
                f = f4 + 0.016f;
                this.J = f;
                if (f > 1.0f) {
                    this.J = 1.0f;
                    this.U = false;
                    f = 1.0f;
                }
            } else {
                f = f4 - 0.016f;
                this.J = f;
                if (f < 0.0f) {
                    this.J = 0.0f;
                    this.U = true;
                    f = 0.0f;
                }
            }
            int i = this.V;
            if (i > 0) {
                this.V = i - 15;
            } else {
                boolean z2 = this.I;
                float f5 = this.K;
                if (z2) {
                    if (f5 != 1.0f) {
                        float f6 = f5 + 0.10666667f;
                        this.K = f6;
                        if (f6 > 1.0f) {
                            this.K = 1.0f;
                        }
                    }
                } else if (f5 != 0.0f) {
                    float f7 = f5 - 0.10666667f;
                    this.K = f7;
                    if (f7 < 0.0f) {
                        this.K = 0.0f;
                    }
                }
            }
            this.T.setAlpha((int) (((f * 0.4f) + 0.6f) * this.K * 255.0f));
            int measuredHeight = getMeasuredHeight() >> 1;
            RectF rectF = bm.P;
            rectF.set((getMeasuredWidth() - bm.M(21.0f)) - bm.M(this.H), measuredHeight - bm.M(3.0f), getMeasuredWidth() - bm.M(21.0f), bm.M(3.0f) + measuredHeight);
            if (kh6.a0) {
                rectF.left = getMeasuredWidth() - rectF.left;
                rectF.right = getMeasuredWidth() - rectF.right;
            }
            canvas.drawRoundRect(rectF, bm.M(3.0f), bm.M(3.0f), this.T);
            invalidate();
        }
        float f8 = 1.0f - this.K;
        om omVar = this.L;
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
        float f10 = 1.0f - this.K;
        om omVar2 = this.L;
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
        om omVar3 = this.L;
        if (omVar3 != null) {
            omVar3.setBounds((getWidth() - this.L.s) - bm.M(18.0f), (getHeight() - this.L.s) / 2, getWidth() - bm.M(18.0f), (getHeight() + this.L.s) / 2);
            this.L.draw(canvas);
        }
    }

    public final void f(int i, int i2, int i3) {
        float f;
        boolean o;
        this.s = c(true);
        la9 la9Var = this.e;
        la9Var.setVisibility(0);
        la9Var.setPadding(bm.M(2.0f), bm.M(2.0f), bm.M(2.0f), bm.M(2.0f));
        if (kh6.a0) {
            f = 0.0f;
        } else {
            f = -3.0f;
        }
        la9Var.setTranslationX(bm.M(f));
        la9Var.setImageResource(i3);
        this.O = false;
        la9Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        iwb iwbVar = this.F;
        if (iwbVar != null) {
            o = iwbVar.b();
        } else {
            o = nwb.I.o();
        }
        mb7 mb7Var = new mb7((byte) 1);
        mb7Var.b(i, i2);
        mb7Var.b = o;
        la9Var.setBackground(mb7Var);
    }

    public final void g(int i, int i2) {
        iwb iwbVar = this.F;
        int w0 = nwb.w0(i2, iwbVar);
        qua quaVar = this.a;
        quaVar.setTextColor(w0);
        quaVar.setTag(Integer.valueOf(i2));
        this.N = true;
        if (i >= 0) {
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(nwb.w0(i, iwbVar), PorterDuff.Mode.SRC_IN);
            la9 la9Var = this.e;
            la9Var.setColorFilter(porterDuffColorFilter);
            la9Var.setTag(Integer.valueOf(i));
            this.O = true;
        }
        a();
    }

    public Switch getCheckBox() {
        return this.f;
    }

    public int getDefaultImageLeft() {
        if (this.S) {
            return 16;
        }
        return 21;
    }

    public la9 getImageView() {
        return this.e;
    }

    public qua getTextView() {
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
        this.I = z;
        this.H = i;
        if (!z2) {
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            this.K = f;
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
        qua quaVar = this.a;
        if (i <= 0) {
            quaVar.i(null);
            return;
        }
        quaVar.i(new sc(i, this.F, getContext(), false));
        quaVar.setDrawablePadding(bm.M(6.0f));
    }

    public final void k(CharSequence charSequence, boolean z) {
        this.x = getDefaultImageLeft();
        qua quaVar = this.a;
        quaVar.l(charSequence, false);
        quaVar.i(null);
        this.R = null;
        io ioVar = this.c;
        ioVar.c(null, false, true);
        this.e.setVisibility(8);
        ioVar.setVisibility(8);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        this.r = z;
        setWillNotDraw(!z);
        om omVar = this.L;
        if (omVar != null) {
            omVar.g(null, false);
        }
    }

    public final void l(CharSequence charSequence, boolean z, boolean z2) {
        this.x = getDefaultImageLeft();
        this.s = c(false);
        qua quaVar = this.a;
        quaVar.l(charSequence, false);
        quaVar.i(null);
        this.e.setVisibility(8);
        this.h.setVisibility(8);
        this.r = z2;
        Switch r6 = this.f;
        if (r6 != null) {
            r6.setVisibility(0);
            this.f.c(z, false);
        }
        setWillNotDraw(!this.r);
        om omVar = this.L;
        if (omVar != null) {
            omVar.g(null, false);
        }
    }

    public final void m(String str, boolean z, int i, int i2, boolean z2) {
        int i3;
        this.x = getDefaultImageLeft();
        this.s = c(false);
        qua quaVar = this.a;
        quaVar.l(str, false);
        quaVar.i(null);
        this.c.setVisibility(8);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        f(i2, i2, i);
        if (this.f == null) {
            Switch r11 = new Switch(getContext(), this.F);
            this.f = r11;
            int i4 = nwb.M6;
            int i5 = nwb.N6;
            int i6 = nwb.d6;
            r11.d(i4, i5, i6, i6);
            Switch r112 = this.f;
            if (kh6.a0) {
                i3 = 3;
            } else {
                i3 = 5;
            }
            addView(r112, k1f.d(37, 20.0f, i3 | 16, 22.0f, 0.0f, 22.0f, 0.0f));
        }
        Switch r113 = this.f;
        if (r113 != null) {
            r113.setVisibility(0);
            this.f.c(z, false);
        }
        this.r = z2;
        setWillNotDraw(!z2);
        om omVar = this.L;
        if (omVar != null) {
            omVar.g(null, false);
        }
    }

    public final void n(int i, String str, boolean z) {
        this.x = getDefaultImageLeft();
        this.s = c(false);
        qua quaVar = this.a;
        quaVar.l(str, false);
        quaVar.i(null);
        this.c.setVisibility(8);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        Switch r1 = this.f;
        if (r1 != null) {
            r1.setVisibility(0);
            this.f.c(z, false);
        }
        la9 la9Var = this.e;
        la9Var.setVisibility(0);
        la9Var.setPadding(0, bm.M(7.0f), 0, 0);
        la9Var.setImageResource(i);
        this.r = false;
        setWillNotDraw(true);
        om omVar = this.L;
        if (omVar != null) {
            omVar.g(null, false);
        }
    }

    public final void o(int i, CharSequence charSequence, boolean z) {
        this.x = getDefaultImageLeft();
        this.s = c(false);
        qua quaVar = this.a;
        quaVar.l(charSequence, false);
        quaVar.i(null);
        this.R = null;
        io ioVar = this.c;
        ioVar.c(null, false, true);
        la9 la9Var = this.e;
        la9Var.setImageResource(i);
        la9Var.setVisibility(0);
        ioVar.setVisibility(8);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        la9Var.setPadding(0, bm.M(7.0f), 0, 0);
        this.r = z;
        setWillNotDraw(!z);
        om omVar = this.L;
        if (omVar != null) {
            omVar.g(null, false);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.G = true;
        om omVar = this.L;
        if (omVar != null) {
            omVar.a();
        }
    }

    @Override
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.G = false;
        om omVar = this.L;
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
            iwb iwbVar = this.F;
            if (iwbVar != null) {
                paint = iwbVar.e("paintDivider");
            } else {
                paint = null;
            }
            if (paint == null) {
                paint = nwb.j0;
            }
            Paint paint2 = paint;
            if (this.e.getVisibility() == 0) {
                if (this.y) {
                    i = 72;
                } else {
                    i = this.s;
                }
            } else {
                i = this.n;
            }
            int M = bm.M(i);
            if (kh6.a0) {
                f = 0.0f;
            } else {
                f = M;
            }
            float f2 = f;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (!kh6.a0) {
                M = 0;
            }
            canvas.drawLine(f2, measuredHeight, measuredWidth - M, getMeasuredHeight() - 1, paint2);
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        qua quaVar = this.a;
        CharSequence text = quaVar.getText();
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
            sb.append(quaVar.getText());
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
        int measuredWidth4;
        float f;
        int measuredWidth5;
        int i6;
        int i7;
        int i8 = i4 - i2;
        int i9 = i3 - i;
        qua quaVar = this.d;
        int textHeight = quaVar.getTextHeight();
        io ioVar = this.c;
        int max = ((i8 - Math.max(textHeight, ioVar.getTextHeight())) / 2) + 1;
        if (kh6.a0) {
            measuredWidth = bm.M(this.n - 6);
        } else {
            measuredWidth = (i9 - ioVar.getMeasuredWidth()) - bm.M(this.n - 6);
        }
        if (this.E && !kh6.a0) {
            measuredWidth = (i9 - ioVar.getMeasuredWidth()) - bm.M(this.n);
        }
        ioVar.layout(measuredWidth, max, ioVar.getMeasuredWidth() + measuredWidth, ioVar.getMeasuredHeight() + max);
        if (kh6.a0) {
            measuredWidth2 = bm.M(this.n - 6);
        } else {
            measuredWidth2 = (i9 - quaVar.getMeasuredWidth()) - bm.M(this.n - 6);
        }
        quaVar.layout(measuredWidth2, max, quaVar.getMeasuredWidth() + measuredWidth2, quaVar.getMeasuredHeight() + max);
        boolean z2 = kh6.a0;
        la9 la9Var = this.e;
        qua quaVar2 = this.a;
        if (z2) {
            int measuredWidth6 = getMeasuredWidth() - quaVar2.getMeasuredWidth();
            if (la9Var.getVisibility() == 0) {
                i7 = this.s;
            } else {
                i7 = this.n;
            }
            M = measuredWidth6 - bm.M(i7);
        } else {
            if (la9Var.getVisibility() == 0) {
                i5 = this.s;
            } else {
                i5 = this.n;
            }
            M = bm.M(i5);
        }
        qua quaVar3 = this.b;
        if (quaVar3.getVisibility() == 0) {
            if (this.w > 50) {
                i6 = 4;
            } else {
                i6 = 2;
            }
            float f2 = i6;
            int M2 = bm.M(1.0f) + js8.E(f2, (i8 - quaVar2.getTextHeight()) - quaVar3.getTextHeight(), 2);
            quaVar2.layout(M, M2, quaVar2.getMeasuredWidth() + M, quaVar2.getMeasuredHeight() + M2);
            int M3 = bm.M(f2) + quaVar2.getTextHeight() + M2;
            quaVar3.layout(M, M3, quaVar3.getMeasuredWidth() + M, quaVar3.getMeasuredHeight() + M3);
        } else {
            int M4 = bm.M(1.0f) + ((i8 - quaVar2.getTextHeight()) / 2);
            quaVar2.layout(M, M4, quaVar2.getMeasuredWidth() + M, quaVar2.getMeasuredHeight() + M4);
        }
        if (la9Var.getVisibility() == 0) {
            if (this.w > 50) {
                f = 0.0f;
            } else {
                f = 2.0f;
            }
            int M5 = bm.M(1.0f) + ((((i8 - la9Var.getMeasuredHeight()) / 2) + bm.M(f)) - la9Var.getPaddingTop());
            if (!kh6.a0) {
                measuredWidth5 = bm.M(this.x);
            } else {
                measuredWidth5 = (i9 - la9Var.getMeasuredWidth()) - bm.M(this.x);
            }
            la9Var.layout(measuredWidth5, M5, la9Var.getMeasuredWidth() + measuredWidth5, la9Var.getMeasuredHeight() + M5);
        }
        ImageView imageView = this.h;
        if (imageView.getVisibility() == 0) {
            int M6 = bm.M(1.0f) + ((i8 - imageView.getMeasuredHeight()) / 2);
            if (kh6.a0) {
                measuredWidth4 = bm.M(23.0f);
            } else {
                measuredWidth4 = (i9 - imageView.getMeasuredWidth()) - bm.M(23.0f);
            }
            imageView.layout(measuredWidth4, M6, imageView.getMeasuredWidth() + measuredWidth4, imageView.getMeasuredHeight() + M6);
        }
        Switch r9 = this.f;
        if (r9 != null && r9.getVisibility() == 0) {
            int measuredHeight = (i8 - this.f.getMeasuredHeight()) / 2;
            if (kh6.a0) {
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
        CharSequence charSequence;
        int size = View.MeasureSpec.getSize(i);
        int M = bm.M(this.w);
        int i7 = this.M;
        io ioVar = this.c;
        if (i7 != 0 && i7 != size && (charSequence = this.R) != null) {
            ioVar.c(TextUtils.ellipsize(charSequence, ioVar.getPaint(), bm.q.x / 2.5f, TextUtils.TruncateAt.END), false, true);
        }
        this.M = size;
        boolean z = this.E;
        byte b = this.n;
        qua quaVar = this.b;
        qua quaVar2 = this.d;
        qua quaVar3 = this.a;
        if (z) {
            quaVar3.measure(js8.f(b + 71, size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), 1073741824));
            quaVar.measure(js8.f(this.n + 71, size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), 1073741824));
            int M2 = (size - bm.M(this.n + 103)) - quaVar3.getTextWidth();
            if (kh6.a0) {
                i5 = Integer.MIN_VALUE;
            } else {
                i5 = 1073741824;
            }
            ioVar.measure(View.MeasureSpec.makeMeasureSpec(M2, i5), View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), 1073741824));
            int M3 = (size - bm.M(this.n + 103)) - quaVar3.getTextWidth();
            if (kh6.a0) {
                i6 = Integer.MIN_VALUE;
            } else {
                i6 = 1073741824;
            }
            quaVar2.measure(View.MeasureSpec.makeMeasureSpec(M3, i6), View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), 1073741824));
        } else {
            int M4 = size - bm.M(b);
            if (kh6.a0) {
                i3 = Integer.MIN_VALUE;
            } else {
                i3 = 1073741824;
            }
            ioVar.measure(View.MeasureSpec.makeMeasureSpec(M4, i3), View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), 1073741824));
            int M5 = size - bm.M(this.n);
            if (kh6.a0) {
                i4 = Integer.MIN_VALUE;
            } else {
                i4 = 1073741824;
            }
            quaVar2.measure(View.MeasureSpec.makeMeasureSpec(M5, i4), View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), 1073741824));
            int max = Math.max(ioVar.d(), quaVar2.getTextWidth());
            quaVar3.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, (size - bm.M(this.n + 71)) - max), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), 1073741824));
            quaVar.measure(View.MeasureSpec.makeMeasureSpec((size - bm.M(this.n + 71)) - max, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), 1073741824));
        }
        la9 la9Var = this.e;
        if (la9Var.getVisibility() == 0) {
            la9Var.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(M, Integer.MIN_VALUE));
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
        this.x = 18;
        qua quaVar = this.a;
        quaVar.l(charSequence, false);
        quaVar.i(null);
        this.R = null;
        io ioVar = this.c;
        ioVar.c(null, false, true);
        la9 la9Var = this.e;
        la9Var.setColorFilter((ColorFilter) null);
        if (drawable instanceof ia9) {
            la9Var.setAnimation((ia9) drawable);
        } else {
            la9Var.setImageDrawable(drawable);
        }
        la9Var.setVisibility(0);
        ioVar.setVisibility(8);
        this.h.setVisibility(8);
        la9Var.setPadding(0, bm.M(6.0f), 0, 0);
        this.r = z;
        setWillNotDraw(!z);
        om omVar = this.L;
        if (omVar != null) {
            omVar.g(null, false);
        }
    }

    public final void q(CharSequence charSequence, CharSequence charSequence2, boolean z, boolean z2) {
        CharSequence ellipsize;
        this.x = getDefaultImageLeft();
        this.s = c(false);
        qua quaVar = this.a;
        quaVar.l(charSequence, false);
        quaVar.i(null);
        this.R = charSequence2;
        io ioVar = this.c;
        if (charSequence2 == null) {
            ellipsize = null;
        } else {
            ellipsize = TextUtils.ellipsize(charSequence2, ioVar.getPaint(), bm.q.x / 2.5f, TextUtils.TruncateAt.END);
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
        om omVar = this.L;
        if (omVar != null) {
            omVar.g(null, false);
        }
    }

    public final void r(String str, String str2, boolean z, int i, int i2, int i3, boolean z2) {
        this.x = getDefaultImageLeft();
        this.s = c(false);
        qua quaVar = this.a;
        quaVar.l(str, false);
        quaVar.i(null);
        this.R = str2;
        io ioVar = this.c;
        ioVar.c(TextUtils.ellipsize(str2, ioVar.getPaint(), bm.q.x / 2.5f, TextUtils.TruncateAt.END), z, true);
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
        om omVar = this.L;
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
        this.S = z;
    }

    @Override
    public void setEnabled(boolean z) {
        i(z, true);
    }

    public void setImageLeft(int i) {
        this.x = i;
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
        if (this.E != z) {
            this.E = z;
            requestLayout();
        }
    }

    public void setSubtitle(CharSequence charSequence) {
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        qua quaVar = this.b;
        if (!isEmpty) {
            quaVar.setVisibility(0);
            quaVar.l(charSequence, false);
            return;
        }
        quaVar.setVisibility(8);
    }

    public void setTextColor(int i) {
        this.N = false;
        this.a.setTextColor(i);
    }

    public void setValueSticker(String str) {
        if (this.L == null) {
            om omVar = new om(bm.M(30.0f), this);
            this.L = omVar;
            if (this.G) {
                omVar.a();
            }
        }
        ImageReceiver imageReceiver = new ImageReceiver(this);
        if (isAttachedToWindow()) {
            imageReceiver.I();
        }
        addOnAttachStateChangeListener(new gp8(imageReceiver, (byte) 1));
        imageReceiver.e0(str, "30_30", null, null, 0L);
        this.L.g(new xl5(imageReceiver, (byte) 8), true);
        invalidate();
    }

    public final void t(CharSequence charSequence, CharSequence charSequence2, Drawable drawable, boolean z) {
        this.s = c(false);
        this.x = 18;
        qua quaVar = this.a;
        quaVar.l(charSequence, false);
        quaVar.i(null);
        this.R = charSequence2;
        io ioVar = this.c;
        ioVar.c(charSequence2, false, true);
        la9 la9Var = this.e;
        la9Var.setColorFilter((ColorFilter) null);
        if (drawable instanceof ia9) {
            la9Var.setAnimation((ia9) drawable);
        } else {
            la9Var.setImageDrawable(drawable);
        }
        la9Var.setVisibility(0);
        ioVar.setVisibility(0);
        this.h.setVisibility(8);
        la9Var.setPadding(0, bm.M(6.0f), 0, 0);
        this.r = z;
        setWillNotDraw(!z);
        om omVar = this.L;
        if (omVar != null) {
            omVar.g(null, false);
        }
    }

    public final void u(CharSequence charSequence, CharSequence charSequence2, boolean z, int i, boolean z2) {
        this.x = getDefaultImageLeft();
        this.s = c(false);
        qua quaVar = this.a;
        quaVar.l(charSequence, false);
        quaVar.i(null);
        la9 la9Var = this.e;
        la9Var.setVisibility(0);
        io ioVar = this.c;
        if (charSequence2 != null) {
            float h = yl5.h(charSequence, quaVar.getTextPaint());
            this.R = charSequence2;
            ioVar.c(TextUtils.ellipsize(charSequence2, ioVar.getPaint(), (int) Math.max(1.0f, bm.q.x - ((h + bm.M(this.s)) + bm.M(16.0f))), TextUtils.TruncateAt.END), z, true);
        } else {
            ioVar.c("", z, true);
        }
        ioVar.setVisibility(0);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        la9Var.setTranslationX(0.0f);
        la9Var.setTranslationY(0.0f);
        la9Var.setPadding(0, bm.M(7.0f), 0, 0);
        la9Var.setImageResource(i);
        this.r = z2;
        setWillNotDraw(!z2);
        Switch r9 = this.f;
        if (r9 != null) {
            r9.setVisibility(8);
        }
        om omVar = this.L;
        if (omVar != null) {
            omVar.g(null, false);
        }
    }

    @Override
    public final void updateColors() {
        iwb iwbVar = this.F;
        if (!this.N && !this.O) {
            try {
                int w0 = nwb.w0(nwb.y6, iwbVar);
                int w02 = nwb.w0(nwb.I6, iwbVar);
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
                mf4.g(e3, true);
                return;
            }
        }
        try {
            a();
        } catch (Exception e4) {
            mf4.g(e4, true);
        }
    }

    public final void v(CharSequence charSequence, Drawable drawable, boolean z) {
        this.x = getDefaultImageLeft();
        this.s = c(false);
        qua quaVar = this.a;
        quaVar.l(charSequence, false);
        quaVar.i(null);
        this.R = null;
        io ioVar = this.c;
        ioVar.c(null, false, true);
        ImageView imageView = this.h;
        imageView.setVisibility(0);
        imageView.setImageDrawable(drawable);
        ioVar.setVisibility(8);
        this.d.setVisibility(8);
        la9 la9Var = this.e;
        la9Var.setVisibility(8);
        la9Var.setPadding(0, bm.M(7.0f), 0, 0);
        this.r = z;
        setWillNotDraw(!z);
        Switch r7 = this.f;
        if (r7 != null) {
            r7.setVisibility(8);
        }
        om omVar = this.L;
        if (omVar != null) {
            omVar.g(null, false);
        }
    }

    public final void w(CharSequence charSequence, boolean z) {
        CharSequence ellipsize;
        io ioVar = this.c;
        if (charSequence == null) {
            ellipsize = "";
        } else {
            this.R = charSequence;
            ellipsize = TextUtils.ellipsize(charSequence, ioVar.getPaint(), bm.q.x / 2.5f, TextUtils.TruncateAt.END);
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
        if (this.L == null) {
            om omVar = new om(bm.M(30.0f), this);
            this.L = omVar;
            if (this.G) {
                omVar.a();
            }
        }
        this.L.h(document, 1, true);
        invalidate();
    }

    public gtb(Context context, iwb iwbVar) {
        this(20, iwbVar, context, false, false);
    }

    public gtb(int i, Context context, boolean z) {
        this(i, null, context, z, false);
    }

    public gtb(Context context) {
        this(20, null, context, false, false);
    }
}
