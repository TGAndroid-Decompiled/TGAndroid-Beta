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
public class spb extends FrameLayout implements ssb {
    public static final int W = 0;
    public boolean E;
    public final vsb F;
    public boolean G;
    public byte H;
    public boolean I;
    public float J;
    public float K;
    public tl L;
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
    public final ara a;
    public final ara b;
    public final hn c;
    public final ara d;
    public final r69 e;
    public Switch f;
    public final ImageView h;
    public byte n;
    public boolean r;
    public int s;
    public byte w;
    public int x;
    public boolean y;

    public spb(int i, vsb vsbVar, Context context, boolean z, boolean z2) {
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
        this.F = vsbVar;
        this.n = i;
        ara araVar = new ara(context);
        this.a = araVar;
        if (z) {
            i2 = zsb.j5;
        } else {
            i2 = zsb.G6;
        }
        xtb.W(araVar, i2, vsbVar);
        araVar.setTextSize(16);
        if (ue6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        araVar.setGravity(i3);
        araVar.setImportantForAccessibility(2);
        addView(araVar, rxe.c(-1.0f, -2));
        ara araVar2 = new ara(context);
        this.b = araVar2;
        if (z) {
            i4 = zsb.p5;
        } else {
            i4 = zsb.y6;
        }
        xtb.W(araVar2, i4, vsbVar);
        araVar2.setTextSize(13);
        if (ue6.a0) {
            i5 = 5;
        } else {
            i5 = 3;
        }
        araVar2.setGravity(i5);
        araVar2.setImportantForAccessibility(2);
        addView(araVar2, rxe.c(-1.0f, -2));
        hn hnVar = new hn(context, false, true, true);
        this.c = hnVar;
        if (z) {
            i6 = zsb.n5;
        } else {
            i6 = zsb.I6;
        }
        xtb.U(hnVar, i6, vsbVar);
        hnVar.setPadding(0, gl.M(18.0f), 0, gl.M(18.0f));
        hnVar.setTextSize(gl.M(16.0f));
        if (ue6.a0) {
            i7 = 3;
        } else {
            i7 = 5;
        }
        hnVar.setGravity(i7);
        hnVar.setImportantForAccessibility(2);
        hnVar.setTranslationY(gl.M(-2.0f));
        addView(hnVar);
        ara araVar3 = new ara(context);
        this.d = araVar3;
        Boolean bool = Boolean.FALSE;
        if (!araVar3.Q) {
            araVar3.o0 = true;
            araVar3.q0 = bool;
            araVar3.m();
            araVar3.b();
        }
        araVar3.r0 = 18;
        araVar3.m();
        if (z) {
            i8 = zsb.n5;
        } else {
            i8 = zsb.I6;
        }
        xtb.W(araVar3, i8, vsbVar);
        if (ue6.a0) {
            i9 = 3;
        } else {
            i9 = 5;
        }
        araVar3.setGravity(i9);
        araVar3.setTextSize(16);
        araVar3.setImportantForAccessibility(2);
        araVar3.setVisibility(8);
        addView(araVar3);
        ?? imageView = new ImageView(context);
        this.e = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        if (z) {
            i10 = zsb.J5;
        } else {
            i10 = zsb.m6;
        }
        xtb.s(imageView, i10, vsbVar, PorterDuff.Mode.SRC_IN);
        addView(imageView);
        ImageView imageView2 = new ImageView(context);
        this.h = imageView2;
        imageView2.setScaleType(scaleType);
        addView(imageView2);
        if (z2) {
            Switch r3 = new Switch(context, vsbVar);
            this.f = r3;
            int i11 = zsb.M6;
            int i12 = zsb.N6;
            int i13 = zsb.d6;
            r3.d(i11, i12, i13, i13);
            addView(this.f, rxe.d(37, 20.0f, (ue6.a0 ? 3 : 5) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
        }
        setFocusable(true);
    }

    public static SpannableStringBuilder b(String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        spannableStringBuilder.append((CharSequence) "  d");
        jh4 jh4Var = new jh4();
        jh4Var.f = zsb.w0(null, zsb.Ck, false);
        jh4Var.n = false;
        spannableStringBuilder.setSpan(jh4Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
        return spannableStringBuilder;
    }

    public final void a() {
        int i;
        ara araVar = this.a;
        if (araVar.getTag() instanceof Integer) {
            i = ((Integer) araVar.getTag()).intValue();
        } else {
            i = zsb.G6;
        }
        vsb vsbVar = this.F;
        int v0 = zsb.v0(i, vsbVar);
        if (i != zsb.j5 && i != zsb.G6) {
            v0 = e(v0);
        }
        if (this.N) {
            araVar.setTextColor(v0);
        }
        if (this.O) {
            r69 r69Var = this.e;
            if (r69Var.getTag() instanceof Integer) {
                int intValue = ((Integer) r69Var.getTag()).intValue();
                int v02 = zsb.v0(intValue, vsbVar);
                if (intValue != zsb.J5 && intValue != zsb.m6) {
                    v02 = e(v02);
                }
                if (v02 != this.P || r69Var.getColorFilter() != this.Q) {
                    this.P = v02;
                    PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(v02, PorterDuff.Mode.SRC_IN);
                    this.Q = porterDuffColorFilter;
                    r69Var.setColorFilter(porterDuffColorFilter);
                }
            }
        }
        this.b.setTextColor(e(zsb.v0(zsb.y6, vsbVar)));
        int i2 = zsb.I6;
        this.c.setTextColor(e(zsb.v0(i2, vsbVar)));
        this.d.setTextColor(e(zsb.v0(i2, vsbVar)));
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
                paint.setColor(zsb.v0(zsb.O5, this.F));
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
            RectF rectF = gl.P;
            rectF.set((getMeasuredWidth() - gl.M(21.0f)) - gl.M(this.H), measuredHeight - gl.M(3.0f), getMeasuredWidth() - gl.M(21.0f), gl.M(3.0f) + measuredHeight);
            if (ue6.a0) {
                rectF.left = getMeasuredWidth() - rectF.left;
                rectF.right = getMeasuredWidth() - rectF.right;
            }
            canvas.drawRoundRect(rectF, gl.M(3.0f), gl.M(3.0f), this.T);
            invalidate();
        }
        float f8 = 1.0f - this.K;
        tl tlVar = this.L;
        if (tlVar == null) {
            e = 1.0f;
        } else {
            e = 1.0f - tlVar.e();
        }
        float f9 = f8 * e;
        if (isEnabled()) {
            f2 = 1.0f;
        } else {
            f2 = 0.5f;
        }
        this.c.setAlpha(f9 * f2);
        float f10 = 1.0f - this.K;
        tl tlVar2 = this.L;
        if (tlVar2 == null) {
            e2 = 1.0f;
        } else {
            e2 = 1.0f - tlVar2.e();
        }
        float f11 = f10 * e2;
        if (!isEnabled()) {
            f3 = 0.5f;
        }
        this.d.setAlpha(f11 * f3);
        super.dispatchDraw(canvas);
        tl tlVar3 = this.L;
        if (tlVar3 != null) {
            tlVar3.setBounds((getWidth() - this.L.s) - gl.M(18.0f), (getHeight() - this.L.s) / 2, getWidth() - gl.M(18.0f), (getHeight() + this.L.s) / 2);
            this.L.draw(canvas);
        }
    }

    public final void f(int i, int i2, int i3) {
        float f;
        boolean o;
        this.s = c(true);
        r69 r69Var = this.e;
        r69Var.setVisibility(0);
        r69Var.setPadding(gl.M(2.0f), gl.M(2.0f), gl.M(2.0f), gl.M(2.0f));
        if (ue6.a0) {
            f = 0.0f;
        } else {
            f = -3.0f;
        }
        r69Var.setTranslationX(gl.M(f));
        r69Var.setImageResource(i3);
        this.O = false;
        r69Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        vsb vsbVar = this.F;
        if (vsbVar != null) {
            o = vsbVar.b();
        } else {
            o = zsb.I.o();
        }
        w87 w87Var = new w87((byte) 1);
        w87Var.b(i, i2);
        w87Var.b = o;
        r69Var.setBackground(w87Var);
    }

    public final void g(int i, int i2) {
        vsb vsbVar = this.F;
        int v0 = zsb.v0(i2, vsbVar);
        ara araVar = this.a;
        araVar.setTextColor(v0);
        araVar.setTag(Integer.valueOf(i2));
        this.N = true;
        if (i >= 0) {
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(zsb.v0(i, vsbVar), PorterDuff.Mode.SRC_IN);
            r69 r69Var = this.e;
            r69Var.setColorFilter(porterDuffColorFilter);
            r69Var.setTag(Integer.valueOf(i));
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

    public r69 getImageView() {
        return this.e;
    }

    public ara getTextView() {
        return this.a;
    }

    public ImageView getValueImageView() {
        return this.h;
    }

    public hn getValueTextView() {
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
        ara araVar = this.a;
        if (i <= 0) {
            araVar.i(null);
            return;
        }
        araVar.i(new gc(i, this.F, getContext(), false));
        araVar.setDrawablePadding(gl.M(6.0f));
    }

    public final void k(CharSequence charSequence, boolean z) {
        this.x = getDefaultImageLeft();
        ara araVar = this.a;
        araVar.l(charSequence, false);
        araVar.i(null);
        this.R = null;
        hn hnVar = this.c;
        hnVar.c(null, false, true);
        this.e.setVisibility(8);
        hnVar.setVisibility(8);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        this.r = z;
        setWillNotDraw(!z);
        tl tlVar = this.L;
        if (tlVar != null) {
            tlVar.g(null, false);
        }
    }

    public final void l(CharSequence charSequence, boolean z, boolean z2) {
        this.x = getDefaultImageLeft();
        this.s = c(false);
        ara araVar = this.a;
        araVar.l(charSequence, false);
        araVar.i(null);
        this.e.setVisibility(8);
        this.h.setVisibility(8);
        this.r = z2;
        Switch r6 = this.f;
        if (r6 != null) {
            r6.setVisibility(0);
            this.f.c(z, false);
        }
        setWillNotDraw(!this.r);
        tl tlVar = this.L;
        if (tlVar != null) {
            tlVar.g(null, false);
        }
    }

    public final void m(String str, boolean z, int i, int i2, boolean z2) {
        int i3;
        this.x = getDefaultImageLeft();
        this.s = c(false);
        ara araVar = this.a;
        araVar.l(str, false);
        araVar.i(null);
        this.c.setVisibility(8);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        f(i2, i2, i);
        if (this.f == null) {
            Switch r11 = new Switch(getContext(), this.F);
            this.f = r11;
            int i4 = zsb.M6;
            int i5 = zsb.N6;
            int i6 = zsb.d6;
            r11.d(i4, i5, i6, i6);
            Switch r112 = this.f;
            if (ue6.a0) {
                i3 = 3;
            } else {
                i3 = 5;
            }
            addView(r112, rxe.d(37, 20.0f, i3 | 16, 22.0f, 0.0f, 22.0f, 0.0f));
        }
        Switch r113 = this.f;
        if (r113 != null) {
            r113.setVisibility(0);
            this.f.c(z, false);
        }
        this.r = z2;
        setWillNotDraw(!z2);
        tl tlVar = this.L;
        if (tlVar != null) {
            tlVar.g(null, false);
        }
    }

    public final void n(int i, String str, boolean z) {
        this.x = getDefaultImageLeft();
        this.s = c(false);
        ara araVar = this.a;
        araVar.l(str, false);
        araVar.i(null);
        this.c.setVisibility(8);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        Switch r1 = this.f;
        if (r1 != null) {
            r1.setVisibility(0);
            this.f.c(z, false);
        }
        r69 r69Var = this.e;
        r69Var.setVisibility(0);
        r69Var.setPadding(0, gl.M(7.0f), 0, 0);
        r69Var.setImageResource(i);
        this.r = false;
        setWillNotDraw(true);
        tl tlVar = this.L;
        if (tlVar != null) {
            tlVar.g(null, false);
        }
    }

    public final void o(int i, CharSequence charSequence, boolean z) {
        this.x = getDefaultImageLeft();
        this.s = c(false);
        ara araVar = this.a;
        araVar.l(charSequence, false);
        araVar.i(null);
        this.R = null;
        hn hnVar = this.c;
        hnVar.c(null, false, true);
        r69 r69Var = this.e;
        r69Var.setImageResource(i);
        r69Var.setVisibility(0);
        hnVar.setVisibility(8);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        r69Var.setPadding(0, gl.M(7.0f), 0, 0);
        this.r = z;
        setWillNotDraw(!z);
        tl tlVar = this.L;
        if (tlVar != null) {
            tlVar.g(null, false);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.G = true;
        tl tlVar = this.L;
        if (tlVar != null) {
            tlVar.a();
        }
    }

    @Override
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.G = false;
        tl tlVar = this.L;
        if (tlVar != null) {
            tlVar.b();
        }
    }

    @Override
    public void onDraw(Canvas canvas) {
        Paint paint;
        int i;
        float f;
        if (this.r) {
            vsb vsbVar = this.F;
            if (vsbVar != null) {
                paint = vsbVar.e("paintDivider");
            } else {
                paint = null;
            }
            if (paint == null) {
                paint = zsb.j0;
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
            int M = gl.M(i);
            if (ue6.a0) {
                f = 0.0f;
            } else {
                f = M;
            }
            float f2 = f;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (!ue6.a0) {
                M = 0;
            }
            canvas.drawLine(f2, measuredHeight, measuredWidth - M, getMeasuredHeight() - 1, paint2);
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        ara araVar = this.a;
        CharSequence text = araVar.getText();
        boolean isEmpty = TextUtils.isEmpty(text);
        hn hnVar = this.c;
        if (!isEmpty) {
            CharSequence text2 = hnVar.getText();
            if (!TextUtils.isEmpty(text2)) {
                text = TextUtils.concat(text, ": ", text2);
            }
        }
        if (this.f != null) {
            accessibilityNodeInfo.setClassName("android.widget.Switch");
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(this.f.h);
            StringBuilder sb = new StringBuilder();
            sb.append(araVar.getText());
            if (!TextUtils.isEmpty(hnVar.getText())) {
                sb.append('\n');
                sb.append(hnVar.getText());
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
        ara araVar = this.d;
        int textHeight = araVar.getTextHeight();
        hn hnVar = this.c;
        int max = ((i8 - Math.max(textHeight, hnVar.getTextHeight())) / 2) + 1;
        if (ue6.a0) {
            measuredWidth = gl.M(this.n - 6);
        } else {
            measuredWidth = (i9 - hnVar.getMeasuredWidth()) - gl.M(this.n - 6);
        }
        if (this.E && !ue6.a0) {
            measuredWidth = (i9 - hnVar.getMeasuredWidth()) - gl.M(this.n);
        }
        hnVar.layout(measuredWidth, max, hnVar.getMeasuredWidth() + measuredWidth, hnVar.getMeasuredHeight() + max);
        if (ue6.a0) {
            measuredWidth2 = gl.M(this.n - 6);
        } else {
            measuredWidth2 = (i9 - araVar.getMeasuredWidth()) - gl.M(this.n - 6);
        }
        araVar.layout(measuredWidth2, max, araVar.getMeasuredWidth() + measuredWidth2, araVar.getMeasuredHeight() + max);
        boolean z2 = ue6.a0;
        r69 r69Var = this.e;
        ara araVar2 = this.a;
        if (z2) {
            int measuredWidth6 = getMeasuredWidth() - araVar2.getMeasuredWidth();
            if (r69Var.getVisibility() == 0) {
                i7 = this.s;
            } else {
                i7 = this.n;
            }
            M = measuredWidth6 - gl.M(i7);
        } else {
            if (r69Var.getVisibility() == 0) {
                i5 = this.s;
            } else {
                i5 = this.n;
            }
            M = gl.M(i5);
        }
        ara araVar3 = this.b;
        if (araVar3.getVisibility() == 0) {
            if (this.w > 50) {
                i6 = 4;
            } else {
                i6 = 2;
            }
            float f2 = i6;
            int M2 = gl.M(1.0f) + vo8.D(f2, (i8 - araVar2.getTextHeight()) - araVar3.getTextHeight(), 2);
            araVar2.layout(M, M2, araVar2.getMeasuredWidth() + M, araVar2.getMeasuredHeight() + M2);
            int M3 = gl.M(f2) + araVar2.getTextHeight() + M2;
            araVar3.layout(M, M3, araVar3.getMeasuredWidth() + M, araVar3.getMeasuredHeight() + M3);
        } else {
            int M4 = gl.M(1.0f) + ((i8 - araVar2.getTextHeight()) / 2);
            araVar2.layout(M, M4, araVar2.getMeasuredWidth() + M, araVar2.getMeasuredHeight() + M4);
        }
        if (r69Var.getVisibility() == 0) {
            if (this.w > 50) {
                f = 0.0f;
            } else {
                f = 2.0f;
            }
            int M5 = gl.M(1.0f) + ((((i8 - r69Var.getMeasuredHeight()) / 2) + gl.M(f)) - r69Var.getPaddingTop());
            if (!ue6.a0) {
                measuredWidth5 = gl.M(this.x);
            } else {
                measuredWidth5 = (i9 - r69Var.getMeasuredWidth()) - gl.M(this.x);
            }
            r69Var.layout(measuredWidth5, M5, r69Var.getMeasuredWidth() + measuredWidth5, r69Var.getMeasuredHeight() + M5);
        }
        ImageView imageView = this.h;
        if (imageView.getVisibility() == 0) {
            int M6 = gl.M(1.0f) + ((i8 - imageView.getMeasuredHeight()) / 2);
            if (ue6.a0) {
                measuredWidth4 = gl.M(23.0f);
            } else {
                measuredWidth4 = (i9 - imageView.getMeasuredWidth()) - gl.M(23.0f);
            }
            imageView.layout(measuredWidth4, M6, imageView.getMeasuredWidth() + measuredWidth4, imageView.getMeasuredHeight() + M6);
        }
        Switch r9 = this.f;
        if (r9 != null && r9.getVisibility() == 0) {
            int measuredHeight = (i8 - this.f.getMeasuredHeight()) / 2;
            if (ue6.a0) {
                measuredWidth3 = gl.M(22.0f);
            } else {
                measuredWidth3 = (i9 - this.f.getMeasuredWidth()) - gl.M(22.0f);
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
        int M = gl.M(this.w);
        int i7 = this.M;
        hn hnVar = this.c;
        if (i7 != 0 && i7 != size && (charSequence = this.R) != null) {
            hnVar.c(TextUtils.ellipsize(charSequence, hnVar.getPaint(), gl.q.x / 2.5f, TextUtils.TruncateAt.END), false, true);
        }
        this.M = size;
        boolean z = this.E;
        byte b = this.n;
        ara araVar = this.b;
        ara araVar2 = this.d;
        ara araVar3 = this.a;
        if (z) {
            araVar3.measure(vo8.f(b + 71, size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(gl.M(20.0f), 1073741824));
            araVar.measure(vo8.f(this.n + 71, size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(gl.M(20.0f), 1073741824));
            int M2 = (size - gl.M(this.n + 103)) - araVar3.getTextWidth();
            if (ue6.a0) {
                i5 = Integer.MIN_VALUE;
            } else {
                i5 = 1073741824;
            }
            hnVar.measure(View.MeasureSpec.makeMeasureSpec(M2, i5), View.MeasureSpec.makeMeasureSpec(gl.M(20.0f), 1073741824));
            int M3 = (size - gl.M(this.n + 103)) - araVar3.getTextWidth();
            if (ue6.a0) {
                i6 = Integer.MIN_VALUE;
            } else {
                i6 = 1073741824;
            }
            araVar2.measure(View.MeasureSpec.makeMeasureSpec(M3, i6), View.MeasureSpec.makeMeasureSpec(gl.M(20.0f), 1073741824));
        } else {
            int M4 = size - gl.M(b);
            if (ue6.a0) {
                i3 = Integer.MIN_VALUE;
            } else {
                i3 = 1073741824;
            }
            hnVar.measure(View.MeasureSpec.makeMeasureSpec(M4, i3), View.MeasureSpec.makeMeasureSpec(gl.M(20.0f), 1073741824));
            int M5 = size - gl.M(this.n);
            if (ue6.a0) {
                i4 = Integer.MIN_VALUE;
            } else {
                i4 = 1073741824;
            }
            araVar2.measure(View.MeasureSpec.makeMeasureSpec(M5, i4), View.MeasureSpec.makeMeasureSpec(gl.M(20.0f), 1073741824));
            int max = Math.max(hnVar.d(), araVar2.getTextWidth());
            araVar3.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, (size - gl.M(this.n + 71)) - max), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(gl.M(20.0f), 1073741824));
            araVar.measure(View.MeasureSpec.makeMeasureSpec((size - gl.M(this.n + 71)) - max, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(gl.M(20.0f), 1073741824));
        }
        r69 r69Var = this.e;
        if (r69Var.getVisibility() == 0) {
            r69Var.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(M, Integer.MIN_VALUE));
        }
        ImageView imageView = this.h;
        if (imageView.getVisibility() == 0) {
            imageView.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(M, Integer.MIN_VALUE));
        }
        Switch r0 = this.f;
        if (r0 != null) {
            r0.measure(View.MeasureSpec.makeMeasureSpec(gl.M(37.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(20.0f), 1073741824));
        }
        setMeasuredDimension(size, M + (this.r ? 1 : 0));
    }

    public final void p(CharSequence charSequence, Drawable drawable, boolean z) {
        this.s = c(false);
        this.x = 18;
        ara araVar = this.a;
        araVar.l(charSequence, false);
        araVar.i(null);
        this.R = null;
        hn hnVar = this.c;
        hnVar.c(null, false, true);
        r69 r69Var = this.e;
        r69Var.setColorFilter((ColorFilter) null);
        if (drawable instanceof o69) {
            r69Var.setAnimation((o69) drawable);
        } else {
            r69Var.setImageDrawable(drawable);
        }
        r69Var.setVisibility(0);
        hnVar.setVisibility(8);
        this.h.setVisibility(8);
        r69Var.setPadding(0, gl.M(6.0f), 0, 0);
        this.r = z;
        setWillNotDraw(!z);
        tl tlVar = this.L;
        if (tlVar != null) {
            tlVar.g(null, false);
        }
    }

    public final void q(CharSequence charSequence, CharSequence charSequence2, boolean z, boolean z2) {
        CharSequence ellipsize;
        this.x = getDefaultImageLeft();
        this.s = c(false);
        ara araVar = this.a;
        araVar.l(charSequence, false);
        araVar.i(null);
        this.R = charSequence2;
        hn hnVar = this.c;
        if (charSequence2 == null) {
            ellipsize = null;
        } else {
            ellipsize = TextUtils.ellipsize(charSequence2, hnVar.getPaint(), gl.q.x / 2.5f, TextUtils.TruncateAt.END);
        }
        hnVar.c(ellipsize, z, true);
        hnVar.setVisibility(0);
        this.d.setVisibility(8);
        this.e.setVisibility(8);
        this.h.setVisibility(8);
        this.r = z2;
        setWillNotDraw(!z2);
        Switch r7 = this.f;
        if (r7 != null) {
            r7.setVisibility(8);
        }
        tl tlVar = this.L;
        if (tlVar != null) {
            tlVar.g(null, false);
        }
    }

    public final void r(String str, String str2, boolean z, int i, int i2, int i3, boolean z2) {
        this.x = getDefaultImageLeft();
        this.s = c(false);
        ara araVar = this.a;
        araVar.l(str, false);
        araVar.i(null);
        this.R = str2;
        hn hnVar = this.c;
        hnVar.c(TextUtils.ellipsize(str2, hnVar.getPaint(), gl.q.x / 2.5f, TextUtils.TruncateAt.END), z, true);
        hnVar.setVisibility(0);
        this.d.setVisibility(8);
        f(i2, i3, i);
        this.h.setVisibility(8);
        this.r = z2;
        setWillNotDraw(!z2);
        Switch r7 = this.f;
        if (r7 != null) {
            r7.setVisibility(8);
        }
        tl tlVar = this.L;
        if (tlVar != null) {
            tlVar.g(null, false);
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
        ara araVar = this.b;
        if (!isEmpty) {
            araVar.setVisibility(0);
            araVar.l(charSequence, false);
            return;
        }
        araVar.setVisibility(8);
    }

    public void setTextColor(int i) {
        this.N = false;
        this.a.setTextColor(i);
    }

    public void setValueSticker(String str) {
        if (this.L == null) {
            tl tlVar = new tl(gl.M(30.0f), this);
            this.L = tlVar;
            if (this.G) {
                tlVar.a();
            }
        }
        ImageReceiver imageReceiver = new ImageReceiver(this);
        if (isAttachedToWindow()) {
            imageReceiver.I();
        }
        addOnAttachStateChangeListener(new rl8(imageReceiver, (byte) 1));
        imageReceiver.e0(str, "30_30", null, null, 0L);
        this.L.g(new jj5(imageReceiver, (byte) 7), true);
        invalidate();
    }

    public final void t(CharSequence charSequence, CharSequence charSequence2, Drawable drawable, boolean z) {
        this.s = c(false);
        this.x = 18;
        ara araVar = this.a;
        araVar.l(charSequence, false);
        araVar.i(null);
        this.R = charSequence2;
        hn hnVar = this.c;
        hnVar.c(charSequence2, false, true);
        r69 r69Var = this.e;
        r69Var.setColorFilter((ColorFilter) null);
        if (drawable instanceof o69) {
            r69Var.setAnimation((o69) drawable);
        } else {
            r69Var.setImageDrawable(drawable);
        }
        r69Var.setVisibility(0);
        hnVar.setVisibility(0);
        this.h.setVisibility(8);
        r69Var.setPadding(0, gl.M(6.0f), 0, 0);
        this.r = z;
        setWillNotDraw(!z);
        tl tlVar = this.L;
        if (tlVar != null) {
            tlVar.g(null, false);
        }
    }

    public final void u(CharSequence charSequence, CharSequence charSequence2, boolean z, int i, boolean z2) {
        this.x = getDefaultImageLeft();
        this.s = c(false);
        ara araVar = this.a;
        araVar.l(charSequence, false);
        araVar.i(null);
        r69 r69Var = this.e;
        r69Var.setVisibility(0);
        hn hnVar = this.c;
        if (charSequence2 != null) {
            float h = kj5.h(charSequence, araVar.getTextPaint());
            this.R = charSequence2;
            hnVar.c(TextUtils.ellipsize(charSequence2, hnVar.getPaint(), (int) Math.max(1.0f, gl.q.x - ((h + gl.M(this.s)) + gl.M(16.0f))), TextUtils.TruncateAt.END), z, true);
        } else {
            hnVar.c("", z, true);
        }
        hnVar.setVisibility(0);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        r69Var.setTranslationX(0.0f);
        r69Var.setTranslationY(0.0f);
        r69Var.setPadding(0, gl.M(7.0f), 0, 0);
        r69Var.setImageResource(i);
        this.r = z2;
        setWillNotDraw(!z2);
        Switch r9 = this.f;
        if (r9 != null) {
            r9.setVisibility(8);
        }
        tl tlVar = this.L;
        if (tlVar != null) {
            tlVar.g(null, false);
        }
    }

    @Override
    public final void updateColors() {
        vsb vsbVar = this.F;
        if (!this.N && !this.O) {
            try {
                int v0 = zsb.v0(zsb.y6, vsbVar);
                int v02 = zsb.v0(zsb.I6, vsbVar);
                int e = e(v0);
                int e2 = e(v02);
                if (e == v0 && e2 == v02) {
                    return;
                }
                this.b.setTextColor(e);
                this.c.setTextColor(e2);
                this.d.setTextColor(e2);
                return;
            } catch (Exception e3) {
                zd4.g(e3, true);
                return;
            }
        }
        try {
            a();
        } catch (Exception e4) {
            zd4.g(e4, true);
        }
    }

    public final void v(CharSequence charSequence, Drawable drawable, boolean z) {
        this.x = getDefaultImageLeft();
        this.s = c(false);
        ara araVar = this.a;
        araVar.l(charSequence, false);
        araVar.i(null);
        this.R = null;
        hn hnVar = this.c;
        hnVar.c(null, false, true);
        ImageView imageView = this.h;
        imageView.setVisibility(0);
        imageView.setImageDrawable(drawable);
        hnVar.setVisibility(8);
        this.d.setVisibility(8);
        r69 r69Var = this.e;
        r69Var.setVisibility(8);
        r69Var.setPadding(0, gl.M(7.0f), 0, 0);
        this.r = z;
        setWillNotDraw(!z);
        Switch r7 = this.f;
        if (r7 != null) {
            r7.setVisibility(8);
        }
        tl tlVar = this.L;
        if (tlVar != null) {
            tlVar.g(null, false);
        }
    }

    public final void w(CharSequence charSequence, boolean z) {
        CharSequence ellipsize;
        hn hnVar = this.c;
        if (charSequence == null) {
            ellipsize = "";
        } else {
            this.R = charSequence;
            ellipsize = TextUtils.ellipsize(charSequence, hnVar.getPaint(), gl.q.x / 2.5f, TextUtils.TruncateAt.END);
        }
        hnVar.c(ellipsize, z, true);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public int e(int i) {
        return i;
    }

    public void setValueSticker(TLRPC.Document document) {
        if (this.L == null) {
            tl tlVar = new tl(gl.M(30.0f), this);
            this.L = tlVar;
            if (this.G) {
                tlVar.a();
            }
        }
        this.L.h(document, 1, true);
        invalidate();
    }

    public spb(Context context, vsb vsbVar) {
        this(20, vsbVar, context, false, false);
    }

    public spb(int i, Context context, boolean z) {
        this(i, null, context, z, false);
    }

    public spb(Context context) {
        this(20, null, context, false, false);
    }
}
