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
public class dsb extends FrameLayout implements evb {
    public static final int W = 0;
    public boolean E;
    public final hvb F;
    public boolean G;
    public byte H;
    public boolean I;
    public float J;
    public float K;
    public cm L;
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
    public final gta a;
    public final gta b;
    public final vn c;
    public final gta d;
    public final x89 e;
    public Switch f;
    public final ImageView h;
    public byte n;
    public boolean r;
    public int s;
    public byte w;
    public int x;
    public boolean y;

    public dsb(int i, hvb hvbVar, Context context, boolean z, boolean z2) {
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
        this.F = hvbVar;
        this.n = i;
        gta gtaVar = new gta(context);
        this.a = gtaVar;
        if (z) {
            i2 = lvb.j5;
        } else {
            i2 = lvb.G6;
        }
        jwb.W(gtaVar, i2, hvbVar);
        gtaVar.setTextSize(16);
        if (ag6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        gtaVar.setGravity(i3);
        gtaVar.setImportantForAccessibility(2);
        addView(gtaVar, j0f.c(-1.0f, -2));
        gta gtaVar2 = new gta(context);
        this.b = gtaVar2;
        if (z) {
            i4 = lvb.p5;
        } else {
            i4 = lvb.y6;
        }
        jwb.W(gtaVar2, i4, hvbVar);
        gtaVar2.setTextSize(13);
        if (ag6.a0) {
            i5 = 5;
        } else {
            i5 = 3;
        }
        gtaVar2.setGravity(i5);
        gtaVar2.setImportantForAccessibility(2);
        addView(gtaVar2, j0f.c(-1.0f, -2));
        vn vnVar = new vn(context, false, true, true);
        this.c = vnVar;
        if (z) {
            i6 = lvb.n5;
        } else {
            i6 = lvb.I6;
        }
        jwb.U(vnVar, i6, hvbVar);
        vnVar.setPadding(0, pl.M(18.0f), 0, pl.M(18.0f));
        vnVar.setTextSize(pl.M(16.0f));
        if (ag6.a0) {
            i7 = 3;
        } else {
            i7 = 5;
        }
        vnVar.setGravity(i7);
        vnVar.setImportantForAccessibility(2);
        vnVar.setTranslationY(pl.M(-2.0f));
        addView(vnVar);
        gta gtaVar3 = new gta(context);
        this.d = gtaVar3;
        Boolean bool = Boolean.FALSE;
        if (!gtaVar3.Q) {
            gtaVar3.p0 = true;
            gtaVar3.r0 = bool;
            gtaVar3.m();
            gtaVar3.b();
        }
        gtaVar3.s0 = 18;
        gtaVar3.m();
        if (z) {
            i8 = lvb.n5;
        } else {
            i8 = lvb.I6;
        }
        jwb.W(gtaVar3, i8, hvbVar);
        if (ag6.a0) {
            i9 = 3;
        } else {
            i9 = 5;
        }
        gtaVar3.setGravity(i9);
        gtaVar3.setTextSize(16);
        gtaVar3.setImportantForAccessibility(2);
        gtaVar3.setVisibility(8);
        addView(gtaVar3);
        ?? imageView = new ImageView(context);
        this.e = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        if (z) {
            i10 = lvb.J5;
        } else {
            i10 = lvb.m6;
        }
        jwb.s(imageView, i10, hvbVar, PorterDuff.Mode.SRC_IN);
        addView(imageView);
        ImageView imageView2 = new ImageView(context);
        this.h = imageView2;
        imageView2.setScaleType(scaleType);
        addView(imageView2);
        if (z2) {
            Switch r3 = new Switch(context, hvbVar);
            this.f = r3;
            int i11 = lvb.M6;
            int i12 = lvb.N6;
            int i13 = lvb.d6;
            r3.d(i11, i12, i13, i13);
            addView(this.f, j0f.d(37, 20.0f, (ag6.a0 ? 3 : 5) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
        }
        setFocusable(true);
    }

    public static SpannableStringBuilder b(String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        spannableStringBuilder.append((CharSequence) "  d");
        pi4 pi4Var = new pi4();
        pi4Var.f = lvb.w0(null, lvb.Ck, false);
        pi4Var.n = false;
        spannableStringBuilder.setSpan(pi4Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
        return spannableStringBuilder;
    }

    public final void a() {
        int i;
        gta gtaVar = this.a;
        if (gtaVar.getTag() instanceof Integer) {
            i = ((Integer) gtaVar.getTag()).intValue();
        } else {
            i = lvb.G6;
        }
        hvb hvbVar = this.F;
        int v0 = lvb.v0(i, hvbVar);
        if (i != lvb.j5 && i != lvb.G6) {
            v0 = e(v0);
        }
        if (this.N) {
            gtaVar.setTextColor(v0);
        }
        if (this.O) {
            x89 x89Var = this.e;
            if (x89Var.getTag() instanceof Integer) {
                int intValue = ((Integer) x89Var.getTag()).intValue();
                int v02 = lvb.v0(intValue, hvbVar);
                if (intValue != lvb.J5 && intValue != lvb.m6) {
                    v02 = e(v02);
                }
                if (v02 != this.P || x89Var.getColorFilter() != this.Q) {
                    this.P = v02;
                    PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(v02, PorterDuff.Mode.SRC_IN);
                    this.Q = porterDuffColorFilter;
                    x89Var.setColorFilter(porterDuffColorFilter);
                }
            }
        }
        this.b.setTextColor(e(lvb.v0(lvb.y6, hvbVar)));
        int i2 = lvb.I6;
        this.c.setTextColor(e(lvb.v0(i2, hvbVar)));
        this.d.setTextColor(e(lvb.v0(i2, hvbVar)));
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
                paint.setColor(lvb.v0(lvb.O5, this.F));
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
            RectF rectF = pl.P;
            rectF.set((getMeasuredWidth() - pl.M(21.0f)) - pl.M(this.H), measuredHeight - pl.M(3.0f), getMeasuredWidth() - pl.M(21.0f), pl.M(3.0f) + measuredHeight);
            if (ag6.a0) {
                rectF.left = getMeasuredWidth() - rectF.left;
                rectF.right = getMeasuredWidth() - rectF.right;
            }
            canvas.drawRoundRect(rectF, pl.M(3.0f), pl.M(3.0f), this.T);
            invalidate();
        }
        float f8 = 1.0f - this.K;
        cm cmVar = this.L;
        if (cmVar == null) {
            e = 1.0f;
        } else {
            e = 1.0f - cmVar.e();
        }
        float f9 = f8 * e;
        if (isEnabled()) {
            f2 = 1.0f;
        } else {
            f2 = 0.5f;
        }
        this.c.setAlpha(f9 * f2);
        float f10 = 1.0f - this.K;
        cm cmVar2 = this.L;
        if (cmVar2 == null) {
            e2 = 1.0f;
        } else {
            e2 = 1.0f - cmVar2.e();
        }
        float f11 = f10 * e2;
        if (!isEnabled()) {
            f3 = 0.5f;
        }
        this.d.setAlpha(f11 * f3);
        super.dispatchDraw(canvas);
        cm cmVar3 = this.L;
        if (cmVar3 != null) {
            cmVar3.setBounds((getWidth() - this.L.s) - pl.M(18.0f), (getHeight() - this.L.s) / 2, getWidth() - pl.M(18.0f), (getHeight() + this.L.s) / 2);
            this.L.draw(canvas);
        }
    }

    public final void f(int i, int i2, int i3) {
        float f;
        boolean o;
        this.s = c(true);
        x89 x89Var = this.e;
        x89Var.setVisibility(0);
        x89Var.setPadding(pl.M(2.0f), pl.M(2.0f), pl.M(2.0f), pl.M(2.0f));
        if (ag6.a0) {
            f = 0.0f;
        } else {
            f = -3.0f;
        }
        x89Var.setTranslationX(pl.M(f));
        x89Var.setImageResource(i3);
        this.O = false;
        x89Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        hvb hvbVar = this.F;
        if (hvbVar != null) {
            o = hvbVar.b();
        } else {
            o = lvb.I.o();
        }
        ba7 ba7Var = new ba7((byte) 1);
        ba7Var.b(i, i2);
        ba7Var.b = o;
        x89Var.setBackground(ba7Var);
    }

    public final void g(int i, int i2) {
        hvb hvbVar = this.F;
        int v0 = lvb.v0(i2, hvbVar);
        gta gtaVar = this.a;
        gtaVar.setTextColor(v0);
        gtaVar.setTag(Integer.valueOf(i2));
        this.N = true;
        if (i >= 0) {
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(lvb.v0(i, hvbVar), PorterDuff.Mode.SRC_IN);
            x89 x89Var = this.e;
            x89Var.setColorFilter(porterDuffColorFilter);
            x89Var.setTag(Integer.valueOf(i));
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

    public x89 getImageView() {
        return this.e;
    }

    public gta getTextView() {
        return this.a;
    }

    public ImageView getValueImageView() {
        return this.h;
    }

    public vn getValueTextView() {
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
        gta gtaVar = this.a;
        if (i <= 0) {
            gtaVar.i(null);
            return;
        }
        gtaVar.i(new pc(i, this.F, getContext(), false));
        gtaVar.setDrawablePadding(pl.M(6.0f));
    }

    public final void k(CharSequence charSequence, boolean z) {
        this.x = getDefaultImageLeft();
        gta gtaVar = this.a;
        gtaVar.l(charSequence, false);
        gtaVar.i(null);
        this.R = null;
        vn vnVar = this.c;
        vnVar.c(null, false, true);
        this.e.setVisibility(8);
        vnVar.setVisibility(8);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        this.r = z;
        setWillNotDraw(!z);
        cm cmVar = this.L;
        if (cmVar != null) {
            cmVar.g(null, false);
        }
    }

    public final void l(CharSequence charSequence, boolean z, boolean z2) {
        this.x = getDefaultImageLeft();
        this.s = c(false);
        gta gtaVar = this.a;
        gtaVar.l(charSequence, false);
        gtaVar.i(null);
        this.e.setVisibility(8);
        this.h.setVisibility(8);
        this.r = z2;
        Switch r6 = this.f;
        if (r6 != null) {
            r6.setVisibility(0);
            this.f.c(z, false);
        }
        setWillNotDraw(!this.r);
        cm cmVar = this.L;
        if (cmVar != null) {
            cmVar.g(null, false);
        }
    }

    public final void m(String str, boolean z, int i, int i2, boolean z2) {
        int i3;
        this.x = getDefaultImageLeft();
        this.s = c(false);
        gta gtaVar = this.a;
        gtaVar.l(str, false);
        gtaVar.i(null);
        this.c.setVisibility(8);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        f(i2, i2, i);
        if (this.f == null) {
            Switch r11 = new Switch(getContext(), this.F);
            this.f = r11;
            int i4 = lvb.M6;
            int i5 = lvb.N6;
            int i6 = lvb.d6;
            r11.d(i4, i5, i6, i6);
            Switch r112 = this.f;
            if (ag6.a0) {
                i3 = 3;
            } else {
                i3 = 5;
            }
            addView(r112, j0f.d(37, 20.0f, i3 | 16, 22.0f, 0.0f, 22.0f, 0.0f));
        }
        Switch r113 = this.f;
        if (r113 != null) {
            r113.setVisibility(0);
            this.f.c(z, false);
        }
        this.r = z2;
        setWillNotDraw(!z2);
        cm cmVar = this.L;
        if (cmVar != null) {
            cmVar.g(null, false);
        }
    }

    public final void n(int i, String str, boolean z) {
        this.x = getDefaultImageLeft();
        this.s = c(false);
        gta gtaVar = this.a;
        gtaVar.l(str, false);
        gtaVar.i(null);
        this.c.setVisibility(8);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        Switch r1 = this.f;
        if (r1 != null) {
            r1.setVisibility(0);
            this.f.c(z, false);
        }
        x89 x89Var = this.e;
        x89Var.setVisibility(0);
        x89Var.setPadding(0, pl.M(7.0f), 0, 0);
        x89Var.setImageResource(i);
        this.r = false;
        setWillNotDraw(true);
        cm cmVar = this.L;
        if (cmVar != null) {
            cmVar.g(null, false);
        }
    }

    public final void o(int i, CharSequence charSequence, boolean z) {
        this.x = getDefaultImageLeft();
        this.s = c(false);
        gta gtaVar = this.a;
        gtaVar.l(charSequence, false);
        gtaVar.i(null);
        this.R = null;
        vn vnVar = this.c;
        vnVar.c(null, false, true);
        x89 x89Var = this.e;
        x89Var.setImageResource(i);
        x89Var.setVisibility(0);
        vnVar.setVisibility(8);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        x89Var.setPadding(0, pl.M(7.0f), 0, 0);
        this.r = z;
        setWillNotDraw(!z);
        cm cmVar = this.L;
        if (cmVar != null) {
            cmVar.g(null, false);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.G = true;
        cm cmVar = this.L;
        if (cmVar != null) {
            cmVar.a();
        }
    }

    @Override
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.G = false;
        cm cmVar = this.L;
        if (cmVar != null) {
            cmVar.b();
        }
    }

    @Override
    public void onDraw(Canvas canvas) {
        Paint paint;
        int i;
        float f;
        if (this.r) {
            hvb hvbVar = this.F;
            if (hvbVar != null) {
                paint = hvbVar.e("paintDivider");
            } else {
                paint = null;
            }
            if (paint == null) {
                paint = lvb.j0;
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
            int M = pl.M(i);
            if (ag6.a0) {
                f = 0.0f;
            } else {
                f = M;
            }
            float f2 = f;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (!ag6.a0) {
                M = 0;
            }
            canvas.drawLine(f2, measuredHeight, measuredWidth - M, getMeasuredHeight() - 1, paint2);
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        gta gtaVar = this.a;
        CharSequence text = gtaVar.getText();
        boolean isEmpty = TextUtils.isEmpty(text);
        vn vnVar = this.c;
        if (!isEmpty) {
            CharSequence text2 = vnVar.getText();
            if (!TextUtils.isEmpty(text2)) {
                text = TextUtils.concat(text, ": ", text2);
            }
        }
        if (this.f != null) {
            accessibilityNodeInfo.setClassName("android.widget.Switch");
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(this.f.h);
            StringBuilder sb = new StringBuilder();
            sb.append(gtaVar.getText());
            if (!TextUtils.isEmpty(vnVar.getText())) {
                sb.append('\n');
                sb.append(vnVar.getText());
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
        gta gtaVar = this.d;
        int textHeight = gtaVar.getTextHeight();
        vn vnVar = this.c;
        int max = ((i8 - Math.max(textHeight, vnVar.getTextHeight())) / 2) + 1;
        if (ag6.a0) {
            measuredWidth = pl.M(this.n - 6);
        } else {
            measuredWidth = (i9 - vnVar.getMeasuredWidth()) - pl.M(this.n - 6);
        }
        if (this.E && !ag6.a0) {
            measuredWidth = (i9 - vnVar.getMeasuredWidth()) - pl.M(this.n);
        }
        vnVar.layout(measuredWidth, max, vnVar.getMeasuredWidth() + measuredWidth, vnVar.getMeasuredHeight() + max);
        if (ag6.a0) {
            measuredWidth2 = pl.M(this.n - 6);
        } else {
            measuredWidth2 = (i9 - gtaVar.getMeasuredWidth()) - pl.M(this.n - 6);
        }
        gtaVar.layout(measuredWidth2, max, gtaVar.getMeasuredWidth() + measuredWidth2, gtaVar.getMeasuredHeight() + max);
        boolean z2 = ag6.a0;
        x89 x89Var = this.e;
        gta gtaVar2 = this.a;
        if (z2) {
            int measuredWidth6 = getMeasuredWidth() - gtaVar2.getMeasuredWidth();
            if (x89Var.getVisibility() == 0) {
                i7 = this.s;
            } else {
                i7 = this.n;
            }
            M = measuredWidth6 - pl.M(i7);
        } else {
            if (x89Var.getVisibility() == 0) {
                i5 = this.s;
            } else {
                i5 = this.n;
            }
            M = pl.M(i5);
        }
        gta gtaVar3 = this.b;
        if (gtaVar3.getVisibility() == 0) {
            if (this.w > 50) {
                i6 = 4;
            } else {
                i6 = 2;
            }
            float f2 = i6;
            int M2 = pl.M(1.0f) + xq8.D(f2, (i8 - gtaVar2.getTextHeight()) - gtaVar3.getTextHeight(), 2);
            gtaVar2.layout(M, M2, gtaVar2.getMeasuredWidth() + M, gtaVar2.getMeasuredHeight() + M2);
            int M3 = pl.M(f2) + gtaVar2.getTextHeight() + M2;
            gtaVar3.layout(M, M3, gtaVar3.getMeasuredWidth() + M, gtaVar3.getMeasuredHeight() + M3);
        } else {
            int M4 = pl.M(1.0f) + ((i8 - gtaVar2.getTextHeight()) / 2);
            gtaVar2.layout(M, M4, gtaVar2.getMeasuredWidth() + M, gtaVar2.getMeasuredHeight() + M4);
        }
        if (x89Var.getVisibility() == 0) {
            if (this.w > 50) {
                f = 0.0f;
            } else {
                f = 2.0f;
            }
            int M5 = pl.M(1.0f) + ((((i8 - x89Var.getMeasuredHeight()) / 2) + pl.M(f)) - x89Var.getPaddingTop());
            if (!ag6.a0) {
                measuredWidth5 = pl.M(this.x);
            } else {
                measuredWidth5 = (i9 - x89Var.getMeasuredWidth()) - pl.M(this.x);
            }
            x89Var.layout(measuredWidth5, M5, x89Var.getMeasuredWidth() + measuredWidth5, x89Var.getMeasuredHeight() + M5);
        }
        ImageView imageView = this.h;
        if (imageView.getVisibility() == 0) {
            int M6 = pl.M(1.0f) + ((i8 - imageView.getMeasuredHeight()) / 2);
            if (ag6.a0) {
                measuredWidth4 = pl.M(23.0f);
            } else {
                measuredWidth4 = (i9 - imageView.getMeasuredWidth()) - pl.M(23.0f);
            }
            imageView.layout(measuredWidth4, M6, imageView.getMeasuredWidth() + measuredWidth4, imageView.getMeasuredHeight() + M6);
        }
        Switch r9 = this.f;
        if (r9 != null && r9.getVisibility() == 0) {
            int measuredHeight = (i8 - this.f.getMeasuredHeight()) / 2;
            if (ag6.a0) {
                measuredWidth3 = pl.M(22.0f);
            } else {
                measuredWidth3 = (i9 - this.f.getMeasuredWidth()) - pl.M(22.0f);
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
        int M = pl.M(this.w);
        int i7 = this.M;
        vn vnVar = this.c;
        if (i7 != 0 && i7 != size && (charSequence = this.R) != null) {
            vnVar.c(TextUtils.ellipsize(charSequence, vnVar.getPaint(), pl.q.x / 2.5f, TextUtils.TruncateAt.END), false, true);
        }
        this.M = size;
        boolean z = this.E;
        byte b = this.n;
        gta gtaVar = this.b;
        gta gtaVar2 = this.d;
        gta gtaVar3 = this.a;
        if (z) {
            gtaVar3.measure(xq8.f(b + 71, size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(pl.M(20.0f), 1073741824));
            gtaVar.measure(xq8.f(this.n + 71, size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(pl.M(20.0f), 1073741824));
            int M2 = (size - pl.M(this.n + 103)) - gtaVar3.getTextWidth();
            if (ag6.a0) {
                i5 = Integer.MIN_VALUE;
            } else {
                i5 = 1073741824;
            }
            vnVar.measure(View.MeasureSpec.makeMeasureSpec(M2, i5), View.MeasureSpec.makeMeasureSpec(pl.M(20.0f), 1073741824));
            int M3 = (size - pl.M(this.n + 103)) - gtaVar3.getTextWidth();
            if (ag6.a0) {
                i6 = Integer.MIN_VALUE;
            } else {
                i6 = 1073741824;
            }
            gtaVar2.measure(View.MeasureSpec.makeMeasureSpec(M3, i6), View.MeasureSpec.makeMeasureSpec(pl.M(20.0f), 1073741824));
        } else {
            int M4 = size - pl.M(b);
            if (ag6.a0) {
                i3 = Integer.MIN_VALUE;
            } else {
                i3 = 1073741824;
            }
            vnVar.measure(View.MeasureSpec.makeMeasureSpec(M4, i3), View.MeasureSpec.makeMeasureSpec(pl.M(20.0f), 1073741824));
            int M5 = size - pl.M(this.n);
            if (ag6.a0) {
                i4 = Integer.MIN_VALUE;
            } else {
                i4 = 1073741824;
            }
            gtaVar2.measure(View.MeasureSpec.makeMeasureSpec(M5, i4), View.MeasureSpec.makeMeasureSpec(pl.M(20.0f), 1073741824));
            int max = Math.max(vnVar.d(), gtaVar2.getTextWidth());
            gtaVar3.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, (size - pl.M(this.n + 71)) - max), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(pl.M(20.0f), 1073741824));
            gtaVar.measure(View.MeasureSpec.makeMeasureSpec((size - pl.M(this.n + 71)) - max, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(pl.M(20.0f), 1073741824));
        }
        x89 x89Var = this.e;
        if (x89Var.getVisibility() == 0) {
            x89Var.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(M, Integer.MIN_VALUE));
        }
        ImageView imageView = this.h;
        if (imageView.getVisibility() == 0) {
            imageView.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(M, Integer.MIN_VALUE));
        }
        Switch r0 = this.f;
        if (r0 != null) {
            r0.measure(View.MeasureSpec.makeMeasureSpec(pl.M(37.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(pl.M(20.0f), 1073741824));
        }
        setMeasuredDimension(size, M + (this.r ? 1 : 0));
    }

    public final void p(CharSequence charSequence, Drawable drawable, boolean z) {
        this.s = c(false);
        this.x = 18;
        gta gtaVar = this.a;
        gtaVar.l(charSequence, false);
        gtaVar.i(null);
        this.R = null;
        vn vnVar = this.c;
        vnVar.c(null, false, true);
        x89 x89Var = this.e;
        x89Var.setColorFilter((ColorFilter) null);
        if (drawable instanceof u89) {
            x89Var.setAnimation((u89) drawable);
        } else {
            x89Var.setImageDrawable(drawable);
        }
        x89Var.setVisibility(0);
        vnVar.setVisibility(8);
        this.h.setVisibility(8);
        x89Var.setPadding(0, pl.M(6.0f), 0, 0);
        this.r = z;
        setWillNotDraw(!z);
        cm cmVar = this.L;
        if (cmVar != null) {
            cmVar.g(null, false);
        }
    }

    public final void q(CharSequence charSequence, CharSequence charSequence2, boolean z, boolean z2) {
        CharSequence ellipsize;
        this.x = getDefaultImageLeft();
        this.s = c(false);
        gta gtaVar = this.a;
        gtaVar.l(charSequence, false);
        gtaVar.i(null);
        this.R = charSequence2;
        vn vnVar = this.c;
        if (charSequence2 == null) {
            ellipsize = null;
        } else {
            ellipsize = TextUtils.ellipsize(charSequence2, vnVar.getPaint(), pl.q.x / 2.5f, TextUtils.TruncateAt.END);
        }
        vnVar.c(ellipsize, z, true);
        vnVar.setVisibility(0);
        this.d.setVisibility(8);
        this.e.setVisibility(8);
        this.h.setVisibility(8);
        this.r = z2;
        setWillNotDraw(!z2);
        Switch r7 = this.f;
        if (r7 != null) {
            r7.setVisibility(8);
        }
        cm cmVar = this.L;
        if (cmVar != null) {
            cmVar.g(null, false);
        }
    }

    public final void r(String str, String str2, boolean z, int i, int i2, int i3, boolean z2) {
        this.x = getDefaultImageLeft();
        this.s = c(false);
        gta gtaVar = this.a;
        gtaVar.l(str, false);
        gtaVar.i(null);
        this.R = str2;
        vn vnVar = this.c;
        vnVar.c(TextUtils.ellipsize(str2, vnVar.getPaint(), pl.q.x / 2.5f, TextUtils.TruncateAt.END), z, true);
        vnVar.setVisibility(0);
        this.d.setVisibility(8);
        f(i2, i3, i);
        this.h.setVisibility(8);
        this.r = z2;
        setWillNotDraw(!z2);
        Switch r7 = this.f;
        if (r7 != null) {
            r7.setVisibility(8);
        }
        cm cmVar = this.L;
        if (cmVar != null) {
            cmVar.g(null, false);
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
        gta gtaVar = this.b;
        if (!isEmpty) {
            gtaVar.setVisibility(0);
            gtaVar.l(charSequence, false);
            return;
        }
        gtaVar.setVisibility(8);
    }

    public void setTextColor(int i) {
        this.N = false;
        this.a.setTextColor(i);
    }

    public void setValueSticker(String str) {
        if (this.L == null) {
            cm cmVar = new cm(pl.M(30.0f), this);
            this.L = cmVar;
            if (this.G) {
                cmVar.a();
            }
        }
        ImageReceiver imageReceiver = new ImageReceiver(this);
        if (isAttachedToWindow()) {
            imageReceiver.I();
        }
        addOnAttachStateChangeListener(new sn8(imageReceiver, (byte) 1));
        imageReceiver.e0(str, "30_30", null, null, 0L);
        this.L.g(new nk5(imageReceiver, (byte) 7), true);
        invalidate();
    }

    public final void t(CharSequence charSequence, CharSequence charSequence2, Drawable drawable, boolean z) {
        this.s = c(false);
        this.x = 18;
        gta gtaVar = this.a;
        gtaVar.l(charSequence, false);
        gtaVar.i(null);
        this.R = charSequence2;
        vn vnVar = this.c;
        vnVar.c(charSequence2, false, true);
        x89 x89Var = this.e;
        x89Var.setColorFilter((ColorFilter) null);
        if (drawable instanceof u89) {
            x89Var.setAnimation((u89) drawable);
        } else {
            x89Var.setImageDrawable(drawable);
        }
        x89Var.setVisibility(0);
        vnVar.setVisibility(0);
        this.h.setVisibility(8);
        x89Var.setPadding(0, pl.M(6.0f), 0, 0);
        this.r = z;
        setWillNotDraw(!z);
        cm cmVar = this.L;
        if (cmVar != null) {
            cmVar.g(null, false);
        }
    }

    public final void u(CharSequence charSequence, CharSequence charSequence2, boolean z, int i, boolean z2) {
        this.x = getDefaultImageLeft();
        this.s = c(false);
        gta gtaVar = this.a;
        gtaVar.l(charSequence, false);
        gtaVar.i(null);
        x89 x89Var = this.e;
        x89Var.setVisibility(0);
        vn vnVar = this.c;
        if (charSequence2 != null) {
            float h = ok5.h(charSequence, gtaVar.getTextPaint());
            this.R = charSequence2;
            vnVar.c(TextUtils.ellipsize(charSequence2, vnVar.getPaint(), (int) Math.max(1.0f, pl.q.x - ((h + pl.M(this.s)) + pl.M(16.0f))), TextUtils.TruncateAt.END), z, true);
        } else {
            vnVar.c("", z, true);
        }
        vnVar.setVisibility(0);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        x89Var.setTranslationX(0.0f);
        x89Var.setTranslationY(0.0f);
        x89Var.setPadding(0, pl.M(7.0f), 0, 0);
        x89Var.setImageResource(i);
        this.r = z2;
        setWillNotDraw(!z2);
        Switch r9 = this.f;
        if (r9 != null) {
            r9.setVisibility(8);
        }
        cm cmVar = this.L;
        if (cmVar != null) {
            cmVar.g(null, false);
        }
    }

    @Override
    public final void updateColors() {
        hvb hvbVar = this.F;
        if (!this.N && !this.O) {
            try {
                int v0 = lvb.v0(lvb.y6, hvbVar);
                int v02 = lvb.v0(lvb.I6, hvbVar);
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
                ef4.g(e3, true);
                return;
            }
        }
        try {
            a();
        } catch (Exception e4) {
            ef4.g(e4, true);
        }
    }

    public final void v(CharSequence charSequence, Drawable drawable, boolean z) {
        this.x = getDefaultImageLeft();
        this.s = c(false);
        gta gtaVar = this.a;
        gtaVar.l(charSequence, false);
        gtaVar.i(null);
        this.R = null;
        vn vnVar = this.c;
        vnVar.c(null, false, true);
        ImageView imageView = this.h;
        imageView.setVisibility(0);
        imageView.setImageDrawable(drawable);
        vnVar.setVisibility(8);
        this.d.setVisibility(8);
        x89 x89Var = this.e;
        x89Var.setVisibility(8);
        x89Var.setPadding(0, pl.M(7.0f), 0, 0);
        this.r = z;
        setWillNotDraw(!z);
        Switch r7 = this.f;
        if (r7 != null) {
            r7.setVisibility(8);
        }
        cm cmVar = this.L;
        if (cmVar != null) {
            cmVar.g(null, false);
        }
    }

    public final void w(CharSequence charSequence, boolean z) {
        CharSequence ellipsize;
        vn vnVar = this.c;
        if (charSequence == null) {
            ellipsize = "";
        } else {
            this.R = charSequence;
            ellipsize = TextUtils.ellipsize(charSequence, vnVar.getPaint(), pl.q.x / 2.5f, TextUtils.TruncateAt.END);
        }
        vnVar.c(ellipsize, z, true);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public int e(int i) {
        return i;
    }

    public void setValueSticker(TLRPC.Document document) {
        if (this.L == null) {
            cm cmVar = new cm(pl.M(30.0f), this);
            this.L = cmVar;
            if (this.G) {
                cmVar.a();
            }
        }
        this.L.h(document, 1, true);
        invalidate();
    }

    public dsb(Context context, hvb hvbVar) {
        this(20, hvbVar, context, false, false);
    }

    public dsb(int i, Context context, boolean z) {
        this(i, null, context, z, false);
    }

    public dsb(Context context) {
        this(20, null, context, false, false);
    }
}
