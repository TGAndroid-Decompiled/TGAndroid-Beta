package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class g81 extends FrameLayout implements ss7 {
    public a81 a;
    public final wue b;
    public final TextView c;
    public final xo d;
    public final wf0 e;
    public boolean f;
    public boolean h;
    public xg2 n;

    public g81(Context context, wue wueVar) {
        super(context);
        int i;
        int i2;
        float f;
        float f2;
        int i3;
        int i4;
        float f3;
        float f4;
        this.b = wueVar;
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setSingleLine();
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setTextSize(1, 16.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        if (rf6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setGravity(i | 16);
        bwe.X(textView, ave.A6, wueVar);
        boolean z = rf6.a0;
        if (z) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        int i5 = i2 | 48;
        if (z) {
            f = 21.0f;
        } else {
            f = 72.0f;
        }
        if (z) {
            f2 = 72.0f;
        } else {
            f2 = 21.0f;
        }
        addView(textView, g2i.d(-1, -1.0f, i5, f, 0.0f, f2, 0.0f));
        xo xoVar = new xo(context, true, true, !rf6.a0);
        this.d = xoVar;
        xoVar.b(0.55f, 320L, t43.h);
        xoVar.setTextSize(pm.M(16.0f));
        if (rf6.a0) {
            i3 = 3;
        } else {
            i3 = 5;
        }
        xoVar.setGravity(i3 | 16);
        bwe.U(xoVar, ave.C6, wueVar);
        boolean z2 = rf6.a0;
        if (z2) {
            i4 = 3;
        } else {
            i4 = 5;
        }
        int i6 = i4 | 48;
        if (z2) {
            f3 = 21.0f;
        } else {
            f3 = 72.0f;
        }
        if (z2) {
            f4 = 72.0f;
        } else {
            f4 = 21.0f;
        }
        addView(xoVar, g2i.d(-2, -1.0f, i6, f3, 0.0f, f4, 0.0f));
        wf0 wf0Var = new wf0(context);
        this.e = wf0Var;
        wf0Var.getAvatarDrawable().p = 0.8f;
        addView(wf0Var, g2i.d(38, 38.0f, (rf6.a0 ? 5 : 3) | 16, 17.0f, 0.0f, 17.0f, 0.0f));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TextView textView;
        if (i == ws7.r4 && (textView = this.c) != null) {
            textView.invalidate();
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float M;
        int i;
        super.dispatchDraw(canvas);
        if (this.f) {
            if (rf6.a0) {
                M = 0.0f;
            } else {
                M = pm.M(72.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (rf6.a0) {
                i = pm.M(72.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, ave.h0);
        }
    }

    public wf0 getImageView() {
        return this.e;
    }

    public TextView getTextView() {
        return this.c;
    }

    public xo getValueTextView() {
        return this.d;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ws7.e().b(this, ws7.r4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ws7.e().n(this, ws7.r4);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        String str;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        StringBuilder sb = new StringBuilder();
        sb.append((Object) this.c.getText());
        xo xoVar = this.d;
        if (xoVar != null && xoVar.getVisibility() == 0) {
            str = "\n" + ((Object) xoVar.getText());
        } else {
            str = "";
        }
        sb.append(str);
        accessibilityNodeInfo.setText(sb.toString());
        accessibilityNodeInfo.setEnabled(isEnabled());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), pm.M(50.0f) + (this.f ? 1 : 0));
        int measuredWidth = ((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight()) - pm.M(34.0f);
        int i3 = measuredWidth / 2;
        wf0 wf0Var = this.e;
        if (wf0Var.getVisibility() == 0) {
            wf0Var.measure(View.MeasureSpec.makeMeasureSpec(pm.M(38.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(pm.M(38.0f), 1073741824));
        }
        xo xoVar = this.d;
        if (xoVar.getVisibility() == 0) {
            xoVar.measure(View.MeasureSpec.makeMeasureSpec(i3, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
            measuredWidth = (measuredWidth - xoVar.getMeasuredWidth()) - pm.M(8.0f);
        }
        int M = pm.M(12.0f) + xoVar.getMeasuredWidth();
        boolean z = rf6.a0;
        TextView textView = this.c;
        if (z) {
            ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).leftMargin = M;
        } else {
            ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).rightMargin = M;
        }
        textView.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth - M, 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
        xg2 xg2Var = this.n;
        if (xg2Var != null) {
            xg2Var.measure(View.MeasureSpec.makeMeasureSpec(pm.M(24.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(pm.M(24.0f), 1073741824));
        }
    }

    public void setCanDisable(boolean z) {
        this.h = z;
    }

    @Override
    public void setEnabled(boolean z) {
        float f;
        super.setEnabled(z);
        float f2 = 1.0f;
        if (!z && this.h) {
            f = 0.5f;
        } else {
            f = 1.0f;
        }
        this.c.setAlpha(f);
        xo xoVar = this.d;
        if (xoVar.getVisibility() == 0) {
            if (!z && this.h) {
                f2 = 0.5f;
            }
            xoVar.setAlpha(f2);
        }
    }

    public void setTextColor(int i) {
        this.c.setTextColor(i);
    }

    public void setTextValueColor(int i) {
        this.d.setTextColor(i);
    }
}
