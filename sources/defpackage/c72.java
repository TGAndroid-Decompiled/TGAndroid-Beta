package defpackage;

import android.content.Context;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class c72 extends t7 {
    public final byte C0;
    public final ut7 D0;

    public c72(FrameLayout frameLayout, Context context, s6 s6Var, nvb nvbVar, byte b) {
        super(context, s6Var, 0, 0, false, nvbVar);
        this.C0 = b;
        this.D0 = (ut7) frameLayout;
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        byte b = this.C0;
        ut7 ut7Var = this.D0;
        switch (b) {
            case 0:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setText(((ChatAttachAlertPhotoLayout) ut7Var).O.getText());
                return;
            case 1:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setText(((hx4) ut7Var).E.getText());
                return;
            default:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setText(((jyb) ut7Var).h.getText());
                return;
        }
    }

    public c72(jyb jybVar, Context context, s6 s6Var) {
        super(context, s6Var, 0);
        this.C0 = (byte) 2;
        this.D0 = jybVar;
    }
}
