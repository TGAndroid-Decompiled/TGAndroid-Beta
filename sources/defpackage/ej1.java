package defpackage;

import android.content.Context;
import android.view.accessibility.AccessibilityNodeInfo;
public final class ej1 extends n79 {
    public final byte r;
    public final Object s;

    public ej1(byte b, Context context, Object obj) {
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
                ((hj1) obj).h.invalidate();
                return;
            case 1:
            default:
                super.invalidate();
                return;
            case 2:
                super.invalidate();
                ((id5) obj).invalidate();
                return;
            case 3:
                super.invalidate();
                ((rg5) obj).e.invalidate();
                return;
            case 4:
                super.invalidate();
                ((dk6) obj).h.invalidate();
                return;
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        switch (this.r) {
            case 1:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                if (((eg2) this.s).C1) {
                    accessibilityNodeInfo.setText(of6.M0(2131754746, null));
                    return;
                } else {
                    accessibilityNodeInfo.setText(of6.M0(2131754745, null));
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
                ((hj1) obj).h.invalidate();
                return;
            case 1:
            case 2:
            default:
                super.invalidate(i, i2, i3, i4);
                return;
            case 3:
                super.invalidate(i, i2, i3, i4);
                ((rg5) obj).e.invalidate();
                return;
            case 4:
                super.invalidate(i, i2, i3, i4);
                ((dk6) obj).h.invalidate();
                return;
        }
    }
}
