package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import org.telegram.ui.PhotoViewer;
public final class ll3 extends e02 {
    public final byte C0 = 1;
    public final Object D0;

    public ll3(rq9 rq9Var, Context context, wie wieVar) {
        super(2131232725, wieVar, context, true);
        this.D0 = rq9Var;
    }

    @Override
    public final boolean b() {
        switch (this.C0) {
            case 0:
            case 1:
                return false;
            case 2:
                return ((xo9) this.D0).q0();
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
                if (!((xo9) obj).P0 && this.w <= 0) {
                    return false;
                }
                return true;
            case 3:
                if (!((rq9) obj).d0 && this.w <= 0) {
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
                int i = aje.ig;
                Drawable[] drawableArr = PhotoViewer.i9;
                return ((PhotoViewer) obj).z0(i);
            case 4:
                return aje.u0(aje.M5, ((rma) obj).K0);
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
                accessibilityNodeInfo.setText(ki6.G(((zm3) this.D0).N2.size(), "AccDescrShareInChats", new Object[0]));
                accessibilityNodeInfo.setClassName(Button.class.getName());
                accessibilityNodeInfo.setLongClickable(true);
                accessibilityNodeInfo.setClickable(true);
                return;
            default:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                return;
        }
    }

    public ll3(xo9 xo9Var, Context context, int i, wie wieVar) {
        super(i, wieVar, context, true);
        this.D0 = xo9Var;
    }

    public ll3(rma rmaVar, Context context, wie wieVar) {
        super(2131232725, wieVar, context, false);
        this.D0 = rmaVar;
    }

    public ll3(zm3 zm3Var, Context context, wie wieVar) {
        super(2131232725, wieVar, context, false);
        this.D0 = zm3Var;
    }

    public ll3(PhotoViewer photoViewer, Context context, wie wieVar) {
        super(2131232725, wieVar, context, false);
        this.D0 = photoViewer;
    }
}
