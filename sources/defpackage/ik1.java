package defpackage;

import android.content.Context;
import android.view.accessibility.AccessibilityNodeInfo;
public final class ik1 extends ei9 {
    public final byte r;
    public final Object s;

    public ik1(byte b, Context context, Object obj) {
        super(context);
        this.r = b;
        this.s = obj;
    }

    @Override
    public final void invalidate() {
        byte b = this.r;
        Object obj = this.s;
        switch (b) {
            case 0:
                super.invalidate();
                ((mk1) obj).f.invalidate();
                return;
            case 1:
            default:
                super.invalidate();
                return;
            case 2:
                super.invalidate();
                ((wk5) obj).invalidate();
                return;
            case 3:
                super.invalidate();
                ((co5) obj).e.invalidate();
                return;
            case 4:
                super.invalidate();
                ((fs6) obj).h.invalidate();
                return;
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        switch (this.r) {
            case 1:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                if (((yh2) this.s).F1) {
                    accessibilityNodeInfo.setText(on6.M0(2131754746, null));
                    return;
                } else {
                    accessibilityNodeInfo.setText(on6.M0(2131754745, null));
                    return;
                }
            default:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                return;
        }
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        byte b = this.r;
        Object obj = this.s;
        switch (b) {
            case 0:
                super.invalidate(i, i2, i3, i4);
                ((mk1) obj).f.invalidate();
                return;
            case 1:
            case 2:
            default:
                super.invalidate(i, i2, i3, i4);
                return;
            case 3:
                super.invalidate(i, i2, i3, i4);
                ((co5) obj).e.invalidate();
                return;
            case 4:
                super.invalidate(i, i2, i3, i4);
                ((fs6) obj).h.invalidate();
                return;
        }
    }
}
