package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
public final class k7 extends FrameLayout {
    public final byte a;
    public boolean b;
    public final Object c;

    public k7(Context context, CharSequence charSequence, String str, int i, boolean z) {
        super(context);
        this.a = (byte) 2;
        Paint paint = new Paint(1);
        this.c = paint;
        this.b = z;
        setWillNotDraw(false);
        TextView textView = new TextView(context);
        textView.setText(charSequence);
        textView.setTextSize(1, 16.0f);
        textView.setTextColor(i);
        textView.setSingleLine(true);
        textView.setGravity(16);
        if (str != null) {
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(1);
            linearLayout.setGravity(16);
            linearLayout.addView(textView, nqh.o(-2, -2));
            TextView textView2 = new TextView(context);
            SpannableStringBuilder append = new SpannableStringBuilder(str).append((CharSequence) " >");
            append.setSpan(new kq3(), append.length() - 1, append.length(), 33);
            textView2.setText(append);
            textView2.setTextSize(1, 13.0f);
            textView2.setTextColor(aje.q1(0.55f, i));
            textView2.setSingleLine(true);
            linearLayout.addView(textView2, nqh.k(0.0f, 1.0f, 0.0f, 0.0f, -2, -2));
            addView(linearLayout, nqh.d(-2, -1.0f, 3, 18.0f, 0.0f, 44.0f, 0.0f));
        } else {
            addView(textView, nqh.d(-2, -1.0f, 3, 18.0f, 0.0f, 44.0f, 0.0f));
        }
        mq1.r(paint, Paint.Style.STROKE, 1.75f);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setColor(i);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 2:
                Paint paint = (Paint) this.c;
                super.dispatchDraw(canvas);
                float height = getHeight() / 2.0f;
                if (this.b) {
                    float width = getWidth() - nm.M(26.0f);
                    canvas.drawLine(width - nm.M(5.0f), height, width - nm.M(1.5f), height + nm.M(3.5f), paint);
                    canvas.drawLine(width - nm.M(1.5f), nm.M(3.5f) + height, width + nm.M(5.5f), height - nm.M(4.0f), paint);
                    return;
                }
                return;
            default:
                super.dispatchDraw(canvas);
                return;
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        jr5 jr5Var;
        jr5 jr5Var2;
        int i;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 3:
                t54 t54Var = (t54) obj;
                o34 o34Var = t54Var.F0;
                j34 j34Var = t54Var.H0;
                h34 h34Var = t54Var.K0;
                if (!this.b && (view == j34Var || view == h34Var)) {
                    canvas.save();
                    float y = o34Var.getY() + o34Var.getMeasuredHeight() + 1.0f;
                    if (view == j34Var) {
                        y = Math.max(y, h34Var.getY() + h34Var.getMeasuredHeight() + 1.0f);
                    }
                    canvas.clipRect(0.0f, y - (nm.M(16.0f) * t54Var.a.e), getMeasuredWidth(), getMeasuredHeight());
                    boolean drawChild = super.drawChild(canvas, view, j);
                    canvas.restore();
                    return drawChild;
                }
                return super.drawChild(canvas, view, j);
            case 4:
                boolean drawChild2 = super.drawChild(canvas, view, j);
                ple pleVar = (ple) obj;
                if (view == pleVar.x0) {
                    jr5Var = ((e) pleVar).parentLayout;
                    if (jr5Var != null) {
                        jr5Var2 = ((e) pleVar).parentLayout;
                        if (pleVar.x0.getVisibility() == 0) {
                            i = (int) (pleVar.x0.getTranslationY() + pleVar.x0.getMeasuredHeight());
                        } else {
                            i = 0;
                        }
                        ((ActionBarLayout) jr5Var2).o(canvas, 255, i);
                    }
                }
                return drawChild2;
            default:
                return super.drawChild(canvas, view, j);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        switch (this.a) {
            case 3:
                super.onAttachedToWindow();
                t54 t54Var = (t54) this.c;
                t54Var.O0 = true;
                t54Var.Y();
                s34 s34Var = t54Var.X0;
                if (s34Var != null) {
                    s34Var.a();
                    return;
                }
                return;
            default:
                super.onAttachedToWindow();
                return;
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        switch (this.a) {
            case 3:
                super.onDetachedFromWindow();
                t54 t54Var = (t54) this.c;
                t54Var.O0 = false;
                t54Var.Y();
                s34 s34Var = t54Var.X0;
                if (s34Var != null) {
                    s34Var.a();
                    return;
                }
                return;
            default:
                super.onDetachedFromWindow();
                return;
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        switch (this.a) {
            case 2:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setCheckable(true);
                accessibilityNodeInfo.setChecked(this.b);
                return;
            default:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                return;
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 0:
                r7 r7Var = (r7) this.c;
                super.onLayout(z, i, i2, i3, i4);
                int i5 = 0;
                if (!ki6.a0 && r7Var.h.getVisibility() == 0) {
                    i5 = nm.M(4.0f) + r7Var.h.getMeasuredWidth();
                }
                if (r7Var.f.getVisibility() == 0) {
                    i5 += r7Var.f.getMeasuredWidth();
                }
                l7 l7Var = r7Var.e;
                l7Var.layout(i5, l7Var.getTop(), r7Var.e.getMeasuredWidth() + i5, r7Var.e.getBottom());
                return;
            default:
                super.onLayout(z, i, i2, i3, i4);
                return;
        }
    }

    @Override
    public final void onMeasure(int r18, int r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k7.onMeasure(int, int):void");
    }

    @Override
    public final void requestLayout() {
        switch (this.a) {
            case 0:
                if (!this.b) {
                    super.requestLayout();
                    return;
                }
                return;
            case 1:
                if (!this.b) {
                    super.requestLayout();
                    return;
                }
                return;
            case 2:
            case 3:
            default:
                super.requestLayout();
                return;
            case 4:
                if (!this.b) {
                    super.requestLayout();
                    return;
                }
                return;
        }
    }

    @Override
    public final void setAlpha(float f) {
        switch (this.a) {
            case 0:
                super.setAlpha(f);
                r7 r7Var = (r7) this.c;
                c7 c7Var = r7Var.s;
                if (c7Var != null && c7Var.getTag() != null) {
                    r7Var.s.setAlpha(f);
                    r7Var.s.setScaleX(f);
                    r7Var.s.setScaleY(f);
                    return;
                }
                return;
            default:
                super.setAlpha(f);
                return;
        }
    }

    @Override
    public final void setVisibility(int i) {
        switch (this.a) {
            case 0:
                super.setVisibility(i);
                r7 r7Var = (r7) this.c;
                c7 c7Var = r7Var.s;
                if (c7Var != null) {
                    c7Var.setVisibility(i);
                }
                View view = r7Var.x;
                if (view != null) {
                    view.setVisibility(i);
                }
                FrameLayout frameLayout = r7Var.a;
                if (frameLayout != null) {
                    frameLayout.setVisibility(i);
                    return;
                }
                return;
            default:
                super.setVisibility(i);
                return;
        }
    }

    public k7(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.c = obj;
    }

    public k7(t54 t54Var, Context context, boolean z) {
        super(context);
        this.a = (byte) 3;
        this.c = t54Var;
        this.b = z;
    }
}
