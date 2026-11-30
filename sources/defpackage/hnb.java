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
public class hnb extends FrameLayout implements hqb {
    public static final int W = 0;
    public boolean E;
    public final kqb F;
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
    public final qoa a;
    public final qoa b;
    public final hn c;
    public final qoa d;
    public final m49 e;
    public Switch f;
    public final ImageView h;
    public byte n;
    public boolean r;
    public int s;
    public byte w;
    public int x;
    public boolean y;

    public hnb(int i, kqb kqbVar, Context context, boolean z, boolean z2) {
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
        this.F = kqbVar;
        this.n = i;
        qoa qoaVar = new qoa(context);
        this.a = qoaVar;
        if (z) {
            i2 = pqb.j5;
        } else {
            i2 = pqb.G6;
        }
        nrb.W(qoaVar, i2, kqbVar);
        qoaVar.setTextSize(16);
        if (sc6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        qoaVar.setGravity(i3);
        qoaVar.setImportantForAccessibility(2);
        addView(qoaVar, que.c(-1.0f, -2));
        qoa qoaVar2 = new qoa(context);
        this.b = qoaVar2;
        if (z) {
            i4 = pqb.p5;
        } else {
            i4 = pqb.y6;
        }
        nrb.W(qoaVar2, i4, kqbVar);
        qoaVar2.setTextSize(13);
        if (sc6.a0) {
            i5 = 5;
        } else {
            i5 = 3;
        }
        qoaVar2.setGravity(i5);
        qoaVar2.setImportantForAccessibility(2);
        addView(qoaVar2, que.c(-1.0f, -2));
        hn hnVar = new hn(context, false, true, true);
        this.c = hnVar;
        if (z) {
            i6 = pqb.n5;
        } else {
            i6 = pqb.I6;
        }
        nrb.U(hnVar, i6, kqbVar);
        hnVar.setPadding(0, gl.M(18.0f), 0, gl.M(18.0f));
        hnVar.setTextSize(gl.M(16.0f));
        if (sc6.a0) {
            i7 = 3;
        } else {
            i7 = 5;
        }
        hnVar.setGravity(i7);
        hnVar.setImportantForAccessibility(2);
        hnVar.setTranslationY(gl.M(-2.0f));
        addView(hnVar);
        qoa qoaVar3 = new qoa(context);
        this.d = qoaVar3;
        Boolean bool = Boolean.FALSE;
        if (!qoaVar3.Q) {
            qoaVar3.o0 = true;
            qoaVar3.q0 = bool;
            qoaVar3.m();
            qoaVar3.b();
        }
        qoaVar3.r0 = 18;
        qoaVar3.m();
        if (z) {
            i8 = pqb.n5;
        } else {
            i8 = pqb.I6;
        }
        nrb.W(qoaVar3, i8, kqbVar);
        if (sc6.a0) {
            i9 = 3;
        } else {
            i9 = 5;
        }
        qoaVar3.setGravity(i9);
        qoaVar3.setTextSize(16);
        qoaVar3.setImportantForAccessibility(2);
        qoaVar3.setVisibility(8);
        addView(qoaVar3);
        ?? imageView = new ImageView(context);
        this.e = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        if (z) {
            i10 = pqb.J5;
        } else {
            i10 = pqb.m6;
        }
        nrb.s(imageView, i10, kqbVar, PorterDuff.Mode.SRC_IN);
        addView(imageView);
        ImageView imageView2 = new ImageView(context);
        this.h = imageView2;
        imageView2.setScaleType(scaleType);
        addView(imageView2);
        if (z2) {
            Switch r3 = new Switch(context, kqbVar);
            this.f = r3;
            int i11 = pqb.M6;
            int i12 = pqb.N6;
            int i13 = pqb.d6;
            r3.d(i11, i12, i13, i13);
            addView(this.f, que.d(37, 20.0f, (sc6.a0 ? 3 : 5) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
        }
        setFocusable(true);
    }

    public static SpannableStringBuilder b(String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        spannableStringBuilder.append((CharSequence) "  d");
        ig4 ig4Var = new ig4();
        ig4Var.f = pqb.w0(null, pqb.Ck, false);
        ig4Var.n = false;
        spannableStringBuilder.setSpan(ig4Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
        return spannableStringBuilder;
    }

    public final void a() {
        int i;
        qoa qoaVar = this.a;
        if (qoaVar.getTag() instanceof Integer) {
            i = ((Integer) qoaVar.getTag()).intValue();
        } else {
            i = pqb.G6;
        }
        kqb kqbVar = this.F;
        int v0 = pqb.v0(i, kqbVar);
        if (i != pqb.j5 && i != pqb.G6) {
            v0 = e(v0);
        }
        if (this.N) {
            qoaVar.setTextColor(v0);
        }
        if (this.O) {
            m49 m49Var = this.e;
            if (m49Var.getTag() instanceof Integer) {
                int intValue = ((Integer) m49Var.getTag()).intValue();
                int v02 = pqb.v0(intValue, kqbVar);
                if (intValue != pqb.J5 && intValue != pqb.m6) {
                    v02 = e(v02);
                }
                if (v02 != this.P || m49Var.getColorFilter() != this.Q) {
                    this.P = v02;
                    PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(v02, PorterDuff.Mode.SRC_IN);
                    this.Q = porterDuffColorFilter;
                    m49Var.setColorFilter(porterDuffColorFilter);
                }
            }
        }
        this.b.setTextColor(e(pqb.v0(pqb.y6, kqbVar)));
        int i2 = pqb.I6;
        this.c.setTextColor(e(pqb.v0(i2, kqbVar)));
        this.d.setTextColor(e(pqb.v0(i2, kqbVar)));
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
                paint.setColor(pqb.v0(pqb.O5, this.F));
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
            if (sc6.a0) {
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
        m49 m49Var = this.e;
        m49Var.setVisibility(0);
        m49Var.setPadding(gl.M(2.0f), gl.M(2.0f), gl.M(2.0f), gl.M(2.0f));
        if (sc6.a0) {
            f = 0.0f;
        } else {
            f = -3.0f;
        }
        m49Var.setTranslationX(gl.M(f));
        m49Var.setImageResource(i3);
        this.O = false;
        m49Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        kqb kqbVar = this.F;
        if (kqbVar != null) {
            o = kqbVar.a();
        } else {
            o = pqb.I.o();
        }
        u67 u67Var = new u67((byte) 1);
        u67Var.b(i, i2);
        u67Var.b = o;
        m49Var.setBackground(u67Var);
    }

    public final void g(int i, int i2) {
        kqb kqbVar = this.F;
        int v0 = pqb.v0(i2, kqbVar);
        qoa qoaVar = this.a;
        qoaVar.setTextColor(v0);
        qoaVar.setTag(Integer.valueOf(i2));
        this.N = true;
        if (i >= 0) {
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(pqb.v0(i, kqbVar), PorterDuff.Mode.SRC_IN);
            m49 m49Var = this.e;
            m49Var.setColorFilter(porterDuffColorFilter);
            m49Var.setTag(Integer.valueOf(i));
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

    public m49 getImageView() {
        return this.e;
    }

    public qoa getTextView() {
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
        qoa qoaVar = this.a;
        if (i <= 0) {
            qoaVar.i(null);
            return;
        }
        qoaVar.i(new gc(i, this.F, getContext(), false));
        qoaVar.setDrawablePadding(gl.M(6.0f));
    }

    public final void k(CharSequence charSequence, boolean z) {
        this.x = getDefaultImageLeft();
        qoa qoaVar = this.a;
        qoaVar.l(charSequence, false);
        qoaVar.i(null);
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
        qoa qoaVar = this.a;
        qoaVar.l(charSequence, false);
        qoaVar.i(null);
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
        qoa qoaVar = this.a;
        qoaVar.l(str, false);
        qoaVar.i(null);
        this.c.setVisibility(8);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        f(i2, i2, i);
        if (this.f == null) {
            Switch r11 = new Switch(getContext(), this.F);
            this.f = r11;
            int i4 = pqb.M6;
            int i5 = pqb.N6;
            int i6 = pqb.d6;
            r11.d(i4, i5, i6, i6);
            Switch r112 = this.f;
            if (sc6.a0) {
                i3 = 3;
            } else {
                i3 = 5;
            }
            addView(r112, que.d(37, 20.0f, i3 | 16, 22.0f, 0.0f, 22.0f, 0.0f));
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
        qoa qoaVar = this.a;
        qoaVar.l(str, false);
        qoaVar.i(null);
        this.c.setVisibility(8);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        Switch r1 = this.f;
        if (r1 != null) {
            r1.setVisibility(0);
            this.f.c(z, false);
        }
        m49 m49Var = this.e;
        m49Var.setVisibility(0);
        m49Var.setPadding(0, gl.M(7.0f), 0, 0);
        m49Var.setImageResource(i);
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
        qoa qoaVar = this.a;
        qoaVar.l(charSequence, false);
        qoaVar.i(null);
        this.R = null;
        hn hnVar = this.c;
        hnVar.c(null, false, true);
        m49 m49Var = this.e;
        m49Var.setImageResource(i);
        m49Var.setVisibility(0);
        hnVar.setVisibility(8);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        m49Var.setPadding(0, gl.M(7.0f), 0, 0);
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
            kqb kqbVar = this.F;
            if (kqbVar != null) {
                paint = kqbVar.d("paintDivider");
            } else {
                paint = null;
            }
            if (paint == null) {
                paint = pqb.j0;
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
            if (sc6.a0) {
                f = 0.0f;
            } else {
                f = M;
            }
            float f2 = f;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (!sc6.a0) {
                M = 0;
            }
            canvas.drawLine(f2, measuredHeight, measuredWidth - M, getMeasuredHeight() - 1, paint2);
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        qoa qoaVar = this.a;
        CharSequence text = qoaVar.getText();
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
            sb.append(qoaVar.getText());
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
        qoa qoaVar = this.d;
        int textHeight = qoaVar.getTextHeight();
        hn hnVar = this.c;
        int max = ((i8 - Math.max(textHeight, hnVar.getTextHeight())) / 2) + 1;
        if (sc6.a0) {
            measuredWidth = gl.M(this.n - 6);
        } else {
            measuredWidth = (i9 - hnVar.getMeasuredWidth()) - gl.M(this.n - 6);
        }
        if (this.E && !sc6.a0) {
            measuredWidth = (i9 - hnVar.getMeasuredWidth()) - gl.M(this.n);
        }
        hnVar.layout(measuredWidth, max, hnVar.getMeasuredWidth() + measuredWidth, hnVar.getMeasuredHeight() + max);
        if (sc6.a0) {
            measuredWidth2 = gl.M(this.n - 6);
        } else {
            measuredWidth2 = (i9 - qoaVar.getMeasuredWidth()) - gl.M(this.n - 6);
        }
        qoaVar.layout(measuredWidth2, max, qoaVar.getMeasuredWidth() + measuredWidth2, qoaVar.getMeasuredHeight() + max);
        boolean z2 = sc6.a0;
        m49 m49Var = this.e;
        qoa qoaVar2 = this.a;
        if (z2) {
            int measuredWidth6 = getMeasuredWidth() - qoaVar2.getMeasuredWidth();
            if (m49Var.getVisibility() == 0) {
                i7 = this.s;
            } else {
                i7 = this.n;
            }
            M = measuredWidth6 - gl.M(i7);
        } else {
            if (m49Var.getVisibility() == 0) {
                i5 = this.s;
            } else {
                i5 = this.n;
            }
            M = gl.M(i5);
        }
        qoa qoaVar3 = this.b;
        if (qoaVar3.getVisibility() == 0) {
            if (this.w > 50) {
                i6 = 4;
            } else {
                i6 = 2;
            }
            float f2 = i6;
            int M2 = gl.M(1.0f) + km8.D(f2, (i8 - qoaVar2.getTextHeight()) - qoaVar3.getTextHeight(), 2);
            qoaVar2.layout(M, M2, qoaVar2.getMeasuredWidth() + M, qoaVar2.getMeasuredHeight() + M2);
            int M3 = gl.M(f2) + qoaVar2.getTextHeight() + M2;
            qoaVar3.layout(M, M3, qoaVar3.getMeasuredWidth() + M, qoaVar3.getMeasuredHeight() + M3);
        } else {
            int M4 = gl.M(1.0f) + ((i8 - qoaVar2.getTextHeight()) / 2);
            qoaVar2.layout(M, M4, qoaVar2.getMeasuredWidth() + M, qoaVar2.getMeasuredHeight() + M4);
        }
        if (m49Var.getVisibility() == 0) {
            if (this.w > 50) {
                f = 0.0f;
            } else {
                f = 2.0f;
            }
            int M5 = gl.M(1.0f) + ((((i8 - m49Var.getMeasuredHeight()) / 2) + gl.M(f)) - m49Var.getPaddingTop());
            if (!sc6.a0) {
                measuredWidth5 = gl.M(this.x);
            } else {
                measuredWidth5 = (i9 - m49Var.getMeasuredWidth()) - gl.M(this.x);
            }
            m49Var.layout(measuredWidth5, M5, m49Var.getMeasuredWidth() + measuredWidth5, m49Var.getMeasuredHeight() + M5);
        }
        ImageView imageView = this.h;
        if (imageView.getVisibility() == 0) {
            int M6 = gl.M(1.0f) + ((i8 - imageView.getMeasuredHeight()) / 2);
            if (sc6.a0) {
                measuredWidth4 = gl.M(23.0f);
            } else {
                measuredWidth4 = (i9 - imageView.getMeasuredWidth()) - gl.M(23.0f);
            }
            imageView.layout(measuredWidth4, M6, imageView.getMeasuredWidth() + measuredWidth4, imageView.getMeasuredHeight() + M6);
        }
        Switch r9 = this.f;
        if (r9 != null && r9.getVisibility() == 0) {
            int measuredHeight = (i8 - this.f.getMeasuredHeight()) / 2;
            if (sc6.a0) {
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
        qoa qoaVar = this.b;
        qoa qoaVar2 = this.d;
        qoa qoaVar3 = this.a;
        if (z) {
            qoaVar3.measure(km8.f(b + 71, size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(gl.M(20.0f), 1073741824));
            qoaVar.measure(km8.f(this.n + 71, size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(gl.M(20.0f), 1073741824));
            int M2 = (size - gl.M(this.n + 103)) - qoaVar3.getTextWidth();
            if (sc6.a0) {
                i5 = Integer.MIN_VALUE;
            } else {
                i5 = 1073741824;
            }
            hnVar.measure(View.MeasureSpec.makeMeasureSpec(M2, i5), View.MeasureSpec.makeMeasureSpec(gl.M(20.0f), 1073741824));
            int M3 = (size - gl.M(this.n + 103)) - qoaVar3.getTextWidth();
            if (sc6.a0) {
                i6 = Integer.MIN_VALUE;
            } else {
                i6 = 1073741824;
            }
            qoaVar2.measure(View.MeasureSpec.makeMeasureSpec(M3, i6), View.MeasureSpec.makeMeasureSpec(gl.M(20.0f), 1073741824));
        } else {
            int M4 = size - gl.M(b);
            if (sc6.a0) {
                i3 = Integer.MIN_VALUE;
            } else {
                i3 = 1073741824;
            }
            hnVar.measure(View.MeasureSpec.makeMeasureSpec(M4, i3), View.MeasureSpec.makeMeasureSpec(gl.M(20.0f), 1073741824));
            int M5 = size - gl.M(this.n);
            if (sc6.a0) {
                i4 = Integer.MIN_VALUE;
            } else {
                i4 = 1073741824;
            }
            qoaVar2.measure(View.MeasureSpec.makeMeasureSpec(M5, i4), View.MeasureSpec.makeMeasureSpec(gl.M(20.0f), 1073741824));
            int max = Math.max(hnVar.d(), qoaVar2.getTextWidth());
            qoaVar3.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, (size - gl.M(this.n + 71)) - max), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(gl.M(20.0f), 1073741824));
            qoaVar.measure(View.MeasureSpec.makeMeasureSpec((size - gl.M(this.n + 71)) - max, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(gl.M(20.0f), 1073741824));
        }
        m49 m49Var = this.e;
        if (m49Var.getVisibility() == 0) {
            m49Var.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(M, Integer.MIN_VALUE));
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
        qoa qoaVar = this.a;
        qoaVar.l(charSequence, false);
        qoaVar.i(null);
        this.R = null;
        hn hnVar = this.c;
        hnVar.c(null, false, true);
        m49 m49Var = this.e;
        m49Var.setColorFilter((ColorFilter) null);
        if (drawable instanceof j49) {
            m49Var.setAnimation((j49) drawable);
        } else {
            m49Var.setImageDrawable(drawable);
        }
        m49Var.setVisibility(0);
        hnVar.setVisibility(8);
        this.h.setVisibility(8);
        m49Var.setPadding(0, gl.M(6.0f), 0, 0);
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
        qoa qoaVar = this.a;
        qoaVar.l(charSequence, false);
        qoaVar.i(null);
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
        qoa qoaVar = this.a;
        qoaVar.l(str, false);
        qoaVar.i(null);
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
        qoa qoaVar = this.b;
        if (!isEmpty) {
            qoaVar.setVisibility(0);
            qoaVar.l(charSequence, false);
            return;
        }
        qoaVar.setVisibility(8);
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
        addOnAttachStateChangeListener(new hj8(imageReceiver, (byte) 1));
        imageReceiver.e0(str, "30_30", null, null, 0L);
        this.L.g(new ih5(imageReceiver, (byte) 7), true);
        invalidate();
    }

    public final void t(CharSequence charSequence, CharSequence charSequence2, Drawable drawable, boolean z) {
        this.s = c(false);
        this.x = 18;
        qoa qoaVar = this.a;
        qoaVar.l(charSequence, false);
        qoaVar.i(null);
        this.R = charSequence2;
        hn hnVar = this.c;
        hnVar.c(charSequence2, false, true);
        m49 m49Var = this.e;
        m49Var.setColorFilter((ColorFilter) null);
        if (drawable instanceof j49) {
            m49Var.setAnimation((j49) drawable);
        } else {
            m49Var.setImageDrawable(drawable);
        }
        m49Var.setVisibility(0);
        hnVar.setVisibility(0);
        this.h.setVisibility(8);
        m49Var.setPadding(0, gl.M(6.0f), 0, 0);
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
        qoa qoaVar = this.a;
        qoaVar.l(charSequence, false);
        qoaVar.i(null);
        m49 m49Var = this.e;
        m49Var.setVisibility(0);
        hn hnVar = this.c;
        if (charSequence2 != null) {
            float h = jh5.h(charSequence, qoaVar.getTextPaint());
            this.R = charSequence2;
            hnVar.c(TextUtils.ellipsize(charSequence2, hnVar.getPaint(), (int) Math.max(1.0f, gl.q.x - ((h + gl.M(this.s)) + gl.M(16.0f))), TextUtils.TruncateAt.END), z, true);
        } else {
            hnVar.c("", z, true);
        }
        hnVar.setVisibility(0);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        m49Var.setTranslationX(0.0f);
        m49Var.setTranslationY(0.0f);
        m49Var.setPadding(0, gl.M(7.0f), 0, 0);
        m49Var.setImageResource(i);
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
        kqb kqbVar = this.F;
        if (!this.N && !this.O) {
            try {
                int v0 = pqb.v0(pqb.y6, kqbVar);
                int v02 = pqb.v0(pqb.I6, kqbVar);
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
                yc4.g(e3, true);
                return;
            }
        }
        try {
            a();
        } catch (Exception e4) {
            yc4.g(e4, true);
        }
    }

    public final void v(CharSequence charSequence, Drawable drawable, boolean z) {
        this.x = getDefaultImageLeft();
        this.s = c(false);
        qoa qoaVar = this.a;
        qoaVar.l(charSequence, false);
        qoaVar.i(null);
        this.R = null;
        hn hnVar = this.c;
        hnVar.c(null, false, true);
        ImageView imageView = this.h;
        imageView.setVisibility(0);
        imageView.setImageDrawable(drawable);
        hnVar.setVisibility(8);
        this.d.setVisibility(8);
        m49 m49Var = this.e;
        m49Var.setVisibility(8);
        m49Var.setPadding(0, gl.M(7.0f), 0, 0);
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

    public hnb(Context context, kqb kqbVar) {
        this(20, kqbVar, context, false, false);
    }

    public hnb(int i, Context context, boolean z) {
        this(i, null, context, z, false);
    }

    public hnb(Context context) {
        this(20, null, context, false, false);
    }
}
