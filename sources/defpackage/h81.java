package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class h81 extends FrameLayout implements nu7 {
    public c81 a;
    public final ewb b;
    public final TextView c;
    public final io d;
    public final lf0 e;
    public boolean f;
    public boolean h;
    public mi2 n;

    public h81(Context context, ewb ewbVar) {
        super(context);
        int i;
        int i2;
        float f;
        float f2;
        int i3;
        int i4;
        float f3;
        float f4;
        this.b = ewbVar;
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setSingleLine();
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setTextSize(1, 16.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        if (jh6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setGravity(i | 16);
        hxb.X(textView, jwb.G6, ewbVar);
        boolean z = jh6.a0;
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
        addView(textView, b1f.d(-1, -1.0f, i5, f, 0.0f, f2, 0.0f));
        io ioVar = new io(context, true, true, !jh6.a0);
        this.d = ioVar;
        ioVar.b(0.55f, 320L, r63.h);
        ioVar.setTextSize(am.M(16.0f));
        if (jh6.a0) {
            i3 = 3;
        } else {
            i3 = 5;
        }
        ioVar.setGravity(i3 | 16);
        hxb.U(ioVar, jwb.I6, ewbVar);
        boolean z2 = jh6.a0;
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
        addView(ioVar, b1f.d(-2, -1.0f, i6, f3, 0.0f, f4, 0.0f));
        lf0 lf0Var = new lf0(context);
        this.e = lf0Var;
        lf0Var.getAvatarDrawable().p = 0.8f;
        addView(lf0Var, b1f.d(38, 38.0f, (jh6.a0 ? 5 : 3) | 16, 17.0f, 0.0f, 17.0f, 0.0f));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TextView textView;
        if (i == ru7.n4 && (textView = this.c) != null) {
            textView.invalidate();
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float M;
        int i;
        super.dispatchDraw(canvas);
        if (this.f) {
            if (jh6.a0) {
                M = 0.0f;
            } else {
                M = am.M(72.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (jh6.a0) {
                i = am.M(72.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, jwb.j0);
        }
    }

    public lf0 getImageView() {
        return this.e;
    }

    public TextView getTextView() {
        return this.c;
    }

    public io getValueTextView() {
        return this.d;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ru7.e().b(this, ru7.n4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ru7.e().n(this, ru7.n4);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        String str;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        StringBuilder sb = new StringBuilder();
        sb.append((Object) this.c.getText());
        io ioVar = this.d;
        if (ioVar != null && ioVar.getVisibility() == 0) {
            str = "\n" + ((Object) ioVar.getText());
        } else {
            str = "";
        }
        sb.append(str);
        accessibilityNodeInfo.setText(sb.toString());
        accessibilityNodeInfo.setEnabled(isEnabled());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), am.M(50.0f) + (this.f ? 1 : 0));
        int measuredWidth = ((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight()) - am.M(34.0f);
        int i3 = measuredWidth / 2;
        lf0 lf0Var = this.e;
        if (lf0Var.getVisibility() == 0) {
            lf0Var.measure(View.MeasureSpec.makeMeasureSpec(am.M(38.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(am.M(38.0f), 1073741824));
        }
        io ioVar = this.d;
        if (ioVar.getVisibility() == 0) {
            ioVar.measure(View.MeasureSpec.makeMeasureSpec(i3, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
            measuredWidth = (measuredWidth - ioVar.getMeasuredWidth()) - am.M(8.0f);
        }
        int M = am.M(12.0f) + ioVar.getMeasuredWidth();
        boolean z = jh6.a0;
        TextView textView = this.c;
        if (z) {
            ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).leftMargin = M;
        } else {
            ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).rightMargin = M;
        }
        textView.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth - M, 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
        mi2 mi2Var = this.n;
        if (mi2Var != null) {
            mi2Var.measure(View.MeasureSpec.makeMeasureSpec(am.M(24.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(am.M(24.0f), 1073741824));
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
        io ioVar = this.d;
        if (ioVar.getVisibility() == 0) {
            if (!z && this.h) {
                f2 = 0.5f;
            }
            ioVar.setAlpha(f2);
        }
    }

    public void setTextColor(int i) {
        this.c.setTextColor(i);
    }

    public void setTextValueColor(int i) {
        this.d.setTextColor(i);
    }
}
