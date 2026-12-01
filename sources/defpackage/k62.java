package defpackage;

import android.content.Context;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class k62 extends r7 {
    public final byte C0;
    public final gr7 D0;

    public k62(FrameLayout frameLayout, Context context, r6 r6Var, vsb vsbVar, byte b) {
        super(context, r6Var, 0, 0, false, vsbVar);
        this.C0 = b;
        this.D0 = (gr7) frameLayout;
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        byte b = this.C0;
        gr7 gr7Var = this.D0;
        switch (b) {
            case 0:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setText(((ChatAttachAlertPhotoLayout) gr7Var).O.getText());
                return;
            case 1:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setText(((yv4) gr7Var).E.getText());
                return;
            default:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setText(((pvb) gr7Var).h.getText());
                return;
        }
    }

    public k62(pvb pvbVar, Context context, r6 r6Var) {
        super(context, r6Var, 0);
        this.C0 = (byte) 2;
        this.D0 = pvbVar;
    }
}
