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
public final class he6 extends FrameLayout {
    public final ie6 E;
    public final ImageView a;
    public final LinearLayout b;
    public final zb c;
    public final io d;
    public final ImageView e;
    public final Switch f;
    public final mi2 h;
    public boolean n;
    public boolean r;
    public boolean s;
    public boolean w;
    public int x;
    public int y;

    public he6(ie6 ie6Var, Context context) {
        super(context);
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        float f;
        float f2;
        this.E = ie6Var;
        setImportantForAccessibility(1);
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        int i7 = jwb.m6;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        hxb.s(imageView, i7, null, mode);
        imageView.setVisibility(8);
        if (jh6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        addView(imageView, b1f.d(24, 24.0f, i | 16, 20.0f, 0.0f, 20.0f, 0.0f));
        zb zbVar = new zb(context, (byte) 23);
        this.c = zbVar;
        zbVar.setLines(1);
        zbVar.setSingleLine(true);
        zbVar.setEllipsize(TextUtils.TruncateAt.END);
        zbVar.setTextSize(1, 16.0f);
        int i8 = jwb.G6;
        hxb.X(zbVar, i8, null);
        if (jh6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        zbVar.setGravity(i2);
        zbVar.setImportantForAccessibility(2);
        io ioVar = new io(context, false, true, true);
        this.d = ioVar;
        ioVar.b(0.35f, 200L, r63.h);
        ioVar.setTypeface(am.o());
        ioVar.setTextSize(am.M(14.0f));
        hxb.U(ioVar, i8, null);
        ioVar.setImportantForAccessibility(2);
        ImageView imageView2 = new ImageView(context);
        this.e = imageView2;
        imageView2.setVisibility(8);
        hxb.s(imageView2, i8, null, mode);
        imageView2.setImageResource(2131230874);
        LinearLayout linearLayout = new LinearLayout(context);
        this.b = linearLayout;
        linearLayout.setOrientation(0);
        if (jh6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        linearLayout.setGravity(i3);
        if (jh6.a0) {
            linearLayout.addView(imageView2, b1f.q(16, 16, 0.0f, 16, 0, 0, 6, 0));
            linearLayout.addView(ioVar, b1f.q(-2, -2, 0.0f, 16, 0, 0, 6, 0));
            linearLayout.addView(zbVar, b1f.p(-2, -2, 1.0f, 16));
        } else {
            linearLayout.addView(zbVar, b1f.p(-2, -2, 1.0f, 16));
            linearLayout.addView(ioVar, b1f.q(-2, -2, 0.0f, 16, 6, 0, 0, 0));
            linearLayout.addView(imageView2, b1f.q(16, 16, 0.0f, 16, 2, 0, 0, 0));
        }
        if (jh6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        addView(linearLayout, b1f.d(-1, -2.0f, i4 | 16, 64.0f, 0.0f, 8.0f, 0.0f));
        Switch r3 = new Switch(context, null);
        this.f = r3;
        r3.setVisibility(8);
        int i9 = jwb.M6;
        int i10 = jwb.N6;
        int i11 = jwb.d6;
        r3.d(i9, i10, i11, i11);
        r3.setImportantForAccessibility(2);
        if (jh6.a0) {
            i5 = 3;
        } else {
            i5 = 5;
        }
        addView(r3, b1f.d(37, 50.0f, i5 | 16, 19.0f, 0.0f, 19.0f, 0.0f));
        mi2 mi2Var = new mi2(21, null, context);
        this.h = mi2Var;
        mi2Var.b(jwb.h7, jwb.j7, jwb.k7);
        mi2Var.setDrawUnchecked(true);
        mi2Var.a(true, false);
        mi2Var.setDrawBackgroundAsArc(10);
        mi2Var.setVisibility(8);
        mi2Var.setImportantForAccessibility(2);
        boolean z = jh6.a0;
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
        addView(mi2Var, b1f.d(21, 21.0f, i12, f, 0.0f, f2, 0.0f));
        setFocusable(true);
    }

    public final int a(int r3) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.he6.a(int):int");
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
            mi2 mi2Var = this.h;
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
                ViewPropertyAnimator animate4 = mi2Var.animate();
                if (z) {
                    f7 = 0.5f;
                }
                zr8.s(animate4, f7, 220L);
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
                mi2Var.setAlpha(f7);
            }
            setEnabled(!z);
        }
    }

    public final void c(ce6 ce6Var, boolean z) {
        int d = ae6.d(true);
        int i = ce6Var.e;
        this.x = a(d & i);
        this.y = a(i);
        boolean z2 = false;
        String format = String.format("%d/%d", Integer.valueOf(this.x), Integer.valueOf(this.y));
        if (z && !jh6.a0) {
            z2 = true;
        }
        this.d.c(format, z2, true);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int i;
        super.onDraw(canvas);
        boolean z = jh6.a0;
        boolean z2 = this.r;
        zb zbVar = this.c;
        if (z) {
            if (z2) {
                float M = am.M(75.0f);
                canvas.drawRect(M - am.M(0.66f), (getMeasuredHeight() - am.M(20.0f)) / 2.0f, M, (am.M(20.0f) + getMeasuredHeight()) / 2.0f, jwb.j0);
            }
            if (this.n) {
                int measuredWidth = getMeasuredWidth() - am.M(64.0f);
                if (zbVar.getTranslationX() < 0.0f) {
                    i = am.M(-32.0f);
                } else {
                    i = 0;
                }
                canvas.drawLine(measuredWidth + i, getMeasuredHeight() - 1, 0.0f, getMeasuredHeight() - 1, jwb.j0);
                return;
            }
            return;
        }
        if (z2) {
            float measuredWidth2 = getMeasuredWidth() - am.M(75.0f);
            canvas.drawRect(measuredWidth2 - am.M(0.66f), (getMeasuredHeight() - am.M(20.0f)) / 2.0f, measuredWidth2, (am.M(20.0f) + getMeasuredHeight()) / 2.0f, jwb.j0);
        }
        if (this.n) {
            canvas.drawLine(zbVar.getTranslationX() + am.M(64.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, jwb.j0);
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        CharSequence charSequence;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        mi2 mi2Var = this.h;
        if (mi2Var.getVisibility() == 0) {
            charSequence = "android.widget.CheckBox";
        } else {
            charSequence = "android.widget.Switch";
        }
        accessibilityNodeInfo.setClassName(charSequence);
        accessibilityNodeInfo.setCheckable(true);
        accessibilityNodeInfo.setEnabled(true);
        if (mi2Var.getVisibility() == 0) {
            accessibilityNodeInfo.setChecked(mi2Var.a.q);
        } else {
            accessibilityNodeInfo.setChecked(this.f.h);
        }
        StringBuilder sb = new StringBuilder();
        sb.append(this.c.getText());
        if (this.w) {
            sb.append('\n');
            sb.append(jh6.a0("Of", null, 2131747487, Integer.valueOf(this.x), Integer.valueOf(this.y)));
        }
        accessibilityNodeInfo.setContentDescription(sb);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(am.M(50.0f), 1073741824));
    }
}
