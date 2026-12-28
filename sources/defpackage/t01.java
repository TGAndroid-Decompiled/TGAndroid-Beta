package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
public abstract class t01 extends FrameLayout {
    public final byte a;
    public final ImageView b;
    public final ImageView c;
    public final s01 d;

    public t01(Context context) {
        super(context);
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        addView(imageView, nqh.d(24, 24.0f, 51, 17.0f, 12.0f, 0.0f, 0.0f));
        s01 s01Var = new s01(context, true, null, (byte) 0);
        this.d = s01Var;
        s01Var.setReportChanges(true);
        s01Var.setDelegate(new yu9(this, (byte) 13));
        s01Var.setImportantForAccessibility(2);
        addView(s01Var, nqh.d(-1, 38.0f, 51, 54.0f, 5.0f, 54.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.c = imageView2;
        addView(imageView2, nqh.d(24, 24.0f, 53, 0.0f, 12.0f, 17.0f, 0.0f));
        imageView.setImageResource(2131232090);
        imageView2.setImageResource(2131232089);
        this.a = (byte) 48;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = aje.g6;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        cke.s(this.b, i, null, mode);
        cke.s(this.c, i, null, mode);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        this.d.getSeekBarAccessibilityDelegate().e(this, accessibilityNodeInfo);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(this.a), 1073741824));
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
