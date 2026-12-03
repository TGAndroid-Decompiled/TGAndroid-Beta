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
public class pqb extends FrameLayout implements otb {
    public static final int W = 0;
    public boolean E;
    public final rtb F;
    public boolean G;
    public byte H;
    public boolean I;
    public float J;
    public float K;
    public bm L;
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
    public final tra a;
    public final tra b;
    public final un c;
    public final tra d;
    public final n79 e;
    public Switch f;
    public final ImageView h;
    public byte n;
    public boolean r;
    public int s;
    public byte w;
    public int x;
    public boolean y;

    public pqb(int i, rtb rtbVar, Context context, boolean z, boolean z2) {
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
        this.F = rtbVar;
        this.n = i;
        tra traVar = new tra(context);
        this.a = traVar;
        if (z) {
            i2 = wtb.j5;
        } else {
            i2 = wtb.G6;
        }
        uub.W(traVar, i2, rtbVar);
        traVar.setTextSize(16);
        if (of6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        traVar.setGravity(i3);
        traVar.setImportantForAccessibility(2);
        addView(traVar, sye.c(-1.0f, -2));
        tra traVar2 = new tra(context);
        this.b = traVar2;
        if (z) {
            i4 = wtb.p5;
        } else {
            i4 = wtb.y6;
        }
        uub.W(traVar2, i4, rtbVar);
        traVar2.setTextSize(13);
        if (of6.a0) {
            i5 = 5;
        } else {
            i5 = 3;
        }
        traVar2.setGravity(i5);
        traVar2.setImportantForAccessibility(2);
        addView(traVar2, sye.c(-1.0f, -2));
        un unVar = new un(context, false, true, true);
        this.c = unVar;
        if (z) {
            i6 = wtb.n5;
        } else {
            i6 = wtb.I6;
        }
        uub.U(unVar, i6, rtbVar);
        unVar.setPadding(0, ol.M(18.0f), 0, ol.M(18.0f));
        unVar.setTextSize(ol.M(16.0f));
        if (of6.a0) {
            i7 = 3;
        } else {
            i7 = 5;
        }
        unVar.setGravity(i7);
        unVar.setImportantForAccessibility(2);
        unVar.setTranslationY(ol.M(-2.0f));
        addView(unVar);
        tra traVar3 = new tra(context);
        this.d = traVar3;
        Boolean bool = Boolean.FALSE;
        if (!traVar3.Q) {
            traVar3.o0 = true;
            traVar3.q0 = bool;
            traVar3.m();
            traVar3.b();
        }
        traVar3.r0 = 18;
        traVar3.m();
        if (z) {
            i8 = wtb.n5;
        } else {
            i8 = wtb.I6;
        }
        uub.W(traVar3, i8, rtbVar);
        if (of6.a0) {
            i9 = 3;
        } else {
            i9 = 5;
        }
        traVar3.setGravity(i9);
        traVar3.setTextSize(16);
        traVar3.setImportantForAccessibility(2);
        traVar3.setVisibility(8);
        addView(traVar3);
        ?? imageView = new ImageView(context);
        this.e = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        if (z) {
            i10 = wtb.J5;
        } else {
            i10 = wtb.m6;
        }
        uub.s(imageView, i10, rtbVar, PorterDuff.Mode.SRC_IN);
        addView(imageView);
        ImageView imageView2 = new ImageView(context);
        this.h = imageView2;
        imageView2.setScaleType(scaleType);
        addView(imageView2);
        if (z2) {
            Switch r3 = new Switch(context, rtbVar);
            this.f = r3;
            int i11 = wtb.M6;
            int i12 = wtb.N6;
            int i13 = wtb.d6;
            r3.d(i11, i12, i13, i13);
            addView(this.f, sye.d(37, 20.0f, (of6.a0 ? 3 : 5) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
        }
        setFocusable(true);
    }

    public static SpannableStringBuilder b(String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        spannableStringBuilder.append((CharSequence) "  d");
        ei4 ei4Var = new ei4();
        ei4Var.f = wtb.w0(null, wtb.Ck, false);
        ei4Var.n = false;
        spannableStringBuilder.setSpan(ei4Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
        return spannableStringBuilder;
    }

    public final void a() {
        int i;
        tra traVar = this.a;
        if (traVar.getTag() instanceof Integer) {
            i = ((Integer) traVar.getTag()).intValue();
        } else {
            i = wtb.G6;
        }
        rtb rtbVar = this.F;
        int v0 = wtb.v0(i, rtbVar);
        if (i != wtb.j5 && i != wtb.G6) {
            v0 = e(v0);
        }
        if (this.N) {
            traVar.setTextColor(v0);
        }
        if (this.O) {
            n79 n79Var = this.e;
            if (n79Var.getTag() instanceof Integer) {
                int intValue = ((Integer) n79Var.getTag()).intValue();
                int v02 = wtb.v0(intValue, rtbVar);
                if (intValue != wtb.J5 && intValue != wtb.m6) {
                    v02 = e(v02);
                }
                if (v02 != this.P || n79Var.getColorFilter() != this.Q) {
                    this.P = v02;
                    PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(v02, PorterDuff.Mode.SRC_IN);
                    this.Q = porterDuffColorFilter;
                    n79Var.setColorFilter(porterDuffColorFilter);
                }
            }
        }
        this.b.setTextColor(e(wtb.v0(wtb.y6, rtbVar)));
        int i2 = wtb.I6;
        this.c.setTextColor(e(wtb.v0(i2, rtbVar)));
        this.d.setTextColor(e(wtb.v0(i2, rtbVar)));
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
                paint.setColor(wtb.v0(wtb.O5, this.F));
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
            RectF rectF = ol.P;
            rectF.set((getMeasuredWidth() - ol.M(21.0f)) - ol.M(this.H), measuredHeight - ol.M(3.0f), getMeasuredWidth() - ol.M(21.0f), ol.M(3.0f) + measuredHeight);
            if (of6.a0) {
                rectF.left = getMeasuredWidth() - rectF.left;
                rectF.right = getMeasuredWidth() - rectF.right;
            }
            canvas.drawRoundRect(rectF, ol.M(3.0f), ol.M(3.0f), this.T);
            invalidate();
        }
        float f8 = 1.0f - this.K;
        bm bmVar = this.L;
        if (bmVar == null) {
            e = 1.0f;
        } else {
            e = 1.0f - bmVar.e();
        }
        float f9 = f8 * e;
        if (isEnabled()) {
            f2 = 1.0f;
        } else {
            f2 = 0.5f;
        }
        this.c.setAlpha(f9 * f2);
        float f10 = 1.0f - this.K;
        bm bmVar2 = this.L;
        if (bmVar2 == null) {
            e2 = 1.0f;
        } else {
            e2 = 1.0f - bmVar2.e();
        }
        float f11 = f10 * e2;
        if (!isEnabled()) {
            f3 = 0.5f;
        }
        this.d.setAlpha(f11 * f3);
        super.dispatchDraw(canvas);
        bm bmVar3 = this.L;
        if (bmVar3 != null) {
            bmVar3.setBounds((getWidth() - this.L.s) - ol.M(18.0f), (getHeight() - this.L.s) / 2, getWidth() - ol.M(18.0f), (getHeight() + this.L.s) / 2);
            this.L.draw(canvas);
        }
    }

    public final void f(int i, int i2, int i3) {
        float f;
        boolean o;
        this.s = c(true);
        n79 n79Var = this.e;
        n79Var.setVisibility(0);
        n79Var.setPadding(ol.M(2.0f), ol.M(2.0f), ol.M(2.0f), ol.M(2.0f));
        if (of6.a0) {
            f = 0.0f;
        } else {
            f = -3.0f;
        }
        n79Var.setTranslationX(ol.M(f));
        n79Var.setImageResource(i3);
        this.O = false;
        n79Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        rtb rtbVar = this.F;
        if (rtbVar != null) {
            o = rtbVar.b();
        } else {
            o = wtb.I.o();
        }
        p97 p97Var = new p97((byte) 1);
        p97Var.b(i, i2);
        p97Var.b = o;
        n79Var.setBackground(p97Var);
    }

    public final void g(int i, int i2) {
        rtb rtbVar = this.F;
        int v0 = wtb.v0(i2, rtbVar);
        tra traVar = this.a;
        traVar.setTextColor(v0);
        traVar.setTag(Integer.valueOf(i2));
        this.N = true;
        if (i >= 0) {
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(wtb.v0(i, rtbVar), PorterDuff.Mode.SRC_IN);
            n79 n79Var = this.e;
            n79Var.setColorFilter(porterDuffColorFilter);
            n79Var.setTag(Integer.valueOf(i));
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

    public n79 getImageView() {
        return this.e;
    }

    public tra getTextView() {
        return this.a;
    }

    public ImageView getValueImageView() {
        return this.h;
    }

    public un getValueTextView() {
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
        tra traVar = this.a;
        if (i <= 0) {
            traVar.i(null);
            return;
        }
        traVar.i(new oc(i, this.F, getContext(), false));
        traVar.setDrawablePadding(ol.M(6.0f));
    }

    public final void k(CharSequence charSequence, boolean z) {
        this.x = getDefaultImageLeft();
        tra traVar = this.a;
        traVar.l(charSequence, false);
        traVar.i(null);
        this.R = null;
        un unVar = this.c;
        unVar.c(null, false, true);
        this.e.setVisibility(8);
        unVar.setVisibility(8);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        this.r = z;
        setWillNotDraw(!z);
        bm bmVar = this.L;
        if (bmVar != null) {
            bmVar.g(null, false);
        }
    }

    public final void l(CharSequence charSequence, boolean z, boolean z2) {
        this.x = getDefaultImageLeft();
        this.s = c(false);
        tra traVar = this.a;
        traVar.l(charSequence, false);
        traVar.i(null);
        this.e.setVisibility(8);
        this.h.setVisibility(8);
        this.r = z2;
        Switch r6 = this.f;
        if (r6 != null) {
            r6.setVisibility(0);
            this.f.c(z, false);
        }
        setWillNotDraw(!this.r);
        bm bmVar = this.L;
        if (bmVar != null) {
            bmVar.g(null, false);
        }
    }

    public final void m(String str, boolean z, int i, int i2, boolean z2) {
        int i3;
        this.x = getDefaultImageLeft();
        this.s = c(false);
        tra traVar = this.a;
        traVar.l(str, false);
        traVar.i(null);
        this.c.setVisibility(8);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        f(i2, i2, i);
        if (this.f == null) {
            Switch r11 = new Switch(getContext(), this.F);
            this.f = r11;
            int i4 = wtb.M6;
            int i5 = wtb.N6;
            int i6 = wtb.d6;
            r11.d(i4, i5, i6, i6);
            Switch r112 = this.f;
            if (of6.a0) {
                i3 = 3;
            } else {
                i3 = 5;
            }
            addView(r112, sye.d(37, 20.0f, i3 | 16, 22.0f, 0.0f, 22.0f, 0.0f));
        }
        Switch r113 = this.f;
        if (r113 != null) {
            r113.setVisibility(0);
            this.f.c(z, false);
        }
        this.r = z2;
        setWillNotDraw(!z2);
        bm bmVar = this.L;
        if (bmVar != null) {
            bmVar.g(null, false);
        }
    }

    public final void n(int i, String str, boolean z) {
        this.x = getDefaultImageLeft();
        this.s = c(false);
        tra traVar = this.a;
        traVar.l(str, false);
        traVar.i(null);
        this.c.setVisibility(8);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        Switch r1 = this.f;
        if (r1 != null) {
            r1.setVisibility(0);
            this.f.c(z, false);
        }
        n79 n79Var = this.e;
        n79Var.setVisibility(0);
        n79Var.setPadding(0, ol.M(7.0f), 0, 0);
        n79Var.setImageResource(i);
        this.r = false;
        setWillNotDraw(true);
        bm bmVar = this.L;
        if (bmVar != null) {
            bmVar.g(null, false);
        }
    }

    public final void o(int i, CharSequence charSequence, boolean z) {
        this.x = getDefaultImageLeft();
        this.s = c(false);
        tra traVar = this.a;
        traVar.l(charSequence, false);
        traVar.i(null);
        this.R = null;
        un unVar = this.c;
        unVar.c(null, false, true);
        n79 n79Var = this.e;
        n79Var.setImageResource(i);
        n79Var.setVisibility(0);
        unVar.setVisibility(8);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        n79Var.setPadding(0, ol.M(7.0f), 0, 0);
        this.r = z;
        setWillNotDraw(!z);
        bm bmVar = this.L;
        if (bmVar != null) {
            bmVar.g(null, false);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.G = true;
        bm bmVar = this.L;
        if (bmVar != null) {
            bmVar.a();
        }
    }

    @Override
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.G = false;
        bm bmVar = this.L;
        if (bmVar != null) {
            bmVar.b();
        }
    }

    @Override
    public void onDraw(Canvas canvas) {
        Paint paint;
        int i;
        float f;
        if (this.r) {
            rtb rtbVar = this.F;
            if (rtbVar != null) {
                paint = rtbVar.e("paintDivider");
            } else {
                paint = null;
            }
            if (paint == null) {
                paint = wtb.j0;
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
            int M = ol.M(i);
            if (of6.a0) {
                f = 0.0f;
            } else {
                f = M;
            }
            float f2 = f;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (!of6.a0) {
                M = 0;
            }
            canvas.drawLine(f2, measuredHeight, measuredWidth - M, getMeasuredHeight() - 1, paint2);
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        tra traVar = this.a;
        CharSequence text = traVar.getText();
        boolean isEmpty = TextUtils.isEmpty(text);
        un unVar = this.c;
        if (!isEmpty) {
            CharSequence text2 = unVar.getText();
            if (!TextUtils.isEmpty(text2)) {
                text = TextUtils.concat(text, ": ", text2);
            }
        }
        if (this.f != null) {
            accessibilityNodeInfo.setClassName("android.widget.Switch");
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(this.f.h);
            StringBuilder sb = new StringBuilder();
            sb.append(traVar.getText());
            if (!TextUtils.isEmpty(unVar.getText())) {
                sb.append('\n');
                sb.append(unVar.getText());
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
        tra traVar = this.d;
        int textHeight = traVar.getTextHeight();
        un unVar = this.c;
        int max = ((i8 - Math.max(textHeight, unVar.getTextHeight())) / 2) + 1;
        if (of6.a0) {
            measuredWidth = ol.M(this.n - 6);
        } else {
            measuredWidth = (i9 - unVar.getMeasuredWidth()) - ol.M(this.n - 6);
        }
        if (this.E && !of6.a0) {
            measuredWidth = (i9 - unVar.getMeasuredWidth()) - ol.M(this.n);
        }
        unVar.layout(measuredWidth, max, unVar.getMeasuredWidth() + measuredWidth, unVar.getMeasuredHeight() + max);
        if (of6.a0) {
            measuredWidth2 = ol.M(this.n - 6);
        } else {
            measuredWidth2 = (i9 - traVar.getMeasuredWidth()) - ol.M(this.n - 6);
        }
        traVar.layout(measuredWidth2, max, traVar.getMeasuredWidth() + measuredWidth2, traVar.getMeasuredHeight() + max);
        boolean z2 = of6.a0;
        n79 n79Var = this.e;
        tra traVar2 = this.a;
        if (z2) {
            int measuredWidth6 = getMeasuredWidth() - traVar2.getMeasuredWidth();
            if (n79Var.getVisibility() == 0) {
                i7 = this.s;
            } else {
                i7 = this.n;
            }
            M = measuredWidth6 - ol.M(i7);
        } else {
            if (n79Var.getVisibility() == 0) {
                i5 = this.s;
            } else {
                i5 = this.n;
            }
            M = ol.M(i5);
        }
        tra traVar3 = this.b;
        if (traVar3.getVisibility() == 0) {
            if (this.w > 50) {
                i6 = 4;
            } else {
                i6 = 2;
            }
            float f2 = i6;
            int M2 = ol.M(1.0f) + np8.D(f2, (i8 - traVar2.getTextHeight()) - traVar3.getTextHeight(), 2);
            traVar2.layout(M, M2, traVar2.getMeasuredWidth() + M, traVar2.getMeasuredHeight() + M2);
            int M3 = ol.M(f2) + traVar2.getTextHeight() + M2;
            traVar3.layout(M, M3, traVar3.getMeasuredWidth() + M, traVar3.getMeasuredHeight() + M3);
        } else {
            int M4 = ol.M(1.0f) + ((i8 - traVar2.getTextHeight()) / 2);
            traVar2.layout(M, M4, traVar2.getMeasuredWidth() + M, traVar2.getMeasuredHeight() + M4);
        }
        if (n79Var.getVisibility() == 0) {
            if (this.w > 50) {
                f = 0.0f;
            } else {
                f = 2.0f;
            }
            int M5 = ol.M(1.0f) + ((((i8 - n79Var.getMeasuredHeight()) / 2) + ol.M(f)) - n79Var.getPaddingTop());
            if (!of6.a0) {
                measuredWidth5 = ol.M(this.x);
            } else {
                measuredWidth5 = (i9 - n79Var.getMeasuredWidth()) - ol.M(this.x);
            }
            n79Var.layout(measuredWidth5, M5, n79Var.getMeasuredWidth() + measuredWidth5, n79Var.getMeasuredHeight() + M5);
        }
        ImageView imageView = this.h;
        if (imageView.getVisibility() == 0) {
            int M6 = ol.M(1.0f) + ((i8 - imageView.getMeasuredHeight()) / 2);
            if (of6.a0) {
                measuredWidth4 = ol.M(23.0f);
            } else {
                measuredWidth4 = (i9 - imageView.getMeasuredWidth()) - ol.M(23.0f);
            }
            imageView.layout(measuredWidth4, M6, imageView.getMeasuredWidth() + measuredWidth4, imageView.getMeasuredHeight() + M6);
        }
        Switch r9 = this.f;
        if (r9 != null && r9.getVisibility() == 0) {
            int measuredHeight = (i8 - this.f.getMeasuredHeight()) / 2;
            if (of6.a0) {
                measuredWidth3 = ol.M(22.0f);
            } else {
                measuredWidth3 = (i9 - this.f.getMeasuredWidth()) - ol.M(22.0f);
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
        int M = ol.M(this.w);
        int i7 = this.M;
        un unVar = this.c;
        if (i7 != 0 && i7 != size && (charSequence = this.R) != null) {
            unVar.c(TextUtils.ellipsize(charSequence, unVar.getPaint(), ol.q.x / 2.5f, TextUtils.TruncateAt.END), false, true);
        }
        this.M = size;
        boolean z = this.E;
        byte b = this.n;
        tra traVar = this.b;
        tra traVar2 = this.d;
        tra traVar3 = this.a;
        if (z) {
            traVar3.measure(np8.f(b + 71, size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(ol.M(20.0f), 1073741824));
            traVar.measure(np8.f(this.n + 71, size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(ol.M(20.0f), 1073741824));
            int M2 = (size - ol.M(this.n + 103)) - traVar3.getTextWidth();
            if (of6.a0) {
                i5 = Integer.MIN_VALUE;
            } else {
                i5 = 1073741824;
            }
            unVar.measure(View.MeasureSpec.makeMeasureSpec(M2, i5), View.MeasureSpec.makeMeasureSpec(ol.M(20.0f), 1073741824));
            int M3 = (size - ol.M(this.n + 103)) - traVar3.getTextWidth();
            if (of6.a0) {
                i6 = Integer.MIN_VALUE;
            } else {
                i6 = 1073741824;
            }
            traVar2.measure(View.MeasureSpec.makeMeasureSpec(M3, i6), View.MeasureSpec.makeMeasureSpec(ol.M(20.0f), 1073741824));
        } else {
            int M4 = size - ol.M(b);
            if (of6.a0) {
                i3 = Integer.MIN_VALUE;
            } else {
                i3 = 1073741824;
            }
            unVar.measure(View.MeasureSpec.makeMeasureSpec(M4, i3), View.MeasureSpec.makeMeasureSpec(ol.M(20.0f), 1073741824));
            int M5 = size - ol.M(this.n);
            if (of6.a0) {
                i4 = Integer.MIN_VALUE;
            } else {
                i4 = 1073741824;
            }
            traVar2.measure(View.MeasureSpec.makeMeasureSpec(M5, i4), View.MeasureSpec.makeMeasureSpec(ol.M(20.0f), 1073741824));
            int max = Math.max(unVar.d(), traVar2.getTextWidth());
            traVar3.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, (size - ol.M(this.n + 71)) - max), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(ol.M(20.0f), 1073741824));
            traVar.measure(View.MeasureSpec.makeMeasureSpec((size - ol.M(this.n + 71)) - max, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(ol.M(20.0f), 1073741824));
        }
        n79 n79Var = this.e;
        if (n79Var.getVisibility() == 0) {
            n79Var.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(M, Integer.MIN_VALUE));
        }
        ImageView imageView = this.h;
        if (imageView.getVisibility() == 0) {
            imageView.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(M, Integer.MIN_VALUE));
        }
        Switch r0 = this.f;
        if (r0 != null) {
            r0.measure(View.MeasureSpec.makeMeasureSpec(ol.M(37.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(ol.M(20.0f), 1073741824));
        }
        setMeasuredDimension(size, M + (this.r ? 1 : 0));
    }

    public final void p(CharSequence charSequence, Drawable drawable, boolean z) {
        this.s = c(false);
        this.x = 18;
        tra traVar = this.a;
        traVar.l(charSequence, false);
        traVar.i(null);
        this.R = null;
        un unVar = this.c;
        unVar.c(null, false, true);
        n79 n79Var = this.e;
        n79Var.setColorFilter((ColorFilter) null);
        if (drawable instanceof k79) {
            n79Var.setAnimation((k79) drawable);
        } else {
            n79Var.setImageDrawable(drawable);
        }
        n79Var.setVisibility(0);
        unVar.setVisibility(8);
        this.h.setVisibility(8);
        n79Var.setPadding(0, ol.M(6.0f), 0, 0);
        this.r = z;
        setWillNotDraw(!z);
        bm bmVar = this.L;
        if (bmVar != null) {
            bmVar.g(null, false);
        }
    }

    public final void q(CharSequence charSequence, CharSequence charSequence2, boolean z, boolean z2) {
        CharSequence ellipsize;
        this.x = getDefaultImageLeft();
        this.s = c(false);
        tra traVar = this.a;
        traVar.l(charSequence, false);
        traVar.i(null);
        this.R = charSequence2;
        un unVar = this.c;
        if (charSequence2 == null) {
            ellipsize = null;
        } else {
            ellipsize = TextUtils.ellipsize(charSequence2, unVar.getPaint(), ol.q.x / 2.5f, TextUtils.TruncateAt.END);
        }
        unVar.c(ellipsize, z, true);
        unVar.setVisibility(0);
        this.d.setVisibility(8);
        this.e.setVisibility(8);
        this.h.setVisibility(8);
        this.r = z2;
        setWillNotDraw(!z2);
        Switch r7 = this.f;
        if (r7 != null) {
            r7.setVisibility(8);
        }
        bm bmVar = this.L;
        if (bmVar != null) {
            bmVar.g(null, false);
        }
    }

    public final void r(String str, String str2, boolean z, int i, int i2, int i3, boolean z2) {
        this.x = getDefaultImageLeft();
        this.s = c(false);
        tra traVar = this.a;
        traVar.l(str, false);
        traVar.i(null);
        this.R = str2;
        un unVar = this.c;
        unVar.c(TextUtils.ellipsize(str2, unVar.getPaint(), ol.q.x / 2.5f, TextUtils.TruncateAt.END), z, true);
        unVar.setVisibility(0);
        this.d.setVisibility(8);
        f(i2, i3, i);
        this.h.setVisibility(8);
        this.r = z2;
        setWillNotDraw(!z2);
        Switch r7 = this.f;
        if (r7 != null) {
            r7.setVisibility(8);
        }
        bm bmVar = this.L;
        if (bmVar != null) {
            bmVar.g(null, false);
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
        tra traVar = this.b;
        if (!isEmpty) {
            traVar.setVisibility(0);
            traVar.l(charSequence, false);
            return;
        }
        traVar.setVisibility(8);
    }

    public void setTextColor(int i) {
        this.N = false;
        this.a.setTextColor(i);
    }

    public void setValueSticker(String str) {
        if (this.L == null) {
            bm bmVar = new bm(ol.M(30.0f), this);
            this.L = bmVar;
            if (this.G) {
                bmVar.a();
            }
        }
        ImageReceiver imageReceiver = new ImageReceiver(this);
        if (isAttachedToWindow()) {
            imageReceiver.I();
        }
        addOnAttachStateChangeListener(new km8(imageReceiver, (byte) 1));
        imageReceiver.e0(str, "30_30", null, null, 0L);
        this.L.g(new dk5(imageReceiver, (byte) 7), true);
        invalidate();
    }

    public final void t(CharSequence charSequence, CharSequence charSequence2, Drawable drawable, boolean z) {
        this.s = c(false);
        this.x = 18;
        tra traVar = this.a;
        traVar.l(charSequence, false);
        traVar.i(null);
        this.R = charSequence2;
        un unVar = this.c;
        unVar.c(charSequence2, false, true);
        n79 n79Var = this.e;
        n79Var.setColorFilter((ColorFilter) null);
        if (drawable instanceof k79) {
            n79Var.setAnimation((k79) drawable);
        } else {
            n79Var.setImageDrawable(drawable);
        }
        n79Var.setVisibility(0);
        unVar.setVisibility(0);
        this.h.setVisibility(8);
        n79Var.setPadding(0, ol.M(6.0f), 0, 0);
        this.r = z;
        setWillNotDraw(!z);
        bm bmVar = this.L;
        if (bmVar != null) {
            bmVar.g(null, false);
        }
    }

    public final void u(CharSequence charSequence, CharSequence charSequence2, boolean z, int i, boolean z2) {
        this.x = getDefaultImageLeft();
        this.s = c(false);
        tra traVar = this.a;
        traVar.l(charSequence, false);
        traVar.i(null);
        n79 n79Var = this.e;
        n79Var.setVisibility(0);
        un unVar = this.c;
        if (charSequence2 != null) {
            float h = ek5.h(charSequence, traVar.getTextPaint());
            this.R = charSequence2;
            unVar.c(TextUtils.ellipsize(charSequence2, unVar.getPaint(), (int) Math.max(1.0f, ol.q.x - ((h + ol.M(this.s)) + ol.M(16.0f))), TextUtils.TruncateAt.END), z, true);
        } else {
            unVar.c("", z, true);
        }
        unVar.setVisibility(0);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        n79Var.setTranslationX(0.0f);
        n79Var.setTranslationY(0.0f);
        n79Var.setPadding(0, ol.M(7.0f), 0, 0);
        n79Var.setImageResource(i);
        this.r = z2;
        setWillNotDraw(!z2);
        Switch r9 = this.f;
        if (r9 != null) {
            r9.setVisibility(8);
        }
        bm bmVar = this.L;
        if (bmVar != null) {
            bmVar.g(null, false);
        }
    }

    @Override
    public final void updateColors() {
        rtb rtbVar = this.F;
        if (!this.N && !this.O) {
            try {
                int v0 = wtb.v0(wtb.y6, rtbVar);
                int v02 = wtb.v0(wtb.I6, rtbVar);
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
                ue4.g(e3, true);
                return;
            }
        }
        try {
            a();
        } catch (Exception e4) {
            ue4.g(e4, true);
        }
    }

    public final void v(CharSequence charSequence, Drawable drawable, boolean z) {
        this.x = getDefaultImageLeft();
        this.s = c(false);
        tra traVar = this.a;
        traVar.l(charSequence, false);
        traVar.i(null);
        this.R = null;
        un unVar = this.c;
        unVar.c(null, false, true);
        ImageView imageView = this.h;
        imageView.setVisibility(0);
        imageView.setImageDrawable(drawable);
        unVar.setVisibility(8);
        this.d.setVisibility(8);
        n79 n79Var = this.e;
        n79Var.setVisibility(8);
        n79Var.setPadding(0, ol.M(7.0f), 0, 0);
        this.r = z;
        setWillNotDraw(!z);
        Switch r7 = this.f;
        if (r7 != null) {
            r7.setVisibility(8);
        }
        bm bmVar = this.L;
        if (bmVar != null) {
            bmVar.g(null, false);
        }
    }

    public final void w(CharSequence charSequence, boolean z) {
        CharSequence ellipsize;
        un unVar = this.c;
        if (charSequence == null) {
            ellipsize = "";
        } else {
            this.R = charSequence;
            ellipsize = TextUtils.ellipsize(charSequence, unVar.getPaint(), ol.q.x / 2.5f, TextUtils.TruncateAt.END);
        }
        unVar.c(ellipsize, z, true);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public int e(int i) {
        return i;
    }

    public void setValueSticker(TLRPC.Document document) {
        if (this.L == null) {
            bm bmVar = new bm(ol.M(30.0f), this);
            this.L = bmVar;
            if (this.G) {
                bmVar.a();
            }
        }
        this.L.h(document, 1, true);
        invalidate();
    }

    public pqb(Context context, rtb rtbVar) {
        this(20, rtbVar, context, false, false);
    }

    public pqb(int i, Context context, boolean z) {
        this(i, null, context, z, false);
    }

    public pqb(Context context) {
        this(20, null, context, false, false);
    }
}
