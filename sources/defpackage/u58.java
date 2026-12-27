package defpackage;

import android.graphics.Canvas;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.Components.RadioButton;
public final class u58 extends FrameLayout {
    public TextView a;
    public RadioButton b;
    public wk2 c;
    public boolean d;
    public t58 e;

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        if (this.d) {
            float f2 = 60.0f;
            if (qo6.a0) {
                f = 0.0f;
            } else {
                f = 60.0f;
            }
            float M = an.M(f);
            float height = getHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (!qo6.a0) {
                f2 = 0.0f;
            }
            canvas.drawLine(M, height, measuredWidth - an.M(f2), getHeight() - 1, ord.h0);
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.RadioButton");
        accessibilityNodeInfo.setCheckable(true);
        accessibilityNodeInfo.setChecked(this.b.f);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(an.M(50.0f), 1073741824));
    }
}
