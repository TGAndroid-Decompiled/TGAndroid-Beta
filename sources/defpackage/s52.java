package defpackage;

import android.content.Context;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class s52 extends t7 {
    public final byte F0;
    public final ss7 G0;

    public s52(FrameLayout frameLayout, Context context, t6 t6Var, wue wueVar, byte b) {
        super(context, t6Var, 0, 0, false, wueVar);
        this.F0 = b;
        this.G0 = (ss7) frameLayout;
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        byte b = this.F0;
        ss7 ss7Var = this.G0;
        switch (b) {
            case 0:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setText(((ChatAttachAlertPhotoLayout) ss7Var).R.getText());
                return;
            case 1:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setText(((nw4) ss7Var).H.getText());
                return;
            default:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setText(((kxe) ss7Var).h.getText());
                return;
        }
    }

    public s52(kxe kxeVar, Context context, t6 t6Var) {
        super(context, t6Var, 0);
        this.F0 = (byte) 2;
        this.G0 = kxeVar;
    }
}
