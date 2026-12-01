package defpackage;

import android.graphics.Canvas;
import android.view.accessibility.AccessibilityNodeInfo;
public final class av8 extends zv8 {
    @Override
    public final void dispatchDraw(Canvas canvas) {
        ml mlVar;
        super.dispatchDraw(canvas);
        vl vlVar = this.e;
        if (vlVar != null && (mlVar = vlVar.k) != null) {
            mlVar.w0(false);
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (getImageReceiver().E()) {
            accessibilityNodeInfo.setText(ve6.M0(2131754793, null));
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, ve6.M0(2131747536, null)));
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(32, ve6.M0(2131754813, null)));
            return;
        }
        accessibilityNodeInfo.setVisibleToUser(false);
    }
}
