package defpackage;

import android.app.Activity;
import android.text.TextUtils;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.LinearLayout;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.messenger.voip.VoIPServiceState;
public final class hlf extends LinearLayout {
    public final byte a;
    public final jlf b;

    public hlf(jlf jlfVar, Activity activity, byte b) {
        super(activity);
        this.a = b;
        this.b = jlfVar;
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        byte b = this.a;
        jlf jlfVar = this.b;
        switch (b) {
            case 0:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setVisibleToUser(jlfVar.E0);
                return;
            default:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                VoIPServiceState sharedState = VoIPService.getSharedState();
                CharSequence text = jlfVar.I.getText();
                if (sharedState != null && !TextUtils.isEmpty(text)) {
                    StringBuilder sb = new StringBuilder(text);
                    sb.append(", ");
                    if (sharedState.getPrivateCall() != null && sharedState.getPrivateCall().video) {
                        sb.append(fj6.M0(2131742707, null));
                    } else {
                        sb.append(fj6.M0(2131742710, null));
                    }
                    long callDuration = sharedState.getCallDuration();
                    if (callDuration > 0) {
                        sb.append(", ");
                        sb.append(fj6.z((int) (callDuration / 1000)));
                    }
                    accessibilityNodeInfo.setText(sb);
                    return;
                }
                return;
        }
    }
}
