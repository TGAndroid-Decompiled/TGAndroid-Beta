package defpackage;

import android.graphics.Canvas;
import android.view.accessibility.AccessibilityNodeInfo;
public final class p09 extends k19 {
    @Override
    public final void dispatchDraw(Canvas canvas) {
        tm tmVar;
        super.dispatchDraw(canvas);
        cn cnVar = this.e;
        if (cnVar != null && (tmVar = cnVar.k) != null) {
            tmVar.u0(false);
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (getImageReceiver().D()) {
            accessibilityNodeInfo.setText(fj6.M0(2131754793, null));
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, fj6.M0(2131747349, null)));
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(32, fj6.M0(2131754813, null)));
            return;
        }
        accessibilityNodeInfo.setVisibleToUser(false);
    }
}
