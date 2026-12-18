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
public class b3c extends FrameLayout implements c6c {
    public static final int d0 = 0;
    public boolean H;
    public boolean I;
    public final f6c J;
    public boolean K;
    public byte L;
    public boolean M;
    public float N;
    public float O;
    public pm P;
    public int Q;
    public boolean R;
    public boolean S;
    public int T;
    public PorterDuffColorFilter U;
    public CharSequence V;
    public boolean W;
    public final t3b a;
    public Paint a0;
    public final t3b b;
    public boolean b0;
    public final ko c;
    public int c0;
    public final t3b d;
    public final ei9 e;
    public Switch f;
    public final ImageView h;
    public byte n;
    public boolean r;
    public int s;
    public boolean w;
    public byte x;
    public int y;

    public b3c(int i, f6c f6cVar, Context context, boolean z, boolean z2) {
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
        this.J = f6cVar;
        this.n = i;
        t3b t3bVar = new t3b(context);
        this.a = t3bVar;
        if (z) {
            i2 = j6c.d5;
        } else {
            i2 = j6c.A6;
        }
        m7c.W(t3bVar, i2, f6cVar);
        t3bVar.setTextSize(16);
        if (on6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        t3bVar.setGravity(i3);
        t3bVar.setImportantForAccessibility(2);
        addView(t3bVar, zdf.c(-1.0f, -2));
        t3b t3bVar2 = new t3b(context);
        this.b = t3bVar2;
        if (z) {
            i4 = j6c.j5;
        } else {
            i4 = j6c.s6;
        }
        m7c.W(t3bVar2, i4, f6cVar);
        t3bVar2.setTextSize(13);
        if (on6.a0) {
            i5 = 5;
        } else {
            i5 = 3;
        }
        t3bVar2.setGravity(i5);
        t3bVar2.setImportantForAccessibility(2);
        addView(t3bVar2, zdf.c(-1.0f, -2));
        ko koVar = new ko(context, false, true, true);
        this.c = koVar;
        if (z) {
            i6 = j6c.h5;
        } else {
            i6 = j6c.C6;
        }
        m7c.U(koVar, i6, f6cVar);
        koVar.setPadding(0, cm.M(18.0f), 0, cm.M(18.0f));
        koVar.setTextSize(cm.M(16.0f));
        if (on6.a0) {
            i7 = 3;
        } else {
            i7 = 5;
        }
        koVar.setGravity(i7);
        koVar.setImportantForAccessibility(2);
        koVar.setTranslationY(cm.M(-2.0f));
        addView(koVar);
        t3b t3bVar3 = new t3b(context);
        this.d = t3bVar3;
        Boolean bool = Boolean.FALSE;
        if (!t3bVar3.T) {
            t3bVar3.s0 = true;
            t3bVar3.u0 = bool;
            t3bVar3.m();
            t3bVar3.b();
        }
        t3bVar3.v0 = 18;
        t3bVar3.m();
        if (z) {
            i8 = j6c.h5;
        } else {
            i8 = j6c.C6;
        }
        m7c.W(t3bVar3, i8, f6cVar);
        if (on6.a0) {
            i9 = 3;
        } else {
            i9 = 5;
        }
        t3bVar3.setGravity(i9);
        t3bVar3.setTextSize(16);
        t3bVar3.setImportantForAccessibility(2);
        t3bVar3.setVisibility(8);
        addView(t3bVar3);
        ?? imageView = new ImageView(context);
        this.e = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        if (z) {
            i10 = j6c.D5;
        } else {
            i10 = j6c.g6;
        }
        m7c.s(imageView, i10, f6cVar, PorterDuff.Mode.SRC_IN);
        addView(imageView);
        ImageView imageView2 = new ImageView(context);
        this.h = imageView2;
        imageView2.setScaleType(scaleType);
        addView(imageView2);
        if (z2) {
            Switch r3 = new Switch(context, f6cVar);
            this.f = r3;
            int i11 = j6c.G6;
            int i12 = j6c.H6;
            int i13 = j6c.X5;
            r3.d(i11, i12, i13, i13);
            addView(this.f, zdf.d(37, 20.0f, (on6.a0 ? 3 : 5) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
        }
        setFocusable(true);
    }

    public static SpannableStringBuilder b(String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        spannableStringBuilder.append((CharSequence) "  d");
        zm4 zm4Var = new zm4();
        zm4Var.f = j6c.v0(null, j6c.uk, false);
        zm4Var.n = false;
        spannableStringBuilder.setSpan(zm4Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
        return spannableStringBuilder;
    }

    public final void a() {
        int i;
        t3b t3bVar = this.a;
        if (t3bVar.getTag() instanceof Integer) {
            i = ((Integer) t3bVar.getTag()).intValue();
        } else {
            i = j6c.A6;
        }
        f6c f6cVar = this.J;
        int u0 = j6c.u0(i, f6cVar);
        if (i != j6c.d5 && i != j6c.A6) {
            u0 = e(u0);
        }
        if (this.R) {
            t3bVar.setTextColor(u0);
        }
        if (this.S) {
            ei9 ei9Var = this.e;
            if (ei9Var.getTag() instanceof Integer) {
                int intValue = ((Integer) ei9Var.getTag()).intValue();
                int u02 = j6c.u0(intValue, f6cVar);
                if (intValue != j6c.D5 && intValue != j6c.g6) {
                    u02 = e(u02);
                }
                if (u02 != this.T || ei9Var.getColorFilter() != this.U) {
                    this.T = u02;
                    PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(u02, PorterDuff.Mode.SRC_IN);
                    this.U = porterDuffColorFilter;
                    ei9Var.setColorFilter(porterDuffColorFilter);
                }
            }
        }
        this.b.setTextColor(e(j6c.u0(j6c.s6, f6cVar)));
        int i2 = j6c.C6;
        this.c.setTextColor(e(j6c.u0(i2, f6cVar)));
        this.d.setTextColor(e(j6c.u0(i2, f6cVar)));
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
                paint.setColor(j6c.u0(j6c.I5, this.J));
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
            RectF rectF = cm.P;
            rectF.set((getMeasuredWidth() - cm.M(21.0f)) - cm.M(this.L), measuredHeight - cm.M(3.0f), getMeasuredWidth() - cm.M(21.0f), cm.M(3.0f) + measuredHeight);
            if (on6.a0) {
                rectF.left = getMeasuredWidth() - rectF.left;
                rectF.right = getMeasuredWidth() - rectF.right;
            }
            canvas.drawRoundRect(rectF, cm.M(3.0f), cm.M(3.0f), this.a0);
            invalidate();
        }
        float f8 = 1.0f - this.O;
        pm pmVar = this.P;
        if (pmVar == null) {
            e = 1.0f;
        } else {
            e = 1.0f - pmVar.e();
        }
        float f9 = f8 * e;
        if (isEnabled()) {
            f2 = 1.0f;
        } else {
            f2 = 0.5f;
        }
        this.c.setAlpha(f9 * f2);
        float f10 = 1.0f - this.O;
        pm pmVar2 = this.P;
        if (pmVar2 == null) {
            e2 = 1.0f;
        } else {
            e2 = 1.0f - pmVar2.e();
        }
        float f11 = f10 * e2;
        if (!isEnabled()) {
            f3 = 0.5f;
        }
        this.d.setAlpha(f11 * f3);
        super.dispatchDraw(canvas);
        pm pmVar3 = this.P;
        if (pmVar3 != null) {
            pmVar3.setBounds((getWidth() - this.P.s) - cm.M(18.0f), (getHeight() - this.P.s) / 2, getWidth() - cm.M(18.0f), (getHeight() + this.P.s) / 2);
            this.P.draw(canvas);
        }
    }

    public final void f(int i, int i2, int i3) {
        float f;
        boolean o;
        this.s = c(true);
        ei9 ei9Var = this.e;
        ei9Var.setVisibility(0);
        ei9Var.setPadding(cm.M(2.0f), cm.M(2.0f), cm.M(2.0f), cm.M(2.0f));
        if (on6.a0) {
            f = 0.0f;
        } else {
            f = -3.0f;
        }
        ei9Var.setTranslationX(cm.M(f));
        ei9Var.setImageResource(i3);
        this.S = false;
        ei9Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        f6c f6cVar = this.J;
        if (f6cVar != null) {
            o = f6cVar.a();
        } else {
            o = j6c.I.o();
        }
        qh7 qh7Var = new qh7((byte) 1);
        qh7Var.b(i, i2);
        qh7Var.b = o;
        ei9Var.setBackground(qh7Var);
    }

    public final void g(int i, int i2) {
        f6c f6cVar = this.J;
        int u0 = j6c.u0(i2, f6cVar);
        t3b t3bVar = this.a;
        t3bVar.setTextColor(u0);
        t3bVar.setTag(Integer.valueOf(i2));
        this.R = true;
        if (i >= 0) {
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(j6c.u0(i, f6cVar), PorterDuff.Mode.SRC_IN);
            ei9 ei9Var = this.e;
            ei9Var.setColorFilter(porterDuffColorFilter);
            ei9Var.setTag(Integer.valueOf(i));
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

    public ei9 getImageView() {
        return this.e;
    }

    public t3b getTextView() {
        return this.a;
    }

    public ImageView getValueImageView() {
        return this.h;
    }

    public ko getValueTextView() {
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
        t3b t3bVar = this.a;
        if (i <= 0) {
            t3bVar.i(null);
            return;
        }
        t3bVar.i(new sc(i, this.J, getContext(), false));
        t3bVar.setDrawablePadding(cm.M(6.0f));
    }

    public final void k(CharSequence charSequence, boolean z) {
        this.y = getDefaultImageLeft();
        t3b t3bVar = this.a;
        t3bVar.l(charSequence, false);
        t3bVar.i(null);
        this.V = null;
        ko koVar = this.c;
        koVar.c(null, false, true);
        this.e.setVisibility(8);
        koVar.setVisibility(8);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        this.r = z;
        setWillNotDraw(!z);
        pm pmVar = this.P;
        if (pmVar != null) {
            pmVar.g(null, false);
        }
    }

    public final void l(CharSequence charSequence, boolean z, boolean z2) {
        this.y = getDefaultImageLeft();
        this.s = c(false);
        t3b t3bVar = this.a;
        t3bVar.l(charSequence, false);
        t3bVar.i(null);
        this.e.setVisibility(8);
        this.h.setVisibility(8);
        this.r = z2;
        Switch r6 = this.f;
        if (r6 != null) {
            r6.setVisibility(0);
            this.f.c(z, false);
        }
        setWillNotDraw(!this.r);
        pm pmVar = this.P;
        if (pmVar != null) {
            pmVar.g(null, false);
        }
    }

    public final void m(String str, boolean z, int i, int i2, boolean z2) {
        int i3;
        this.y = getDefaultImageLeft();
        this.s = c(false);
        t3b t3bVar = this.a;
        t3bVar.l(str, false);
        t3bVar.i(null);
        this.c.setVisibility(8);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        f(i2, i2, i);
        if (this.f == null) {
            Switch r11 = new Switch(getContext(), this.J);
            this.f = r11;
            int i4 = j6c.G6;
            int i5 = j6c.H6;
            int i6 = j6c.X5;
            r11.d(i4, i5, i6, i6);
            Switch r112 = this.f;
            if (on6.a0) {
                i3 = 3;
            } else {
                i3 = 5;
            }
            addView(r112, zdf.d(37, 20.0f, i3 | 16, 22.0f, 0.0f, 22.0f, 0.0f));
        }
        Switch r113 = this.f;
        if (r113 != null) {
            r113.setVisibility(0);
            this.f.c(z, false);
        }
        this.r = z2;
        setWillNotDraw(!z2);
        pm pmVar = this.P;
        if (pmVar != null) {
            pmVar.g(null, false);
        }
    }

    public final void n(int i, String str, boolean z) {
        this.y = getDefaultImageLeft();
        this.s = c(false);
        t3b t3bVar = this.a;
        t3bVar.l(str, false);
        t3bVar.i(null);
        this.c.setVisibility(8);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        Switch r1 = this.f;
        if (r1 != null) {
            r1.setVisibility(0);
            this.f.c(z, false);
        }
        ei9 ei9Var = this.e;
        ei9Var.setVisibility(0);
        ei9Var.setPadding(0, cm.M(7.0f), 0, 0);
        ei9Var.setImageResource(i);
        this.r = false;
        setWillNotDraw(true);
        pm pmVar = this.P;
        if (pmVar != null) {
            pmVar.g(null, false);
        }
    }

    public final void o(int i, CharSequence charSequence, boolean z) {
        this.y = getDefaultImageLeft();
        this.s = c(false);
        t3b t3bVar = this.a;
        t3bVar.l(charSequence, false);
        t3bVar.i(null);
        this.V = null;
        ko koVar = this.c;
        koVar.c(null, false, true);
        ei9 ei9Var = this.e;
        ei9Var.setImageResource(i);
        ei9Var.setVisibility(0);
        koVar.setVisibility(8);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        ei9Var.setPadding(0, cm.M(7.0f), 0, 0);
        this.r = z;
        setWillNotDraw(!z);
        pm pmVar = this.P;
        if (pmVar != null) {
            pmVar.g(null, false);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.K = true;
        pm pmVar = this.P;
        if (pmVar != null) {
            pmVar.a();
        }
    }

    @Override
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.K = false;
        pm pmVar = this.P;
        if (pmVar != null) {
            pmVar.b();
        }
    }

    @Override
    public void onDraw(Canvas canvas) {
        Paint paint;
        int i;
        float f;
        if (this.r) {
            f6c f6cVar = this.J;
            if (f6cVar != null) {
                paint = f6cVar.c("paintDivider");
            } else {
                paint = null;
            }
            if (paint == null) {
                paint = j6c.h0;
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
            int M = cm.M(i);
            if (on6.a0) {
                f = 0.0f;
            } else {
                f = M;
            }
            float f2 = f;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (!on6.a0) {
                M = 0;
            }
            canvas.drawLine(f2, measuredHeight, measuredWidth - M, getMeasuredHeight() - 1, paint2);
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        t3b t3bVar = this.a;
        CharSequence text = t3bVar.getText();
        boolean isEmpty = TextUtils.isEmpty(text);
        ko koVar = this.c;
        if (!isEmpty) {
            CharSequence text2 = koVar.getText();
            if (!TextUtils.isEmpty(text2)) {
                text = TextUtils.concat(text, ": ", text2);
            }
        }
        if (this.f != null) {
            accessibilityNodeInfo.setClassName("android.widget.Switch");
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(this.f.h);
            StringBuilder sb = new StringBuilder();
            sb.append(t3bVar.getText());
            if (!TextUtils.isEmpty(koVar.getText())) {
                sb.append('\n');
                sb.append(koVar.getText());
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
        t3b t3bVar = this.d;
        int textHeight = t3bVar.getTextHeight();
        ko koVar = this.c;
        int max = ((i8 - Math.max(textHeight, koVar.getTextHeight())) / 2) + 1;
        if (on6.a0) {
            measuredWidth = cm.M(this.n - 6);
        } else {
            measuredWidth = (i9 - koVar.getMeasuredWidth()) - cm.M(this.n - 6);
        }
        if (this.I && !on6.a0) {
            measuredWidth = (i9 - koVar.getMeasuredWidth()) - cm.M(this.n);
        }
        koVar.layout(measuredWidth, max, koVar.getMeasuredWidth() + measuredWidth, koVar.getMeasuredHeight() + max);
        if (on6.a0) {
            measuredWidth2 = cm.M(this.n - 6);
        } else {
            measuredWidth2 = (i9 - t3bVar.getMeasuredWidth()) - cm.M(this.n - 6);
        }
        t3bVar.layout(measuredWidth2, max, t3bVar.getMeasuredWidth() + measuredWidth2, t3bVar.getMeasuredHeight() + max);
        boolean z2 = on6.a0;
        ei9 ei9Var = this.e;
        t3b t3bVar2 = this.a;
        if (z2) {
            int measuredWidth5 = getMeasuredWidth() - t3bVar2.getMeasuredWidth();
            if (ei9Var.getVisibility() == 0) {
                i7 = this.s;
            } else {
                i7 = this.n;
            }
            M = measuredWidth5 - cm.M(i7);
        } else {
            if (ei9Var.getVisibility() == 0) {
                i5 = this.s;
            } else {
                i5 = this.n;
            }
            M = cm.M(i5);
        }
        t3b t3bVar3 = this.b;
        if (t3bVar3.getVisibility() == 0) {
            if (this.x > 50) {
                i6 = 4;
            } else {
                i6 = 2;
            }
            float f3 = i6;
            int M2 = cm.M(1.0f) + wz8.E(f3, (i8 - t3bVar2.getTextHeight()) - t3bVar3.getTextHeight(), 2);
            t3bVar2.layout(M, M2, t3bVar2.getMeasuredWidth() + M, t3bVar2.getMeasuredHeight() + M2);
            int M3 = cm.M(f3) + t3bVar2.getTextHeight() + M2;
            t3bVar3.layout(M, M3, t3bVar3.getMeasuredWidth() + M, t3bVar3.getMeasuredHeight() + M3);
        } else {
            int M4 = cm.M(1.0f) + ((i8 - t3bVar2.getTextHeight()) / 2);
            t3bVar2.layout(M, M4, t3bVar2.getMeasuredWidth() + M, t3bVar2.getMeasuredHeight() + M4);
        }
        if (ei9Var.getVisibility() == 0) {
            if (this.x > 50) {
                f2 = 0.0f;
            } else {
                f2 = 2.0f;
            }
            int M5 = cm.M(1.0f) + ((((i8 - ei9Var.getMeasuredHeight()) / 2) + cm.M(f2)) - ei9Var.getPaddingTop());
            if (!on6.a0) {
                measuredWidth4 = cm.M(this.y);
            } else {
                measuredWidth4 = (i9 - ei9Var.getMeasuredWidth()) - cm.M(this.y);
            }
            ei9Var.layout(measuredWidth4, M5, ei9Var.getMeasuredWidth() + measuredWidth4, ei9Var.getMeasuredHeight() + M5);
        }
        ImageView imageView = this.h;
        if (imageView.getVisibility() == 0) {
            int M6 = cm.M(1.0f) + ((i8 - imageView.getMeasuredHeight()) / 2);
            if (this.w) {
                f = this.n - 6;
            } else {
                f = 23.0f;
            }
            int M7 = cm.M(f);
            if (!on6.a0) {
                M7 = (i9 - imageView.getMeasuredWidth()) - M7;
            }
            imageView.layout(M7, M6, imageView.getMeasuredWidth() + M7, imageView.getMeasuredHeight() + M6);
        }
        Switch r9 = this.f;
        if (r9 != null && r9.getVisibility() == 0) {
            int measuredHeight = (i8 - this.f.getMeasuredHeight()) / 2;
            if (on6.a0) {
                measuredWidth3 = cm.M(22.0f);
            } else {
                measuredWidth3 = (i9 - this.f.getMeasuredWidth()) - cm.M(22.0f);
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
        int M = cm.M(this.x);
        int i7 = this.Q;
        ko koVar = this.c;
        if (i7 != 0 && i7 != size && (charSequence = this.V) != null) {
            koVar.c(TextUtils.ellipsize(charSequence, koVar.getPaint(), cm.q.x / 2.5f, TextUtils.TruncateAt.END), false, true);
        }
        this.Q = size;
        boolean z = this.I;
        byte b = this.n;
        t3b t3bVar = this.b;
        t3b t3bVar2 = this.d;
        t3b t3bVar3 = this.a;
        if (z) {
            t3bVar3.measure(wz8.f(b + 71, size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(cm.M(20.0f), 1073741824));
            t3bVar.measure(wz8.f(this.n + 71, size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(cm.M(20.0f), 1073741824));
            int M2 = (size - cm.M(this.n + 103)) - t3bVar3.getTextWidth();
            if (on6.a0) {
                i5 = Integer.MIN_VALUE;
            } else {
                i5 = 1073741824;
            }
            koVar.measure(View.MeasureSpec.makeMeasureSpec(M2, i5), View.MeasureSpec.makeMeasureSpec(cm.M(20.0f), 1073741824));
            int M3 = (size - cm.M(this.n + 103)) - t3bVar3.getTextWidth();
            if (on6.a0) {
                i6 = Integer.MIN_VALUE;
            } else {
                i6 = 1073741824;
            }
            t3bVar2.measure(View.MeasureSpec.makeMeasureSpec(M3, i6), View.MeasureSpec.makeMeasureSpec(cm.M(20.0f), 1073741824));
        } else {
            int M4 = size - cm.M(b);
            if (on6.a0) {
                i3 = Integer.MIN_VALUE;
            } else {
                i3 = 1073741824;
            }
            koVar.measure(View.MeasureSpec.makeMeasureSpec(M4, i3), View.MeasureSpec.makeMeasureSpec(cm.M(20.0f), 1073741824));
            int M5 = size - cm.M(this.n);
            if (on6.a0) {
                i4 = Integer.MIN_VALUE;
            } else {
                i4 = 1073741824;
            }
            t3bVar2.measure(View.MeasureSpec.makeMeasureSpec(M5, i4), View.MeasureSpec.makeMeasureSpec(cm.M(20.0f), 1073741824));
            int max = Math.max(koVar.d(), t3bVar2.getTextWidth());
            t3bVar3.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, (size - cm.M(this.n + 71)) - max), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(cm.M(20.0f), 1073741824));
            t3bVar.measure(View.MeasureSpec.makeMeasureSpec((size - cm.M(this.n + 71)) - max, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(cm.M(20.0f), 1073741824));
        }
        ei9 ei9Var = this.e;
        if (ei9Var.getVisibility() == 0) {
            ei9Var.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(M, Integer.MIN_VALUE));
        }
        ImageView imageView = this.h;
        if (imageView.getVisibility() == 0) {
            imageView.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(M, Integer.MIN_VALUE));
        }
        Switch r0 = this.f;
        if (r0 != null) {
            r0.measure(View.MeasureSpec.makeMeasureSpec(cm.M(37.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(cm.M(20.0f), 1073741824));
        }
        setMeasuredDimension(size, M + (this.r ? 1 : 0));
    }

    public final void p(CharSequence charSequence, Drawable drawable, boolean z) {
        this.s = c(false);
        this.y = 18;
        t3b t3bVar = this.a;
        t3bVar.l(charSequence, false);
        t3bVar.i(null);
        this.V = null;
        ko koVar = this.c;
        koVar.c(null, false, true);
        ei9 ei9Var = this.e;
        ei9Var.setColorFilter((ColorFilter) null);
        if (drawable instanceof bi9) {
            ei9Var.setAnimation((bi9) drawable);
        } else {
            ei9Var.setImageDrawable(drawable);
        }
        ei9Var.setVisibility(0);
        koVar.setVisibility(8);
        this.h.setVisibility(8);
        ei9Var.setPadding(0, cm.M(6.0f), 0, 0);
        this.r = z;
        setWillNotDraw(!z);
        pm pmVar = this.P;
        if (pmVar != null) {
            pmVar.g(null, false);
        }
    }

    public final void q(CharSequence charSequence, CharSequence charSequence2, boolean z, boolean z2) {
        CharSequence ellipsize;
        this.y = getDefaultImageLeft();
        this.s = c(false);
        t3b t3bVar = this.a;
        t3bVar.l(charSequence, false);
        t3bVar.i(null);
        this.V = charSequence2;
        ko koVar = this.c;
        if (charSequence2 == null) {
            ellipsize = null;
        } else {
            ellipsize = TextUtils.ellipsize(charSequence2, koVar.getPaint(), cm.q.x / 2.5f, TextUtils.TruncateAt.END);
        }
        koVar.c(ellipsize, z, true);
        koVar.setVisibility(0);
        this.d.setVisibility(8);
        this.e.setVisibility(8);
        this.h.setVisibility(8);
        this.r = z2;
        setWillNotDraw(!z2);
        Switch r7 = this.f;
        if (r7 != null) {
            r7.setVisibility(8);
        }
        pm pmVar = this.P;
        if (pmVar != null) {
            pmVar.g(null, false);
        }
    }

    public final void r(String str, String str2, boolean z, int i, int i2, int i3, boolean z2) {
        this.y = getDefaultImageLeft();
        this.s = c(false);
        t3b t3bVar = this.a;
        t3bVar.l(str, false);
        t3bVar.i(null);
        this.V = str2;
        ko koVar = this.c;
        koVar.c(TextUtils.ellipsize(str2, koVar.getPaint(), cm.q.x / 2.5f, TextUtils.TruncateAt.END), z, true);
        koVar.setVisibility(0);
        this.d.setVisibility(8);
        f(i2, i3, i);
        this.h.setVisibility(8);
        this.r = z2;
        setWillNotDraw(!z2);
        Switch r7 = this.f;
        if (r7 != null) {
            r7.setVisibility(8);
        }
        pm pmVar = this.P;
        if (pmVar != null) {
            pmVar.g(null, false);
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
        t3b t3bVar = this.b;
        if (!isEmpty) {
            t3bVar.setVisibility(0);
            t3bVar.l(charSequence, false);
            return;
        }
        t3bVar.setVisibility(8);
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
            pm pmVar = new pm(cm.M(30.0f), this);
            this.P = pmVar;
            if (this.K) {
                pmVar.a();
            }
        }
        ImageReceiver imageReceiver = new ImageReceiver(this);
        if (isAttachedToWindow()) {
            imageReceiver.H();
        }
        addOnAttachStateChangeListener(new tw8(imageReceiver, (byte) 1));
        imageReceiver.d0(str, "30_30", null, null, 0L);
        this.P.g(new or5(imageReceiver, (byte) 8), true);
        invalidate();
    }

    public final void t(CharSequence charSequence, CharSequence charSequence2, Drawable drawable, boolean z) {
        this.s = c(false);
        this.y = 18;
        t3b t3bVar = this.a;
        t3bVar.l(charSequence, false);
        t3bVar.i(null);
        this.V = charSequence2;
        ko koVar = this.c;
        koVar.c(charSequence2, false, true);
        ei9 ei9Var = this.e;
        ei9Var.setColorFilter((ColorFilter) null);
        if (drawable instanceof bi9) {
            ei9Var.setAnimation((bi9) drawable);
        } else {
            ei9Var.setImageDrawable(drawable);
        }
        ei9Var.setVisibility(0);
        koVar.setVisibility(0);
        this.h.setVisibility(8);
        ei9Var.setPadding(0, cm.M(6.0f), 0, 0);
        this.r = z;
        setWillNotDraw(!z);
        pm pmVar = this.P;
        if (pmVar != null) {
            pmVar.g(null, false);
        }
    }

    public final void u(CharSequence charSequence, CharSequence charSequence2, boolean z, int i, boolean z2) {
        this.y = getDefaultImageLeft();
        this.s = c(false);
        t3b t3bVar = this.a;
        t3bVar.l(charSequence, false);
        t3bVar.i(null);
        ei9 ei9Var = this.e;
        ei9Var.setVisibility(0);
        ko koVar = this.c;
        if (charSequence2 != null) {
            float h = pr5.h(charSequence, t3bVar.getTextPaint());
            this.V = charSequence2;
            koVar.c(TextUtils.ellipsize(charSequence2, koVar.getPaint(), (int) Math.max(1.0f, cm.q.x - ((h + cm.M(this.s)) + cm.M(16.0f))), TextUtils.TruncateAt.END), z, true);
        } else {
            koVar.c("", z, true);
        }
        koVar.setVisibility(0);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        ei9Var.setTranslationX(0.0f);
        ei9Var.setTranslationY(0.0f);
        ei9Var.setPadding(0, cm.M(7.0f), 0, 0);
        ei9Var.setImageResource(i);
        this.r = z2;
        setWillNotDraw(!z2);
        Switch r9 = this.f;
        if (r9 != null) {
            r9.setVisibility(8);
        }
        pm pmVar = this.P;
        if (pmVar != null) {
            pmVar.g(null, false);
        }
    }

    @Override
    public final void updateColors() {
        f6c f6cVar = this.J;
        if (!this.R && !this.S) {
            try {
                int u0 = j6c.u0(j6c.s6, f6cVar);
                int u02 = j6c.u0(j6c.C6, f6cVar);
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
                pj4.g(e3, true);
                return;
            }
        }
        try {
            a();
        } catch (Exception e4) {
            pj4.g(e4, true);
        }
    }

    public final void v(CharSequence charSequence, Drawable drawable, boolean z) {
        this.y = getDefaultImageLeft();
        this.s = c(false);
        t3b t3bVar = this.a;
        t3bVar.l(charSequence, false);
        t3bVar.i(null);
        this.V = null;
        ko koVar = this.c;
        koVar.c(null, false, true);
        ImageView imageView = this.h;
        imageView.setVisibility(0);
        imageView.setImageDrawable(drawable);
        koVar.setVisibility(8);
        this.d.setVisibility(8);
        ei9 ei9Var = this.e;
        ei9Var.setVisibility(8);
        ei9Var.setPadding(0, cm.M(7.0f), 0, 0);
        this.r = z;
        setWillNotDraw(!z);
        Switch r7 = this.f;
        if (r7 != null) {
            r7.setVisibility(8);
        }
        pm pmVar = this.P;
        if (pmVar != null) {
            pmVar.g(null, false);
        }
    }

    public final void w(CharSequence charSequence, boolean z) {
        CharSequence ellipsize;
        ko koVar = this.c;
        if (charSequence == null) {
            ellipsize = "";
        } else {
            this.V = charSequence;
            ellipsize = TextUtils.ellipsize(charSequence, koVar.getPaint(), cm.q.x / 2.5f, TextUtils.TruncateAt.END);
        }
        koVar.c(ellipsize, z, true);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public int e(int i) {
        return i;
    }

    public void setValueSticker(TLRPC.Document document) {
        if (this.P == null) {
            pm pmVar = new pm(cm.M(30.0f), this);
            this.P = pmVar;
            if (this.K) {
                pmVar.a();
            }
        }
        this.P.h(document, 1, true);
        invalidate();
    }

    public b3c(Context context, f6c f6cVar) {
        this(20, f6cVar, context, false, false);
    }

    public b3c(int i, Context context, boolean z) {
        this(i, null, context, z, false);
    }

    public b3c(Context context) {
        this(20, null, context, false, false);
    }
}
