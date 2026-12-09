package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import org.telegram.ui.PhotoViewer;
public final class lk3 extends l02 {
    public final Object A0;
    public final byte z0 = 0;

    public lk3(oq9 oq9Var, Context context, iwb iwbVar) {
        super(2131232720, iwbVar, context, true);
        this.A0 = oq9Var;
    }

    @Override
    public final boolean b() {
        switch (this.z0) {
            case 0:
            case 1:
                return false;
            case 2:
                return ((so9) this.A0).i0();
            default:
                return super.b();
        }
    }

    @Override
    public final boolean f() {
        byte b = this.z0;
        Object obj = this.A0;
        switch (b) {
            case 0:
            case 1:
                return true;
            case 2:
                if (!((so9) obj).M0 && this.w <= 0) {
                    return false;
                }
                return true;
            case 3:
                if (!((oq9) obj).a0 && this.w <= 0) {
                    return false;
                }
                return true;
            default:
                return true;
        }
    }

    @Override
    public final int getFillColor() {
        byte b = this.z0;
        Object obj = this.A0;
        switch (b) {
            case 1:
                int i = nwb.og;
                Drawable[] drawableArr = PhotoViewer.f9;
                return ((PhotoViewer) obj).y0(i);
            case 4:
                return nwb.w0(nwb.S5, ((nma) obj).H0);
            default:
                return super.getFillColor();
        }
    }

    @Override
    public final boolean j() {
        switch (this.z0) {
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
        switch (this.z0) {
            case 0:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setText(kh6.G(((bm3) this.A0).K2.size(), "AccDescrShareInChats", new Object[0]));
                accessibilityNodeInfo.setClassName(Button.class.getName());
                accessibilityNodeInfo.setLongClickable(true);
                accessibilityNodeInfo.setClickable(true);
                return;
            default:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                return;
        }
    }

    public lk3(so9 so9Var, Context context, int i, iwb iwbVar) {
        super(i, iwbVar, context, true);
        this.A0 = so9Var;
    }

    public lk3(nma nmaVar, Context context, iwb iwbVar) {
        super(2131232720, iwbVar, context, false);
        this.A0 = nmaVar;
    }

    public lk3(bm3 bm3Var, Context context, iwb iwbVar) {
        super(2131232720, iwbVar, context, false);
        this.A0 = bm3Var;
    }

    public lk3(PhotoViewer photoViewer, Context context, iwb iwbVar) {
        super(2131232720, iwbVar, context, false);
        this.A0 = photoViewer;
    }
}
