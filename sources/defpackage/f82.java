package defpackage;

import android.content.Context;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class f82 extends t7 {
    public final byte F0;
    public final r18 G0;

    public f82(FrameLayout frameLayout, Context context, s6 s6Var, f6c f6cVar, byte b) {
        super(context, s6Var, 0, 0, false, f6cVar);
        this.F0 = b;
        this.G0 = (r18) frameLayout;
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        byte b = this.F0;
        r18 r18Var = this.G0;
        switch (b) {
            case 0:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setText(((ChatAttachAlertPhotoLayout) r18Var).R.getText());
                return;
            case 1:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setText(((e25) r18Var).H.getText());
                return;
            default:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setText(((f9c) r18Var).h.getText());
                return;
        }
    }

    public f82(f9c f9cVar, Context context, s6 s6Var) {
        super(context, s6Var, 0);
        this.F0 = (byte) 2;
        this.G0 = f9cVar;
    }
}
