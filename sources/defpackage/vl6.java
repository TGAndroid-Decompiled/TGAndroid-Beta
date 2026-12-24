package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import org.telegram.ui.Components.Switch;
public final class vl6 extends FrameLayout {
    public final wl6 H;
    public final ImageView a;
    public final LinearLayout b;
    public final ac c;
    public final kp d;
    public final ImageView e;
    public final Switch f;
    public final fl2 h;
    public boolean n;
    public boolean r;
    public boolean s;
    public boolean w;
    public int x;
    public int y;

    public vl6(wl6 wl6Var, Context context) {
        super(context);
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        float f;
        float f2;
        this.H = wl6Var;
        setImportantForAccessibility(1);
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        int i7 = l8c.g6;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        n9c.s(imageView, i7, null, mode);
        imageView.setVisibility(8);
        if (xo6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        addView(imageView, mgf.d(24, 24.0f, i | 16, 20.0f, 0.0f, 20.0f, 0.0f));
        ac acVar = new ac(context, (byte) 23);
        this.c = acVar;
        acVar.setLines(1);
        acVar.setSingleLine(true);
        acVar.setEllipsize(TextUtils.TruncateAt.END);
        acVar.setTextSize(1, 16.0f);
        int i8 = l8c.A6;
        n9c.X(acVar, i8, null);
        if (xo6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        acVar.setGravity(i2);
        acVar.setImportantForAccessibility(2);
        kp kpVar = new kp(context, false, true, true);
        this.d = kpVar;
        kpVar.b(0.35f, 200L, m93.h);
        kpVar.setTypeface(cn.o());
        kpVar.setTextSize(cn.M(14.0f));
        n9c.U(kpVar, i8, null);
        kpVar.setImportantForAccessibility(2);
        ImageView imageView2 = new ImageView(context);
        this.e = imageView2;
        imageView2.setVisibility(8);
        n9c.s(imageView2, i8, null, mode);
        imageView2.setImageResource(2131230875);
        LinearLayout linearLayout = new LinearLayout(context);
        this.b = linearLayout;
        linearLayout.setOrientation(0);
        if (xo6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        linearLayout.setGravity(i3);
        if (xo6.a0) {
            linearLayout.addView(imageView2, mgf.q(16, 16, 0.0f, 16, 0, 0, 6, 0));
            linearLayout.addView(kpVar, mgf.q(-2, -2, 0.0f, 16, 0, 0, 6, 0));
            linearLayout.addView(acVar, mgf.p(-2, -2, 1.0f, 16));
        } else {
            linearLayout.addView(acVar, mgf.p(-2, -2, 1.0f, 16));
            linearLayout.addView(kpVar, mgf.q(-2, -2, 0.0f, 16, 6, 0, 0, 0));
            linearLayout.addView(imageView2, mgf.q(16, 16, 0.0f, 16, 2, 0, 0, 0));
        }
        if (xo6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        addView(linearLayout, mgf.d(-1, -2.0f, i4 | 16, 64.0f, 0.0f, 8.0f, 0.0f));
        Switch r3 = new Switch(context, null);
        this.f = r3;
        r3.setVisibility(8);
        int i9 = l8c.G6;
        int i10 = l8c.H6;
        int i11 = l8c.X5;
        r3.d(i9, i10, i11, i11);
        r3.setImportantForAccessibility(2);
        if (xo6.a0) {
            i5 = 3;
        } else {
            i5 = 5;
        }
        addView(r3, mgf.d(37, 50.0f, i5 | 16, 19.0f, 0.0f, 19.0f, 0.0f));
        fl2 fl2Var = new fl2(21, null, context);
        this.h = fl2Var;
        fl2Var.b(l8c.b7, l8c.d7, l8c.e7);
        fl2Var.setDrawUnchecked(true);
        fl2Var.a(true, false);
        fl2Var.setDrawBackgroundAsArc(10);
        fl2Var.setVisibility(8);
        fl2Var.setImportantForAccessibility(2);
        boolean z = xo6.a0;
        if (z) {
            i6 = 5;
        } else {
            i6 = 3;
        }
        int i12 = i6 | 16;
        if (z) {
            f = 0.0f;
        } else {
            f = 64.0f;
        }
        if (z) {
            f2 = 64.0f;
        } else {
            f2 = 0.0f;
        }
        addView(fl2Var, mgf.d(21, 21.0f, i12, f, 0.0f, f2, 0.0f));
        setFocusable(true);
    }

    public final int a(int r3) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vl6.a(int):int");
    }

    public final void b(boolean z, boolean z2) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        if (this.s != z) {
            this.s = z;
            fl2 fl2Var = this.h;
            Switch r1 = this.f;
            LinearLayout linearLayout = this.b;
            float f7 = 1.0f;
            ImageView imageView = this.a;
            if (z2) {
                ViewPropertyAnimator animate = imageView.animate();
                if (z) {
                    f4 = 0.5f;
                } else {
                    f4 = 1.0f;
                }
                animate.alpha(f4).setDuration(220L).start();
                ViewPropertyAnimator animate2 = linearLayout.animate();
                if (z) {
                    f5 = 0.5f;
                } else {
                    f5 = 1.0f;
                }
                animate2.alpha(f5).setDuration(220L).start();
                ViewPropertyAnimator animate3 = r1.animate();
                if (z) {
                    f6 = 0.5f;
                } else {
                    f6 = 1.0f;
                }
                animate3.alpha(f6).setDuration(220L).start();
                ViewPropertyAnimator animate4 = fl2Var.animate();
                if (z) {
                    f7 = 0.5f;
                }
                j19.t(animate4, f7, 220L);
            } else {
                if (z) {
                    f = 0.5f;
                } else {
                    f = 1.0f;
                }
                imageView.setAlpha(f);
                if (z) {
                    f2 = 0.5f;
                } else {
                    f2 = 1.0f;
                }
                linearLayout.setAlpha(f2);
                if (z) {
                    f3 = 0.5f;
                } else {
                    f3 = 1.0f;
                }
                r1.setAlpha(f3);
                if (z) {
                    f7 = 0.5f;
                }
                fl2Var.setAlpha(f7);
            }
            setEnabled(!z);
        }
    }

    public final void c(ql6 ql6Var, boolean z) {
        int d = ol6.d(true);
        int i = ql6Var.e;
        this.x = a(d & i);
        this.y = a(i);
        boolean z2 = false;
        String format = String.format("%d/%d", Integer.valueOf(this.x), Integer.valueOf(this.y));
        if (z && !xo6.a0) {
            z2 = true;
        }
        this.d.c(format, z2, true);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int i;
        super.onDraw(canvas);
        boolean z = xo6.a0;
        boolean z2 = this.r;
        ac acVar = this.c;
        if (z) {
            if (z2) {
                float M = cn.M(75.0f);
                canvas.drawRect(M - cn.M(0.66f), (getMeasuredHeight() - cn.M(20.0f)) / 2.0f, M, (cn.M(20.0f) + getMeasuredHeight()) / 2.0f, l8c.h0);
            }
            if (this.n) {
                int measuredWidth = getMeasuredWidth() - cn.M(64.0f);
                if (acVar.getTranslationX() < 0.0f) {
                    i = cn.M(-32.0f);
                } else {
                    i = 0;
                }
                canvas.drawLine(measuredWidth + i, getMeasuredHeight() - 1, 0.0f, getMeasuredHeight() - 1, l8c.h0);
                return;
            }
            return;
        }
        if (z2) {
            float measuredWidth2 = getMeasuredWidth() - cn.M(75.0f);
            canvas.drawRect(measuredWidth2 - cn.M(0.66f), (getMeasuredHeight() - cn.M(20.0f)) / 2.0f, measuredWidth2, (cn.M(20.0f) + getMeasuredHeight()) / 2.0f, l8c.h0);
        }
        if (this.n) {
            canvas.drawLine(acVar.getTranslationX() + cn.M(64.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, l8c.h0);
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        CharSequence charSequence;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        fl2 fl2Var = this.h;
        if (fl2Var.getVisibility() == 0) {
            charSequence = "android.widget.CheckBox";
        } else {
            charSequence = "android.widget.Switch";
        }
        accessibilityNodeInfo.setClassName(charSequence);
        accessibilityNodeInfo.setCheckable(true);
        accessibilityNodeInfo.setEnabled(true);
        if (fl2Var.getVisibility() == 0) {
            accessibilityNodeInfo.setChecked(fl2Var.a.q);
        } else {
            accessibilityNodeInfo.setChecked(this.f.h);
        }
        StringBuilder sb = new StringBuilder();
        sb.append(this.c.getText());
        if (this.w) {
            sb.append('\n');
            sb.append(xo6.a0("Of", null, 2131747391, Integer.valueOf(this.x), Integer.valueOf(this.y)));
        }
        accessibilityNodeInfo.setContentDescription(sb);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(50.0f), 1073741824));
    }
}
