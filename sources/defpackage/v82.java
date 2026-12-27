package defpackage;

import android.content.Context;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class v82 extends t7 {
    public final byte F0;
    public final a38 G0;

    public v82(FrameLayout frameLayout, Context context, s6 s6Var, krd krdVar, byte b) {
        super(context, s6Var, 0, 0, false, krdVar);
        this.F0 = b;
        this.G0 = (a38) frameLayout;
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        byte b = this.F0;
        a38 a38Var = this.G0;
        switch (b) {
            case 0:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setText(((ChatAttachAlertPhotoLayout) a38Var).R.getText());
                return;
            case 1:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setText(((c35) a38Var).H.getText());
                return;
            default:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setText(((jud) a38Var).h.getText());
                return;
        }
    }

    public v82(jud judVar, Context context, s6 s6Var) {
        super(context, s6Var, 0);
        this.F0 = (byte) 2;
        this.G0 = judVar;
    }
}
