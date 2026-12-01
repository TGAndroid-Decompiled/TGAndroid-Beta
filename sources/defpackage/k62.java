package defpackage;

import android.content.Context;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class k62 extends r7 {
    public final byte C0;
    public final kr7 D0;

    public k62(FrameLayout frameLayout, Context context, r6 r6Var, atb atbVar, byte b) {
        super(context, r6Var, 0, 0, false, atbVar);
        this.C0 = b;
        this.D0 = (kr7) frameLayout;
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        byte b = this.C0;
        kr7 kr7Var = this.D0;
        switch (b) {
            case 0:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setText(((ChatAttachAlertPhotoLayout) kr7Var).O.getText());
                return;
            case 1:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setText(((yv4) kr7Var).E.getText());
                return;
            default:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setText(((uvb) kr7Var).h.getText());
                return;
        }
    }

    public k62(uvb uvbVar, Context context, r6 r6Var) {
        super(context, r6Var, 0);
        this.C0 = (byte) 2;
        this.D0 = uvbVar;
    }
}
