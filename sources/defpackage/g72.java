package defpackage;

import android.content.Context;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class g72 extends t7 {
    public final byte C0;
    public final zu7 D0;

    public g72(FrameLayout frameLayout, Context context, s6 s6Var, iwb iwbVar, byte b) {
        super(context, s6Var, 0, 0, false, iwbVar);
        this.C0 = b;
        this.D0 = (zu7) frameLayout;
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        byte b = this.C0;
        zu7 zu7Var = this.D0;
        switch (b) {
            case 0:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setText(((ChatAttachAlertPhotoLayout) zu7Var).O.getText());
                return;
            case 1:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setText(((mx4) zu7Var).E.getText());
                return;
            default:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setText(((dzb) zu7Var).h.getText());
                return;
        }
    }

    public g72(dzb dzbVar, Context context, s6 s6Var) {
        super(context, s6Var, 0);
        this.C0 = (byte) 2;
        this.D0 = dzbVar;
    }
}
