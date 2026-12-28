package defpackage;

import android.content.Context;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class v62 extends r7 {
    public final byte F0;
    public final uv7 G0;

    public v62(FrameLayout frameLayout, Context context, r6 r6Var, wie wieVar, byte b) {
        super(context, r6Var, 0, 0, false, wieVar);
        this.F0 = b;
        this.G0 = (uv7) frameLayout;
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        byte b = this.F0;
        uv7 uv7Var = this.G0;
        switch (b) {
            case 0:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setText(((ChatAttachAlertPhotoLayout) uv7Var).R.getText());
                return;
            case 1:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setText(((cz4) uv7Var).H.getText());
                return;
            default:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setText(((ple) uv7Var).h.getText());
                return;
        }
    }

    public v62(ple pleVar, Context context, r6 r6Var) {
        super(context, r6Var, 0);
        this.F0 = (byte) 2;
        this.G0 = pleVar;
    }
}
