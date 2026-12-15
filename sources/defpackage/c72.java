package defpackage;

import android.content.Context;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class c72 extends t7 {
    public final byte C0;
    public final kv7 D0;

    public c72(FrameLayout frameLayout, Context context, s6 s6Var, rxb rxbVar, byte b) {
        super(context, s6Var, 0, 0, false, rxbVar);
        this.C0 = b;
        this.D0 = (kv7) frameLayout;
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        byte b = this.C0;
        kv7 kv7Var = this.D0;
        switch (b) {
            case 0:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setText(((ChatAttachAlertPhotoLayout) kv7Var).O.getText());
                return;
            case 1:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setText(((yx4) kv7Var).E.getText());
                return;
            default:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setText(((p0c) kv7Var).h.getText());
                return;
        }
    }

    public c72(p0c p0cVar, Context context, s6 s6Var) {
        super(context, s6Var, 0);
        this.C0 = (byte) 2;
        this.D0 = p0cVar;
    }
}
