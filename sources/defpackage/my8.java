package defpackage;

import android.graphics.Canvas;
import android.view.accessibility.AccessibilityNodeInfo;
public final class my8 extends lz8 {
    @Override
    public final void dispatchDraw(Canvas canvas) {
        hm hmVar;
        super.dispatchDraw(canvas);
        qm qmVar = this.e;
        if (qmVar != null && (hmVar = qmVar.k) != null) {
            hmVar.w0(false);
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (getImageReceiver().E()) {
            accessibilityNodeInfo.setText(kh6.M0(2131754793, null));
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, kh6.M0(2131747483, null)));
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(32, kh6.M0(2131754813, null)));
            return;
        }
        accessibilityNodeInfo.setVisibleToUser(false);
    }
}
