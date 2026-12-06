package defpackage;

import android.content.Context;
import android.view.accessibility.AccessibilityNodeInfo;
public final class kj1 extends g99 {
    public final byte r;
    public final Object s;

    public kj1(byte b, Context context, Object obj) {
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
                ((nj1) obj).h.invalidate();
                return;
            case 1:
            default:
                super.invalidate();
                return;
            case 2:
                super.invalidate();
                ((yd5) obj).invalidate();
                return;
            case 3:
                super.invalidate();
                ((gh5) obj).e.invalidate();
                return;
            case 4:
                super.invalidate();
                ((uk6) obj).h.invalidate();
                return;
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        switch (this.r) {
            case 1:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                if (((jg2) this.s).C1) {
                    accessibilityNodeInfo.setText(fg6.M0(2131754746, null));
                    return;
                } else {
                    accessibilityNodeInfo.setText(fg6.M0(2131754745, null));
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
                ((nj1) obj).h.invalidate();
                return;
            case 1:
            case 2:
            default:
                super.invalidate(i, i2, i3, i4);
                return;
            case 3:
                super.invalidate(i, i2, i3, i4);
                ((gh5) obj).e.invalidate();
                return;
            case 4:
                super.invalidate(i, i2, i3, i4);
                ((uk6) obj).h.invalidate();
                return;
        }
    }
}
