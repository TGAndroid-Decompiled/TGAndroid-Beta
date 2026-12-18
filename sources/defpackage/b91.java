package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class b91 extends FrameLayout implements r18 {
    public w81 a;
    public final f6c b;
    public final TextView c;
    public final ko d;
    public final xf0 e;
    public boolean f;
    public boolean h;
    public ck2 n;

    public b91(Context context, f6c f6cVar) {
        super(context);
        int i;
        int i2;
        float f;
        float f2;
        int i3;
        int i4;
        float f3;
        float f4;
        this.b = f6cVar;
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setSingleLine();
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setTextSize(1, 16.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        if (on6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setGravity(i | 16);
        m7c.X(textView, j6c.A6, f6cVar);
        boolean z = on6.a0;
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
        addView(textView, zdf.d(-1, -1.0f, i5, f, 0.0f, f2, 0.0f));
        ko koVar = new ko(context, true, true, !on6.a0);
        this.d = koVar;
        koVar.b(0.55f, 320L, i83.h);
        koVar.setTextSize(cm.M(16.0f));
        if (on6.a0) {
            i3 = 3;
        } else {
            i3 = 5;
        }
        koVar.setGravity(i3 | 16);
        m7c.U(koVar, j6c.C6, f6cVar);
        boolean z2 = on6.a0;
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
        addView(koVar, zdf.d(-2, -1.0f, i6, f3, 0.0f, f4, 0.0f));
        xf0 xf0Var = new xf0(context);
        this.e = xf0Var;
        xf0Var.getAvatarDrawable().p = 0.8f;
        addView(xf0Var, zdf.d(38, 38.0f, (on6.a0 ? 5 : 3) | 16, 17.0f, 0.0f, 17.0f, 0.0f));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TextView textView;
        if (i == v18.n4 && (textView = this.c) != null) {
            textView.invalidate();
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float M;
        int i;
        super.dispatchDraw(canvas);
        if (this.f) {
            if (on6.a0) {
                M = 0.0f;
            } else {
                M = cm.M(72.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (on6.a0) {
                i = cm.M(72.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, j6c.h0);
        }
    }

    public xf0 getImageView() {
        return this.e;
    }

    public TextView getTextView() {
        return this.c;
    }

    public ko getValueTextView() {
        return this.d;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        v18.e().b(this, v18.n4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        v18.e().n(this, v18.n4);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        String str;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        StringBuilder sb = new StringBuilder();
        sb.append((Object) this.c.getText());
        ko koVar = this.d;
        if (koVar != null && koVar.getVisibility() == 0) {
            str = "\n" + ((Object) koVar.getText());
        } else {
            str = "";
        }
        sb.append(str);
        accessibilityNodeInfo.setText(sb.toString());
        accessibilityNodeInfo.setEnabled(isEnabled());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), cm.M(50.0f) + (this.f ? 1 : 0));
        int measuredWidth = ((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight()) - cm.M(34.0f);
        int i3 = measuredWidth / 2;
        xf0 xf0Var = this.e;
        if (xf0Var.getVisibility() == 0) {
            xf0Var.measure(View.MeasureSpec.makeMeasureSpec(cm.M(38.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(cm.M(38.0f), 1073741824));
        }
        ko koVar = this.d;
        if (koVar.getVisibility() == 0) {
            koVar.measure(View.MeasureSpec.makeMeasureSpec(i3, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
            measuredWidth = (measuredWidth - koVar.getMeasuredWidth()) - cm.M(8.0f);
        }
        int M = cm.M(12.0f) + koVar.getMeasuredWidth();
        boolean z = on6.a0;
        TextView textView = this.c;
        if (z) {
            ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).leftMargin = M;
        } else {
            ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).rightMargin = M;
        }
        textView.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth - M, 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
        ck2 ck2Var = this.n;
        if (ck2Var != null) {
            ck2Var.measure(View.MeasureSpec.makeMeasureSpec(cm.M(24.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(cm.M(24.0f), 1073741824));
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
        ko koVar = this.d;
        if (koVar.getVisibility() == 0) {
            if (!z && this.h) {
                f2 = 0.5f;
            }
            koVar.setAlpha(f2);
        }
    }

    public void setTextColor(int i) {
        this.c.setTextColor(i);
    }

    public void setTextValueColor(int i) {
        this.d.setTextColor(i);
    }
}
