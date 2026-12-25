package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class aa1 extends FrameLayout implements r28 {
    public u91 a;
    public final z6c b;
    public final TextView c;
    public final kp d;
    public final yg0 e;
    public boolean f;
    public boolean h;
    public dl2 n;

    public aa1(Context context, z6c z6cVar) {
        super(context);
        int i;
        int i2;
        float f;
        float f2;
        int i3;
        int i4;
        float f3;
        float f4;
        this.b = z6cVar;
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setSingleLine();
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setTextSize(1, 16.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        if (uo6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setGravity(i | 16);
        f8c.X(textView, d7c.A6, z6cVar);
        boolean z = uo6.a0;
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
        addView(textView, eff.d(-1, -1.0f, i5, f, 0.0f, f2, 0.0f));
        kp kpVar = new kp(context, true, true, !uo6.a0);
        this.d = kpVar;
        kpVar.b(0.55f, 320L, k93.h);
        kpVar.setTextSize(cn.M(16.0f));
        if (uo6.a0) {
            i3 = 3;
        } else {
            i3 = 5;
        }
        kpVar.setGravity(i3 | 16);
        f8c.U(kpVar, d7c.C6, z6cVar);
        boolean z2 = uo6.a0;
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
        addView(kpVar, eff.d(-2, -1.0f, i6, f3, 0.0f, f4, 0.0f));
        yg0 yg0Var = new yg0(context);
        this.e = yg0Var;
        yg0Var.getAvatarDrawable().p = 0.8f;
        addView(yg0Var, eff.d(38, 38.0f, (uo6.a0 ? 5 : 3) | 16, 17.0f, 0.0f, 17.0f, 0.0f));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TextView textView;
        if (i == v28.r4 && (textView = this.c) != null) {
            textView.invalidate();
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float M;
        int i;
        super.dispatchDraw(canvas);
        if (this.f) {
            if (uo6.a0) {
                M = 0.0f;
            } else {
                M = cn.M(72.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (uo6.a0) {
                i = cn.M(72.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, d7c.h0);
        }
    }

    public yg0 getImageView() {
        return this.e;
    }

    public TextView getTextView() {
        return this.c;
    }

    public kp getValueTextView() {
        return this.d;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        v28.e().b(this, v28.r4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        v28.e().n(this, v28.r4);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        String str;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        StringBuilder sb = new StringBuilder();
        sb.append((Object) this.c.getText());
        kp kpVar = this.d;
        if (kpVar != null && kpVar.getVisibility() == 0) {
            str = "\n" + ((Object) kpVar.getText());
        } else {
            str = "";
        }
        sb.append(str);
        accessibilityNodeInfo.setText(sb.toString());
        accessibilityNodeInfo.setEnabled(isEnabled());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), cn.M(50.0f) + (this.f ? 1 : 0));
        int measuredWidth = ((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight()) - cn.M(34.0f);
        int i3 = measuredWidth / 2;
        yg0 yg0Var = this.e;
        if (yg0Var.getVisibility() == 0) {
            yg0Var.measure(View.MeasureSpec.makeMeasureSpec(cn.M(38.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(38.0f), 1073741824));
        }
        kp kpVar = this.d;
        if (kpVar.getVisibility() == 0) {
            kpVar.measure(View.MeasureSpec.makeMeasureSpec(i3, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
            measuredWidth = (measuredWidth - kpVar.getMeasuredWidth()) - cn.M(8.0f);
        }
        int M = cn.M(12.0f) + kpVar.getMeasuredWidth();
        boolean z = uo6.a0;
        TextView textView = this.c;
        if (z) {
            ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).leftMargin = M;
        } else {
            ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).rightMargin = M;
        }
        textView.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth - M, 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
        dl2 dl2Var = this.n;
        if (dl2Var != null) {
            dl2Var.measure(View.MeasureSpec.makeMeasureSpec(cn.M(24.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(24.0f), 1073741824));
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
        kp kpVar = this.d;
        if (kpVar.getVisibility() == 0) {
            if (!z && this.h) {
                f2 = 0.5f;
            }
            kpVar.setAlpha(f2);
        }
    }

    public void setTextColor(int i) {
        this.c.setTextColor(i);
    }

    public void setTextValueColor(int i) {
        this.d.setTextColor(i);
    }
}
