package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
public abstract class g01 extends FrameLayout {
    public final byte a;
    public final ImageView b;
    public final ImageView c;
    public final f01 d;

    public g01(Context context) {
        super(context);
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        addView(imageView, n0f.d(24, 24.0f, 51, 17.0f, 12.0f, 0.0f, 0.0f));
        f01 f01Var = new f01(context, true, null, (byte) 0);
        this.d = f01Var;
        f01Var.setReportChanges(true);
        f01Var.setDelegate(new v35(this, (byte) 10));
        f01Var.setImportantForAccessibility(2);
        addView(f01Var, n0f.d(-1, 38.0f, 51, 54.0f, 5.0f, 54.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.c = imageView2;
        addView(imageView2, n0f.d(24, 24.0f, 53, 0.0f, 12.0f, 17.0f, 0.0f));
        imageView.setImageResource(2131232083);
        imageView2.setImageResource(2131232082);
        this.a = (byte) 48;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = svb.m6;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        qwb.s(this.b, i, null, mode);
        qwb.s(this.c, i, null, mode);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        this.d.getSeekBarAccessibilityDelegate().e(this, accessibilityNodeInfo);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(ul.M(this.a), 1073741824));
    }

    @Override
    public final boolean performAccessibilityAction(int i, Bundle bundle) {
        if (!super.performAccessibilityAction(i, bundle) && !this.d.getSeekBarAccessibilityDelegate().g(this, i, bundle)) {
            return false;
        }
        return true;
    }

    public void setProgress(float f) {
        this.d.setProgress(f);
    }
}
