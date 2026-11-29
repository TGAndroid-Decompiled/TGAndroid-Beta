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
public class tnb extends FrameLayout implements tqb {
    public static final int W = 0;
    public boolean E;
    public final wqb F;
    public boolean G;
    public byte H;
    public boolean I;
    public float J;
    public float K;
    public um L;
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
    public final yoa a;
    public final yoa b;
    public final jo c;
    public final yoa d;
    public final t49 e;
    public Switch f;
    public final ImageView h;
    public byte n;
    public boolean r;
    public int s;
    public byte w;
    public int x;
    public boolean y;

    public tnb(int i, wqb wqbVar, Context context, boolean z, boolean z2) {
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
        this.F = wqbVar;
        this.n = i;
        yoa yoaVar = new yoa(context);
        this.a = yoaVar;
        if (z) {
            i2 = brb.j5;
        } else {
            i2 = brb.G6;
        }
        asb.W(yoaVar, i2, wqbVar);
        yoaVar.setTextSize(16);
        if (nd6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        yoaVar.setGravity(i3);
        yoaVar.setImportantForAccessibility(2);
        addView(yoaVar, dve.c(-1.0f, -2));
        yoa yoaVar2 = new yoa(context);
        this.b = yoaVar2;
        if (z) {
            i4 = brb.p5;
        } else {
            i4 = brb.y6;
        }
        asb.W(yoaVar2, i4, wqbVar);
        yoaVar2.setTextSize(13);
        if (nd6.a0) {
            i5 = 5;
        } else {
            i5 = 3;
        }
        yoaVar2.setGravity(i5);
        yoaVar2.setImportantForAccessibility(2);
        addView(yoaVar2, dve.c(-1.0f, -2));
        jo joVar = new jo(context, false, true, true);
        this.c = joVar;
        if (z) {
            i6 = brb.n5;
        } else {
            i6 = brb.I6;
        }
        asb.U(joVar, i6, wqbVar);
        joVar.setPadding(0, hm.L(18.0f), 0, hm.L(18.0f));
        joVar.setTextSize(hm.L(16.0f));
        if (nd6.a0) {
            i7 = 3;
        } else {
            i7 = 5;
        }
        joVar.setGravity(i7);
        joVar.setImportantForAccessibility(2);
        joVar.setTranslationY(hm.L(-2.0f));
        addView(joVar);
        yoa yoaVar3 = new yoa(context);
        this.d = yoaVar3;
        Boolean bool = Boolean.FALSE;
        if (!yoaVar3.Q) {
            yoaVar3.o0 = true;
            yoaVar3.q0 = bool;
            yoaVar3.m();
            yoaVar3.b();
        }
        yoaVar3.r0 = 18;
        yoaVar3.m();
        if (z) {
            i8 = brb.n5;
        } else {
            i8 = brb.I6;
        }
        asb.W(yoaVar3, i8, wqbVar);
        if (nd6.a0) {
            i9 = 3;
        } else {
            i9 = 5;
        }
        yoaVar3.setGravity(i9);
        yoaVar3.setTextSize(16);
        yoaVar3.setImportantForAccessibility(2);
        yoaVar3.setVisibility(8);
        addView(yoaVar3);
        ?? imageView = new ImageView(context);
        this.e = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        if (z) {
            i10 = brb.J5;
        } else {
            i10 = brb.m6;
        }
        asb.s(imageView, i10, wqbVar, PorterDuff.Mode.SRC_IN);
        addView(imageView);
        ImageView imageView2 = new ImageView(context);
        this.h = imageView2;
        imageView2.setScaleType(scaleType);
        addView(imageView2);
        if (z2) {
            Switch r3 = new Switch(context, wqbVar);
            this.f = r3;
            int i11 = brb.M6;
            int i12 = brb.N6;
            int i13 = brb.d6;
            r3.d(i11, i12, i13, i13);
            addView(this.f, dve.d(37, 20.0f, (nd6.a0 ? 3 : 5) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
        }
        setFocusable(true);
    }

    public static SpannableStringBuilder b(String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        spannableStringBuilder.append((CharSequence) "  d");
        pg4 pg4Var = new pg4();
        pg4Var.f = brb.w0(null, brb.Ck, false);
        pg4Var.n = false;
        spannableStringBuilder.setSpan(pg4Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
        return spannableStringBuilder;
    }

    public final void a() {
        int i;
        yoa yoaVar = this.a;
        if (yoaVar.getTag() instanceof Integer) {
            i = ((Integer) yoaVar.getTag()).intValue();
        } else {
            i = brb.G6;
        }
        wqb wqbVar = this.F;
        int v0 = brb.v0(i, wqbVar);
        if (i != brb.j5 && i != brb.G6) {
            v0 = e(v0);
        }
        if (this.N) {
            yoaVar.setTextColor(v0);
        }
        if (this.O) {
            t49 t49Var = this.e;
            if (t49Var.getTag() instanceof Integer) {
                int intValue = ((Integer) t49Var.getTag()).intValue();
                int v02 = brb.v0(intValue, wqbVar);
                if (intValue != brb.J5 && intValue != brb.m6) {
                    v02 = e(v02);
                }
                if (v02 != this.P || t49Var.getColorFilter() != this.Q) {
                    this.P = v02;
                    PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(v02, PorterDuff.Mode.SRC_IN);
                    this.Q = porterDuffColorFilter;
                    t49Var.setColorFilter(porterDuffColorFilter);
                }
            }
        }
        this.b.setTextColor(e(brb.v0(brb.y6, wqbVar)));
        int i2 = brb.I6;
        this.c.setTextColor(e(brb.v0(i2, wqbVar)));
        this.d.setTextColor(e(brb.v0(i2, wqbVar)));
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
                paint.setColor(brb.v0(brb.O5, this.F));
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
            RectF rectF = hm.P;
            rectF.set((getMeasuredWidth() - hm.L(21.0f)) - hm.L(this.H), measuredHeight - hm.L(3.0f), getMeasuredWidth() - hm.L(21.0f), hm.L(3.0f) + measuredHeight);
            if (nd6.a0) {
                rectF.left = getMeasuredWidth() - rectF.left;
                rectF.right = getMeasuredWidth() - rectF.right;
            }
            canvas.drawRoundRect(rectF, hm.L(3.0f), hm.L(3.0f), this.T);
            invalidate();
        }
        float f8 = 1.0f - this.K;
        um umVar = this.L;
        if (umVar == null) {
            e = 1.0f;
        } else {
            e = 1.0f - umVar.e();
        }
        float f9 = f8 * e;
        if (isEnabled()) {
            f2 = 1.0f;
        } else {
            f2 = 0.5f;
        }
        this.c.setAlpha(f9 * f2);
        float f10 = 1.0f - this.K;
        um umVar2 = this.L;
        if (umVar2 == null) {
            e2 = 1.0f;
        } else {
            e2 = 1.0f - umVar2.e();
        }
        float f11 = f10 * e2;
        if (!isEnabled()) {
            f3 = 0.5f;
        }
        this.d.setAlpha(f11 * f3);
        super.dispatchDraw(canvas);
        um umVar3 = this.L;
        if (umVar3 != null) {
            umVar3.setBounds((getWidth() - this.L.s) - hm.L(18.0f), (getHeight() - this.L.s) / 2, getWidth() - hm.L(18.0f), (getHeight() + this.L.s) / 2);
            this.L.draw(canvas);
        }
    }

    public final void f(int i, int i2, int i3) {
        float f;
        boolean o;
        this.s = c(true);
        t49 t49Var = this.e;
        t49Var.setVisibility(0);
        t49Var.setPadding(hm.L(2.0f), hm.L(2.0f), hm.L(2.0f), hm.L(2.0f));
        if (nd6.a0) {
            f = 0.0f;
        } else {
            f = -3.0f;
        }
        t49Var.setTranslationX(hm.L(f));
        t49Var.setImageResource(i3);
        this.O = false;
        t49Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        wqb wqbVar = this.F;
        if (wqbVar != null) {
            o = wqbVar.a();
        } else {
            o = brb.I.o();
        }
        o77 o77Var = new o77((byte) 1);
        o77Var.b(i, i2);
        o77Var.b = o;
        t49Var.setBackground(o77Var);
    }

    public final void g(int i, int i2) {
        wqb wqbVar = this.F;
        int v0 = brb.v0(i2, wqbVar);
        yoa yoaVar = this.a;
        yoaVar.setTextColor(v0);
        yoaVar.setTag(Integer.valueOf(i2));
        this.N = true;
        if (i >= 0) {
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(brb.v0(i, wqbVar), PorterDuff.Mode.SRC_IN);
            t49 t49Var = this.e;
            t49Var.setColorFilter(porterDuffColorFilter);
            t49Var.setTag(Integer.valueOf(i));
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

    public t49 getImageView() {
        return this.e;
    }

    public yoa getTextView() {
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
        yoa yoaVar = this.a;
        if (i <= 0) {
            yoaVar.i(null);
            return;
        }
        yoaVar.i(new id(i, this.F, getContext(), false));
        yoaVar.setDrawablePadding(hm.L(6.0f));
    }

    public final void k(CharSequence charSequence, boolean z) {
        this.x = getDefaultImageLeft();
        yoa yoaVar = this.a;
        yoaVar.l(charSequence, false);
        yoaVar.i(null);
        this.R = null;
        jo joVar = this.c;
        joVar.c(null, false, true);
        this.e.setVisibility(8);
        joVar.setVisibility(8);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        this.r = z;
        setWillNotDraw(!z);
        um umVar = this.L;
        if (umVar != null) {
            umVar.g(null, false);
        }
    }

    public final void l(CharSequence charSequence, boolean z, boolean z2) {
        this.x = getDefaultImageLeft();
        this.s = c(false);
        yoa yoaVar = this.a;
        yoaVar.l(charSequence, false);
        yoaVar.i(null);
        this.e.setVisibility(8);
        this.h.setVisibility(8);
        this.r = z2;
        Switch r6 = this.f;
        if (r6 != null) {
            r6.setVisibility(0);
            this.f.c(z, false);
        }
        setWillNotDraw(!this.r);
        um umVar = this.L;
        if (umVar != null) {
            umVar.g(null, false);
        }
    }

    public final void m(String str, boolean z, int i, int i2, boolean z2) {
        int i3;
        this.x = getDefaultImageLeft();
        this.s = c(false);
        yoa yoaVar = this.a;
        yoaVar.l(str, false);
        yoaVar.i(null);
        this.c.setVisibility(8);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        f(i2, i2, i);
        if (this.f == null) {
            Switch r11 = new Switch(getContext(), this.F);
            this.f = r11;
            int i4 = brb.M6;
            int i5 = brb.N6;
            int i6 = brb.d6;
            r11.d(i4, i5, i6, i6);
            Switch r112 = this.f;
            if (nd6.a0) {
                i3 = 3;
            } else {
                i3 = 5;
            }
            addView(r112, dve.d(37, 20.0f, i3 | 16, 22.0f, 0.0f, 22.0f, 0.0f));
        }
        Switch r113 = this.f;
        if (r113 != null) {
            r113.setVisibility(0);
            this.f.c(z, false);
        }
        this.r = z2;
        setWillNotDraw(!z2);
        um umVar = this.L;
        if (umVar != null) {
            umVar.g(null, false);
        }
    }

    public final void n(int i, String str, boolean z) {
        this.x = getDefaultImageLeft();
        this.s = c(false);
        yoa yoaVar = this.a;
        yoaVar.l(str, false);
        yoaVar.i(null);
        this.c.setVisibility(8);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        Switch r1 = this.f;
        if (r1 != null) {
            r1.setVisibility(0);
            this.f.c(z, false);
        }
        t49 t49Var = this.e;
        t49Var.setVisibility(0);
        t49Var.setPadding(0, hm.L(7.0f), 0, 0);
        t49Var.setImageResource(i);
        this.r = false;
        setWillNotDraw(true);
        um umVar = this.L;
        if (umVar != null) {
            umVar.g(null, false);
        }
    }

    public final void o(int i, CharSequence charSequence, boolean z) {
        this.x = getDefaultImageLeft();
        this.s = c(false);
        yoa yoaVar = this.a;
        yoaVar.l(charSequence, false);
        yoaVar.i(null);
        this.R = null;
        jo joVar = this.c;
        joVar.c(null, false, true);
        t49 t49Var = this.e;
        t49Var.setImageResource(i);
        t49Var.setVisibility(0);
        joVar.setVisibility(8);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        t49Var.setPadding(0, hm.L(7.0f), 0, 0);
        this.r = z;
        setWillNotDraw(!z);
        um umVar = this.L;
        if (umVar != null) {
            umVar.g(null, false);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.G = true;
        um umVar = this.L;
        if (umVar != null) {
            umVar.a();
        }
    }

    @Override
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.G = false;
        um umVar = this.L;
        if (umVar != null) {
            umVar.b();
        }
    }

    @Override
    public void onDraw(Canvas canvas) {
        Paint paint;
        int i;
        float f;
        if (this.r) {
            wqb wqbVar = this.F;
            if (wqbVar != null) {
                paint = wqbVar.d("paintDivider");
            } else {
                paint = null;
            }
            if (paint == null) {
                paint = brb.j0;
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
            int L = hm.L(i);
            if (nd6.a0) {
                f = 0.0f;
            } else {
                f = L;
            }
            float f2 = f;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (!nd6.a0) {
                L = 0;
            }
            canvas.drawLine(f2, measuredHeight, measuredWidth - L, getMeasuredHeight() - 1, paint2);
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        yoa yoaVar = this.a;
        CharSequence text = yoaVar.getText();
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
            sb.append(yoaVar.getText());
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
        int L;
        int measuredWidth3;
        int measuredWidth4;
        float f;
        int measuredWidth5;
        int i6;
        int i7;
        int i8 = i4 - i2;
        int i9 = i3 - i;
        yoa yoaVar = this.d;
        int textHeight = yoaVar.getTextHeight();
        jo joVar = this.c;
        int max = ((i8 - Math.max(textHeight, joVar.getTextHeight())) / 2) + 1;
        if (nd6.a0) {
            measuredWidth = hm.L(this.n - 6);
        } else {
            measuredWidth = (i9 - joVar.getMeasuredWidth()) - hm.L(this.n - 6);
        }
        if (this.E && !nd6.a0) {
            measuredWidth = (i9 - joVar.getMeasuredWidth()) - hm.L(this.n);
        }
        joVar.layout(measuredWidth, max, joVar.getMeasuredWidth() + measuredWidth, joVar.getMeasuredHeight() + max);
        if (nd6.a0) {
            measuredWidth2 = hm.L(this.n - 6);
        } else {
            measuredWidth2 = (i9 - yoaVar.getMeasuredWidth()) - hm.L(this.n - 6);
        }
        yoaVar.layout(measuredWidth2, max, yoaVar.getMeasuredWidth() + measuredWidth2, yoaVar.getMeasuredHeight() + max);
        boolean z2 = nd6.a0;
        t49 t49Var = this.e;
        yoa yoaVar2 = this.a;
        if (z2) {
            int measuredWidth6 = getMeasuredWidth() - yoaVar2.getMeasuredWidth();
            if (t49Var.getVisibility() == 0) {
                i7 = this.s;
            } else {
                i7 = this.n;
            }
            L = measuredWidth6 - hm.L(i7);
        } else {
            if (t49Var.getVisibility() == 0) {
                i5 = this.s;
            } else {
                i5 = this.n;
            }
            L = hm.L(i5);
        }
        yoa yoaVar3 = this.b;
        if (yoaVar3.getVisibility() == 0) {
            if (this.w > 50) {
                i6 = 4;
            } else {
                i6 = 2;
            }
            float f2 = i6;
            int L2 = hm.L(1.0f) + um8.D(f2, (i8 - yoaVar2.getTextHeight()) - yoaVar3.getTextHeight(), 2);
            yoaVar2.layout(L, L2, yoaVar2.getMeasuredWidth() + L, yoaVar2.getMeasuredHeight() + L2);
            int L3 = hm.L(f2) + yoaVar2.getTextHeight() + L2;
            yoaVar3.layout(L, L3, yoaVar3.getMeasuredWidth() + L, yoaVar3.getMeasuredHeight() + L3);
        } else {
            int L4 = hm.L(1.0f) + ((i8 - yoaVar2.getTextHeight()) / 2);
            yoaVar2.layout(L, L4, yoaVar2.getMeasuredWidth() + L, yoaVar2.getMeasuredHeight() + L4);
        }
        if (t49Var.getVisibility() == 0) {
            if (this.w > 50) {
                f = 0.0f;
            } else {
                f = 2.0f;
            }
            int L5 = hm.L(1.0f) + ((((i8 - t49Var.getMeasuredHeight()) / 2) + hm.L(f)) - t49Var.getPaddingTop());
            if (!nd6.a0) {
                measuredWidth5 = hm.L(this.x);
            } else {
                measuredWidth5 = (i9 - t49Var.getMeasuredWidth()) - hm.L(this.x);
            }
            t49Var.layout(measuredWidth5, L5, t49Var.getMeasuredWidth() + measuredWidth5, t49Var.getMeasuredHeight() + L5);
        }
        ImageView imageView = this.h;
        if (imageView.getVisibility() == 0) {
            int L6 = hm.L(1.0f) + ((i8 - imageView.getMeasuredHeight()) / 2);
            if (nd6.a0) {
                measuredWidth4 = hm.L(23.0f);
            } else {
                measuredWidth4 = (i9 - imageView.getMeasuredWidth()) - hm.L(23.0f);
            }
            imageView.layout(measuredWidth4, L6, imageView.getMeasuredWidth() + measuredWidth4, imageView.getMeasuredHeight() + L6);
        }
        Switch r9 = this.f;
        if (r9 != null && r9.getVisibility() == 0) {
            int measuredHeight = (i8 - this.f.getMeasuredHeight()) / 2;
            if (nd6.a0) {
                measuredWidth3 = hm.L(22.0f);
            } else {
                measuredWidth3 = (i9 - this.f.getMeasuredWidth()) - hm.L(22.0f);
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
        int L = hm.L(this.w);
        int i7 = this.M;
        jo joVar = this.c;
        if (i7 != 0 && i7 != size && (charSequence = this.R) != null) {
            joVar.c(TextUtils.ellipsize(charSequence, joVar.getPaint(), hm.q.x / 2.5f, TextUtils.TruncateAt.END), false, true);
        }
        this.M = size;
        boolean z = this.E;
        byte b = this.n;
        yoa yoaVar = this.b;
        yoa yoaVar2 = this.d;
        yoa yoaVar3 = this.a;
        if (z) {
            yoaVar3.measure(um8.f(b + 71, size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(hm.L(20.0f), 1073741824));
            yoaVar.measure(um8.f(this.n + 71, size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(hm.L(20.0f), 1073741824));
            int L2 = (size - hm.L(this.n + 103)) - yoaVar3.getTextWidth();
            if (nd6.a0) {
                i5 = Integer.MIN_VALUE;
            } else {
                i5 = 1073741824;
            }
            joVar.measure(View.MeasureSpec.makeMeasureSpec(L2, i5), View.MeasureSpec.makeMeasureSpec(hm.L(20.0f), 1073741824));
            int L3 = (size - hm.L(this.n + 103)) - yoaVar3.getTextWidth();
            if (nd6.a0) {
                i6 = Integer.MIN_VALUE;
            } else {
                i6 = 1073741824;
            }
            yoaVar2.measure(View.MeasureSpec.makeMeasureSpec(L3, i6), View.MeasureSpec.makeMeasureSpec(hm.L(20.0f), 1073741824));
        } else {
            int L4 = size - hm.L(b);
            if (nd6.a0) {
                i3 = Integer.MIN_VALUE;
            } else {
                i3 = 1073741824;
            }
            joVar.measure(View.MeasureSpec.makeMeasureSpec(L4, i3), View.MeasureSpec.makeMeasureSpec(hm.L(20.0f), 1073741824));
            int L5 = size - hm.L(this.n);
            if (nd6.a0) {
                i4 = Integer.MIN_VALUE;
            } else {
                i4 = 1073741824;
            }
            yoaVar2.measure(View.MeasureSpec.makeMeasureSpec(L5, i4), View.MeasureSpec.makeMeasureSpec(hm.L(20.0f), 1073741824));
            int max = Math.max(joVar.d(), yoaVar2.getTextWidth());
            yoaVar3.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, (size - hm.L(this.n + 71)) - max), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(hm.L(20.0f), 1073741824));
            yoaVar.measure(View.MeasureSpec.makeMeasureSpec((size - hm.L(this.n + 71)) - max, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(hm.L(20.0f), 1073741824));
        }
        t49 t49Var = this.e;
        if (t49Var.getVisibility() == 0) {
            t49Var.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(L, Integer.MIN_VALUE));
        }
        ImageView imageView = this.h;
        if (imageView.getVisibility() == 0) {
            imageView.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(L, Integer.MIN_VALUE));
        }
        Switch r0 = this.f;
        if (r0 != null) {
            r0.measure(View.MeasureSpec.makeMeasureSpec(hm.L(37.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(hm.L(20.0f), 1073741824));
        }
        setMeasuredDimension(size, L + (this.r ? 1 : 0));
    }

    public final void p(CharSequence charSequence, Drawable drawable, boolean z) {
        this.s = c(false);
        this.x = 18;
        yoa yoaVar = this.a;
        yoaVar.l(charSequence, false);
        yoaVar.i(null);
        this.R = null;
        jo joVar = this.c;
        joVar.c(null, false, true);
        t49 t49Var = this.e;
        t49Var.setColorFilter((ColorFilter) null);
        if (drawable instanceof q49) {
            t49Var.setAnimation((q49) drawable);
        } else {
            t49Var.setImageDrawable(drawable);
        }
        t49Var.setVisibility(0);
        joVar.setVisibility(8);
        this.h.setVisibility(8);
        t49Var.setPadding(0, hm.L(6.0f), 0, 0);
        this.r = z;
        setWillNotDraw(!z);
        um umVar = this.L;
        if (umVar != null) {
            umVar.g(null, false);
        }
    }

    public final void q(CharSequence charSequence, CharSequence charSequence2, boolean z, boolean z2) {
        CharSequence ellipsize;
        this.x = getDefaultImageLeft();
        this.s = c(false);
        yoa yoaVar = this.a;
        yoaVar.l(charSequence, false);
        yoaVar.i(null);
        this.R = charSequence2;
        jo joVar = this.c;
        if (charSequence2 == null) {
            ellipsize = null;
        } else {
            ellipsize = TextUtils.ellipsize(charSequence2, joVar.getPaint(), hm.q.x / 2.5f, TextUtils.TruncateAt.END);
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
        um umVar = this.L;
        if (umVar != null) {
            umVar.g(null, false);
        }
    }

    public final void r(String str, String str2, boolean z, int i, int i2, int i3, boolean z2) {
        this.x = getDefaultImageLeft();
        this.s = c(false);
        yoa yoaVar = this.a;
        yoaVar.l(str, false);
        yoaVar.i(null);
        this.R = str2;
        jo joVar = this.c;
        joVar.c(TextUtils.ellipsize(str2, joVar.getPaint(), hm.q.x / 2.5f, TextUtils.TruncateAt.END), z, true);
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
        um umVar = this.L;
        if (umVar != null) {
            umVar.g(null, false);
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
        yoa yoaVar = this.b;
        if (!isEmpty) {
            yoaVar.setVisibility(0);
            yoaVar.l(charSequence, false);
            return;
        }
        yoaVar.setVisibility(8);
    }

    public void setTextColor(int i) {
        this.N = false;
        this.a.setTextColor(i);
    }

    public void setValueSticker(String str) {
        if (this.L == null) {
            um umVar = new um(hm.L(30.0f), this);
            this.L = umVar;
            if (this.G) {
                umVar.a();
            }
        }
        ImageReceiver imageReceiver = new ImageReceiver(this);
        if (isAttachedToWindow()) {
            imageReceiver.I();
        }
        addOnAttachStateChangeListener(new rj8(imageReceiver, (byte) 1));
        imageReceiver.e0(str, "30_30", null, null, 0L);
        this.L.g(new di5(imageReceiver, (byte) 7), true);
        invalidate();
    }

    public final void t(CharSequence charSequence, CharSequence charSequence2, Drawable drawable, boolean z) {
        this.s = c(false);
        this.x = 18;
        yoa yoaVar = this.a;
        yoaVar.l(charSequence, false);
        yoaVar.i(null);
        this.R = charSequence2;
        jo joVar = this.c;
        joVar.c(charSequence2, false, true);
        t49 t49Var = this.e;
        t49Var.setColorFilter((ColorFilter) null);
        if (drawable instanceof q49) {
            t49Var.setAnimation((q49) drawable);
        } else {
            t49Var.setImageDrawable(drawable);
        }
        t49Var.setVisibility(0);
        joVar.setVisibility(0);
        this.h.setVisibility(8);
        t49Var.setPadding(0, hm.L(6.0f), 0, 0);
        this.r = z;
        setWillNotDraw(!z);
        um umVar = this.L;
        if (umVar != null) {
            umVar.g(null, false);
        }
    }

    public final void u(CharSequence charSequence, CharSequence charSequence2, boolean z, int i, boolean z2) {
        this.x = getDefaultImageLeft();
        this.s = c(false);
        yoa yoaVar = this.a;
        yoaVar.l(charSequence, false);
        yoaVar.i(null);
        t49 t49Var = this.e;
        t49Var.setVisibility(0);
        jo joVar = this.c;
        if (charSequence2 != null) {
            float h = ei5.h(charSequence, yoaVar.getTextPaint());
            this.R = charSequence2;
            joVar.c(TextUtils.ellipsize(charSequence2, joVar.getPaint(), (int) Math.max(1.0f, hm.q.x - ((h + hm.L(this.s)) + hm.L(16.0f))), TextUtils.TruncateAt.END), z, true);
        } else {
            joVar.c("", z, true);
        }
        joVar.setVisibility(0);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        t49Var.setTranslationX(0.0f);
        t49Var.setTranslationY(0.0f);
        t49Var.setPadding(0, hm.L(7.0f), 0, 0);
        t49Var.setImageResource(i);
        this.r = z2;
        setWillNotDraw(!z2);
        Switch r9 = this.f;
        if (r9 != null) {
            r9.setVisibility(8);
        }
        um umVar = this.L;
        if (umVar != null) {
            umVar.g(null, false);
        }
    }

    @Override
    public final void updateColors() {
        wqb wqbVar = this.F;
        if (!this.N && !this.O) {
            try {
                int v0 = brb.v0(brb.y6, wqbVar);
                int v02 = brb.v0(brb.I6, wqbVar);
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
                fd4.g(e3, true);
                return;
            }
        }
        try {
            a();
        } catch (Exception e4) {
            fd4.g(e4, true);
        }
    }

    public final void v(CharSequence charSequence, Drawable drawable, boolean z) {
        this.x = getDefaultImageLeft();
        this.s = c(false);
        yoa yoaVar = this.a;
        yoaVar.l(charSequence, false);
        yoaVar.i(null);
        this.R = null;
        jo joVar = this.c;
        joVar.c(null, false, true);
        ImageView imageView = this.h;
        imageView.setVisibility(0);
        imageView.setImageDrawable(drawable);
        joVar.setVisibility(8);
        this.d.setVisibility(8);
        t49 t49Var = this.e;
        t49Var.setVisibility(8);
        t49Var.setPadding(0, hm.L(7.0f), 0, 0);
        this.r = z;
        setWillNotDraw(!z);
        Switch r7 = this.f;
        if (r7 != null) {
            r7.setVisibility(8);
        }
        um umVar = this.L;
        if (umVar != null) {
            umVar.g(null, false);
        }
    }

    public final void w(CharSequence charSequence, boolean z) {
        CharSequence ellipsize;
        jo joVar = this.c;
        if (charSequence == null) {
            ellipsize = "";
        } else {
            this.R = charSequence;
            ellipsize = TextUtils.ellipsize(charSequence, joVar.getPaint(), hm.q.x / 2.5f, TextUtils.TruncateAt.END);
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
        if (this.L == null) {
            um umVar = new um(hm.L(30.0f), this);
            this.L = umVar;
            if (this.G) {
                umVar.a();
            }
        }
        this.L.h(document, 1, true);
        invalidate();
    }

    public tnb(Context context, wqb wqbVar) {
        this(20, wqbVar, context, false, false);
    }

    public tnb(int i, Context context, boolean z) {
        this(i, null, context, z, false);
    }

    public tnb(Context context) {
        this(20, null, context, false, false);
    }
}
