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
public final class m7 extends FrameLayout {
    public final byte a;
    public boolean b;
    public final Object c;

    public m7(Context context, CharSequence charSequence, String str, int i, boolean z) {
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
            linearLayout.addView(textView, g2i.o(-2, -2));
            TextView textView2 = new TextView(context);
            SpannableStringBuilder append = new SpannableStringBuilder(str).append((CharSequence) " >");
            append.setSpan(new vo3(), append.length() - 1, append.length(), 33);
            textView2.setText(append);
            textView2.setTextSize(1, 13.0f);
            textView2.setTextColor(ave.q1(0.55f, i));
            textView2.setSingleLine(true);
            linearLayout.addView(textView2, g2i.k(0.0f, 1.0f, 0.0f, 0.0f, -2, -2));
            addView(linearLayout, g2i.d(-2, -1.0f, 3, 18.0f, 0.0f, 44.0f, 0.0f));
        } else {
            addView(textView, g2i.d(-2, -1.0f, 3, 18.0f, 0.0f, 44.0f, 0.0f));
        }
        vp1.r(paint, Paint.Style.STROKE, 1.75f);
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
                    float width = getWidth() - pm.M(26.0f);
                    canvas.drawLine(width - pm.M(5.0f), height, width - pm.M(1.5f), height + pm.M(3.5f), paint);
                    canvas.drawLine(width - pm.M(1.5f), pm.M(3.5f) + height, width + pm.M(5.5f), height - pm.M(4.0f), paint);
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
        fo5 fo5Var;
        fo5 fo5Var2;
        int i;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 3:
                w34 w34Var = (w34) obj;
                v14 v14Var = w34Var.F0;
                q14 q14Var = w34Var.H0;
                o14 o14Var = w34Var.K0;
                if (!this.b && (view == q14Var || view == o14Var)) {
                    canvas.save();
                    float y = v14Var.getY() + v14Var.getMeasuredHeight() + 1.0f;
                    if (view == q14Var) {
                        y = Math.max(y, o14Var.getY() + o14Var.getMeasuredHeight() + 1.0f);
                    }
                    canvas.clipRect(0.0f, y - (pm.M(16.0f) * w34Var.a.e), getMeasuredWidth(), getMeasuredHeight());
                    boolean drawChild = super.drawChild(canvas, view, j);
                    canvas.restore();
                    return drawChild;
                }
                return super.drawChild(canvas, view, j);
            case 4:
                boolean drawChild2 = super.drawChild(canvas, view, j);
                kxe kxeVar = (kxe) obj;
                if (view == kxeVar.x0) {
                    fo5Var = ((e) kxeVar).parentLayout;
                    if (fo5Var != null) {
                        fo5Var2 = ((e) kxeVar).parentLayout;
                        if (kxeVar.x0.getVisibility() == 0) {
                            i = (int) (kxeVar.x0.getTranslationY() + kxeVar.x0.getMeasuredHeight());
                        } else {
                            i = 0;
                        }
                        ((ActionBarLayout) fo5Var2).o(canvas, 255, i);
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
                w34 w34Var = (w34) this.c;
                w34Var.O0 = true;
                w34Var.Y();
                z14 z14Var = w34Var.X0;
                if (z14Var != null) {
                    z14Var.a();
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
                w34 w34Var = (w34) this.c;
                w34Var.O0 = false;
                w34Var.Y();
                z14 z14Var = w34Var.X0;
                if (z14Var != null) {
                    z14Var.a();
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
                t7 t7Var = (t7) this.c;
                super.onLayout(z, i, i2, i3, i4);
                int i5 = 0;
                if (!rf6.a0 && t7Var.h.getVisibility() == 0) {
                    i5 = pm.M(4.0f) + t7Var.h.getMeasuredWidth();
                }
                if (t7Var.f.getVisibility() == 0) {
                    i5 += t7Var.f.getMeasuredWidth();
                }
                n7 n7Var = t7Var.e;
                n7Var.layout(i5, n7Var.getTop(), t7Var.e.getMeasuredWidth() + i5, t7Var.e.getBottom());
                return;
            default:
                super.onLayout(z, i, i2, i3, i4);
                return;
        }
    }

    @Override
    public final void onMeasure(int r18, int r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m7.onMeasure(int, int):void");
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
                t7 t7Var = (t7) this.c;
                e7 e7Var = t7Var.s;
                if (e7Var != null && e7Var.getTag() != null) {
                    t7Var.s.setAlpha(f);
                    t7Var.s.setScaleX(f);
                    t7Var.s.setScaleY(f);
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
                t7 t7Var = (t7) this.c;
                e7 e7Var = t7Var.s;
                if (e7Var != null) {
                    e7Var.setVisibility(i);
                }
                View view = t7Var.x;
                if (view != null) {
                    view.setVisibility(i);
                }
                FrameLayout frameLayout = t7Var.a;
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

    public m7(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.c = obj;
    }

    public m7(w34 w34Var, Context context, boolean z) {
        super(context);
        this.a = (byte) 3;
        this.c = w34Var;
        this.b = z;
    }
}
