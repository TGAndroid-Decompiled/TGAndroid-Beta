package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import org.telegram.ui.PhotoViewer;
public final class jo3 extends z12 {
    public final byte C0 = 4;
    public final Object D0;

    public jo3(zz9 zz9Var, Context context, krd krdVar) {
        super(2131232725, krdVar, context, true);
        this.D0 = zz9Var;
    }

    @Override
    public final boolean b() {
        switch (this.C0) {
            case 0:
            case 1:
                return false;
            case 2:
                return ((ey9) this.D0).q0();
            default:
                return super.b();
        }
    }

    @Override
    public final boolean f() {
        byte b = this.C0;
        Object obj = this.D0;
        switch (b) {
            case 0:
            case 1:
                return true;
            case 2:
                if (!((ey9) obj).P0 && this.w <= 0) {
                    return false;
                }
                return true;
            case 3:
                if (!((zz9) obj).d0 && this.w <= 0) {
                    return false;
                }
                return true;
            default:
                return true;
        }
    }

    @Override
    public final int getFillColor() {
        byte b = this.C0;
        Object obj = this.D0;
        switch (b) {
            case 1:
                int i = ord.ig;
                Drawable[] drawableArr = PhotoViewer.i9;
                return ((PhotoViewer) obj).z0(i);
            case 4:
                return ord.u0(ord.M5, ((bxa) obj).K0);
            default:
                return super.getFillColor();
        }
    }

    @Override
    public final boolean j() {
        switch (this.C0) {
            case 0:
            case 1:
            case 4:
                return true;
            case 2:
            case 3:
            default:
                return super.j();
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        switch (this.C0) {
            case 0:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setText(qo6.G(((zp3) this.D0).N2.size(), "AccDescrShareInChats", new Object[0]));
                accessibilityNodeInfo.setClassName(Button.class.getName());
                accessibilityNodeInfo.setLongClickable(true);
                accessibilityNodeInfo.setClickable(true);
                return;
            default:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                return;
        }
    }

    public jo3(ey9 ey9Var, Context context, int i, krd krdVar) {
        super(i, krdVar, context, true);
        this.D0 = ey9Var;
    }

    public jo3(bxa bxaVar, Context context, krd krdVar) {
        super(2131232725, krdVar, context, false);
        this.D0 = bxaVar;
    }

    public jo3(zp3 zp3Var, Context context, krd krdVar) {
        super(2131232725, krdVar, context, false);
        this.D0 = zp3Var;
    }

    public jo3(PhotoViewer photoViewer, Context context, krd krdVar) {
        super(2131232725, krdVar, context, false);
        this.D0 = photoViewer;
    }
}
