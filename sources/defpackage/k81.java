package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class k81 extends FrameLayout implements qv7 {
    public f81 a;
    public final cyb b;
    public final TextView c;
    public final jo d;
    public final mf0 e;
    public boolean f;
    public boolean h;
    public yi2 n;

    public k81(Context context, cyb cybVar) {
        super(context);
        int i;
        int i2;
        float f;
        float f2;
        int i3;
        int i4;
        float f3;
        float f4;
        this.b = cybVar;
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setSingleLine();
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setTextSize(1, 16.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        if (ki6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setGravity(i | 16);
        izb.X(textView, gyb.A6, cybVar);
        boolean z = ki6.a0;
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
        addView(textView, l3f.d(-1, -1.0f, i5, f, 0.0f, f2, 0.0f));
        jo joVar = new jo(context, true, true, !ki6.a0);
        this.d = joVar;
        joVar.b(0.55f, 320L, f73.h);
        joVar.setTextSize(bm.M(16.0f));
        if (ki6.a0) {
            i3 = 3;
        } else {
            i3 = 5;
        }
        joVar.setGravity(i3 | 16);
        izb.U(joVar, gyb.C6, cybVar);
        boolean z2 = ki6.a0;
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
        addView(joVar, l3f.d(-2, -1.0f, i6, f3, 0.0f, f4, 0.0f));
        mf0 mf0Var = new mf0(context);
        this.e = mf0Var;
        mf0Var.getAvatarDrawable().p = 0.8f;
        addView(mf0Var, l3f.d(38, 38.0f, (ki6.a0 ? 5 : 3) | 16, 17.0f, 0.0f, 17.0f, 0.0f));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TextView textView;
        if (i == uv7.n4 && (textView = this.c) != null) {
            textView.invalidate();
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float M;
        int i;
        super.dispatchDraw(canvas);
        if (this.f) {
            if (ki6.a0) {
                M = 0.0f;
            } else {
                M = bm.M(72.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (ki6.a0) {
                i = bm.M(72.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, gyb.h0);
        }
    }

    public mf0 getImageView() {
        return this.e;
    }

    public TextView getTextView() {
        return this.c;
    }

    public jo getValueTextView() {
        return this.d;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        uv7.e().b(this, uv7.n4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        uv7.e().n(this, uv7.n4);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        String str;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        StringBuilder sb = new StringBuilder();
        sb.append((Object) this.c.getText());
        jo joVar = this.d;
        if (joVar != null && joVar.getVisibility() == 0) {
            str = "\n" + ((Object) joVar.getText());
        } else {
            str = "";
        }
        sb.append(str);
        accessibilityNodeInfo.setText(sb.toString());
        accessibilityNodeInfo.setEnabled(isEnabled());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), bm.M(50.0f) + (this.f ? 1 : 0));
        int measuredWidth = ((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight()) - bm.M(34.0f);
        int i3 = measuredWidth / 2;
        mf0 mf0Var = this.e;
        if (mf0Var.getVisibility() == 0) {
            mf0Var.measure(View.MeasureSpec.makeMeasureSpec(bm.M(38.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(38.0f), 1073741824));
        }
        jo joVar = this.d;
        if (joVar.getVisibility() == 0) {
            joVar.measure(View.MeasureSpec.makeMeasureSpec(i3, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
            measuredWidth = (measuredWidth - joVar.getMeasuredWidth()) - bm.M(8.0f);
        }
        int M = bm.M(12.0f) + joVar.getMeasuredWidth();
        boolean z = ki6.a0;
        TextView textView = this.c;
        if (z) {
            ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).leftMargin = M;
        } else {
            ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).rightMargin = M;
        }
        textView.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth - M, 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
        yi2 yi2Var = this.n;
        if (yi2Var != null) {
            yi2Var.measure(View.MeasureSpec.makeMeasureSpec(bm.M(24.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(24.0f), 1073741824));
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
        jo joVar = this.d;
        if (joVar.getVisibility() == 0) {
            if (!z && this.h) {
                f2 = 0.5f;
            }
            joVar.setAlpha(f2);
        }
    }

    public void setTextColor(int i) {
        this.c.setTextColor(i);
    }

    public void setTextValueColor(int i) {
        this.d.setTextColor(i);
    }
}
