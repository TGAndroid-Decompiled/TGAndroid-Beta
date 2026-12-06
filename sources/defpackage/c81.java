package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class c81 extends FrameLayout implements ut7 {
    public x71 a;
    public final nvb b;
    public final TextView c;
    public final ao d;
    public final gf0 e;
    public boolean f;
    public boolean h;
    public ii2 n;

    public c81(Context context, nvb nvbVar) {
        super(context);
        int i;
        int i2;
        float f;
        float f2;
        int i3;
        int i4;
        float f3;
        float f4;
        this.b = nvbVar;
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setSingleLine();
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setTextSize(1, 16.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        if (fg6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setGravity(i | 16);
        qwb.X(textView, svb.G6, nvbVar);
        boolean z = fg6.a0;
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
        addView(textView, n0f.d(-1, -1.0f, i5, f, 0.0f, f2, 0.0f));
        ao aoVar = new ao(context, true, true, !fg6.a0);
        this.d = aoVar;
        aoVar.b(0.55f, 320L, n63.h);
        aoVar.setTextSize(ul.M(16.0f));
        if (fg6.a0) {
            i3 = 3;
        } else {
            i3 = 5;
        }
        aoVar.setGravity(i3 | 16);
        qwb.U(aoVar, svb.I6, nvbVar);
        boolean z2 = fg6.a0;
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
        addView(aoVar, n0f.d(-2, -1.0f, i6, f3, 0.0f, f4, 0.0f));
        gf0 gf0Var = new gf0(context);
        this.e = gf0Var;
        gf0Var.getAvatarDrawable().p = 0.8f;
        addView(gf0Var, n0f.d(38, 38.0f, (fg6.a0 ? 5 : 3) | 16, 17.0f, 0.0f, 17.0f, 0.0f));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TextView textView;
        if (i == yt7.n4 && (textView = this.c) != null) {
            textView.invalidate();
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float M;
        int i;
        super.dispatchDraw(canvas);
        if (this.f) {
            if (fg6.a0) {
                M = 0.0f;
            } else {
                M = ul.M(72.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (fg6.a0) {
                i = ul.M(72.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, svb.j0);
        }
    }

    public gf0 getImageView() {
        return this.e;
    }

    public TextView getTextView() {
        return this.c;
    }

    public ao getValueTextView() {
        return this.d;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        yt7.e().b(this, yt7.n4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yt7.e().n(this, yt7.n4);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        String str;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        StringBuilder sb = new StringBuilder();
        sb.append((Object) this.c.getText());
        ao aoVar = this.d;
        if (aoVar != null && aoVar.getVisibility() == 0) {
            str = "\n" + ((Object) aoVar.getText());
        } else {
            str = "";
        }
        sb.append(str);
        accessibilityNodeInfo.setText(sb.toString());
        accessibilityNodeInfo.setEnabled(isEnabled());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), ul.M(50.0f) + (this.f ? 1 : 0));
        int measuredWidth = ((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight()) - ul.M(34.0f);
        int i3 = measuredWidth / 2;
        gf0 gf0Var = this.e;
        if (gf0Var.getVisibility() == 0) {
            gf0Var.measure(View.MeasureSpec.makeMeasureSpec(ul.M(38.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(ul.M(38.0f), 1073741824));
        }
        ao aoVar = this.d;
        if (aoVar.getVisibility() == 0) {
            aoVar.measure(View.MeasureSpec.makeMeasureSpec(i3, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
            measuredWidth = (measuredWidth - aoVar.getMeasuredWidth()) - ul.M(8.0f);
        }
        int M = ul.M(12.0f) + aoVar.getMeasuredWidth();
        boolean z = fg6.a0;
        TextView textView = this.c;
        if (z) {
            ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).leftMargin = M;
        } else {
            ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).rightMargin = M;
        }
        textView.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth - M, 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
        ii2 ii2Var = this.n;
        if (ii2Var != null) {
            ii2Var.measure(View.MeasureSpec.makeMeasureSpec(ul.M(24.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(ul.M(24.0f), 1073741824));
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
        ao aoVar = this.d;
        if (aoVar.getVisibility() == 0) {
            if (!z && this.h) {
                f2 = 0.5f;
            }
            aoVar.setAlpha(f2);
        }
    }

    public void setTextColor(int i) {
        this.c.setTextColor(i);
    }

    public void setTextValueColor(int i) {
        this.d.setTextColor(i);
    }
}
