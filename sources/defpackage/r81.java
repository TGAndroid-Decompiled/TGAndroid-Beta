package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class r81 extends FrameLayout implements uv7 {
    public l81 a;
    public final wie b;
    public final TextView c;
    public final vo d;
    public final cg0 e;
    public boolean f;
    public boolean h;
    public ji2 n;

    public r81(Context context, wie wieVar) {
        super(context);
        int i;
        int i2;
        float f;
        float f2;
        int i3;
        int i4;
        float f3;
        float f4;
        this.b = wieVar;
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
        cke.X(textView, aje.A6, wieVar);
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
        addView(textView, nqh.d(-1, -1.0f, i5, f, 0.0f, f2, 0.0f));
        vo voVar = new vo(context, true, true, !ki6.a0);
        this.d = voVar;
        voVar.b(0.55f, 320L, h63.h);
        voVar.setTextSize(nm.M(16.0f));
        if (ki6.a0) {
            i3 = 3;
        } else {
            i3 = 5;
        }
        voVar.setGravity(i3 | 16);
        cke.U(voVar, aje.C6, wieVar);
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
        addView(voVar, nqh.d(-2, -1.0f, i6, f3, 0.0f, f4, 0.0f));
        cg0 cg0Var = new cg0(context);
        this.e = cg0Var;
        cg0Var.getAvatarDrawable().p = 0.8f;
        addView(cg0Var, nqh.d(38, 38.0f, (ki6.a0 ? 5 : 3) | 16, 17.0f, 0.0f, 17.0f, 0.0f));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TextView textView;
        if (i == yv7.r4 && (textView = this.c) != null) {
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
                M = nm.M(72.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (ki6.a0) {
                i = nm.M(72.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, aje.h0);
        }
    }

    public cg0 getImageView() {
        return this.e;
    }

    public TextView getTextView() {
        return this.c;
    }

    public vo getValueTextView() {
        return this.d;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        yv7.e().b(this, yv7.r4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yv7.e().n(this, yv7.r4);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        String str;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        StringBuilder sb = new StringBuilder();
        sb.append((Object) this.c.getText());
        vo voVar = this.d;
        if (voVar != null && voVar.getVisibility() == 0) {
            str = "\n" + ((Object) voVar.getText());
        } else {
            str = "";
        }
        sb.append(str);
        accessibilityNodeInfo.setText(sb.toString());
        accessibilityNodeInfo.setEnabled(isEnabled());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), nm.M(50.0f) + (this.f ? 1 : 0));
        int measuredWidth = ((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight()) - nm.M(34.0f);
        int i3 = measuredWidth / 2;
        cg0 cg0Var = this.e;
        if (cg0Var.getVisibility() == 0) {
            cg0Var.measure(View.MeasureSpec.makeMeasureSpec(nm.M(38.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(38.0f), 1073741824));
        }
        vo voVar = this.d;
        if (voVar.getVisibility() == 0) {
            voVar.measure(View.MeasureSpec.makeMeasureSpec(i3, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
            measuredWidth = (measuredWidth - voVar.getMeasuredWidth()) - nm.M(8.0f);
        }
        int M = nm.M(12.0f) + voVar.getMeasuredWidth();
        boolean z = ki6.a0;
        TextView textView = this.c;
        if (z) {
            ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).leftMargin = M;
        } else {
            ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).rightMargin = M;
        }
        textView.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth - M, 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
        ji2 ji2Var = this.n;
        if (ji2Var != null) {
            ji2Var.measure(View.MeasureSpec.makeMeasureSpec(nm.M(24.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(24.0f), 1073741824));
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
        vo voVar = this.d;
        if (voVar.getVisibility() == 0) {
            if (!z && this.h) {
                f2 = 0.5f;
            }
            voVar.setAlpha(f2);
        }
    }

    public void setTextColor(int i) {
        this.c.setTextColor(i);
    }

    public void setTextValueColor(int i) {
        this.d.setTextColor(i);
    }
}
