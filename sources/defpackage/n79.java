package defpackage;

import android.graphics.Canvas;
import android.view.accessibility.AccessibilityNodeInfo;
public final class n79 extends m89 {
    @Override
    public final void dispatchDraw(Canvas canvas) {
        gn gnVar;
        super.dispatchDraw(canvas);
        pn pnVar = this.e;
        if (pnVar != null && (gnVar = pnVar.k) != null) {
            gnVar.v0(false);
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (getImageReceiver().D()) {
            accessibilityNodeInfo.setText(qo6.M0(2131754793, null));
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, qo6.M0(2131747382, null)));
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(32, qo6.M0(2131754813, null)));
            return;
        }
        accessibilityNodeInfo.setVisibleToUser(false);
    }
}
