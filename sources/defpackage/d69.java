package defpackage;

import android.graphics.Canvas;
import android.view.accessibility.AccessibilityNodeInfo;
public final class d69 extends c79 {
    @Override
    public final void dispatchDraw(Canvas canvas) {
        im imVar;
        super.dispatchDraw(canvas);
        rm rmVar = this.e;
        if (rmVar != null && (imVar = rmVar.k) != null) {
            imVar.v0(false);
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (getImageReceiver().D()) {
            accessibilityNodeInfo.setText(on6.M0(2131754793, null));
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, on6.M0(2131747423, null)));
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(32, on6.M0(2131754813, null)));
            return;
        }
        accessibilityNodeInfo.setVisibleToUser(false);
    }
}
