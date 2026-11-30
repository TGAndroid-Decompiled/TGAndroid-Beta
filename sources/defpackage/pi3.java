package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import org.telegram.ui.PhotoViewer;
public final class pi3 extends ez1 {
    public final Object A0;
    public final byte z0 = 4;

    public pi3(jm9 jm9Var, Context context, trb trbVar) {
        super(2131232713, trbVar, context, true);
        this.A0 = jm9Var;
    }

    @Override
    public final boolean b() {
        switch (this.z0) {
            case 0:
            case 1:
                return false;
            case 2:
                return ((nk9) this.A0).h0();
            default:
                return super.b();
        }
    }

    @Override
    public final boolean d() {
        byte b = this.z0;
        Object obj = this.A0;
        switch (b) {
            case 0:
            case 1:
                return true;
            case 2:
                if (!((nk9) obj).M0 && this.w <= 0) {
                    return false;
                }
                return true;
            case 3:
                if (!((jm9) obj).a0 && this.w <= 0) {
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
                int i = xrb.qg;
                Drawable[] drawableArr = PhotoViewer.e9;
                return ((PhotoViewer) obj).y0(i);
            case 4:
                return xrb.v0(xrb.S5, ((dia) obj).J0);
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
                accessibilityNodeInfo.setText(xd6.G(((gk3) this.A0).K2.size(), "AccDescrShareInChats", new Object[0]));
                accessibilityNodeInfo.setClassName(Button.class.getName());
                accessibilityNodeInfo.setLongClickable(true);
                accessibilityNodeInfo.setClickable(true);
                return;
            default:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                return;
        }
    }

    public pi3(nk9 nk9Var, Context context, int i, trb trbVar) {
        super(i, trbVar, context, true);
        this.A0 = nk9Var;
    }

    public pi3(dia diaVar, Context context, trb trbVar) {
        super(2131232713, trbVar, context, false);
        this.A0 = diaVar;
    }

    public pi3(gk3 gk3Var, Context context, trb trbVar) {
        super(2131232713, trbVar, context, false);
        this.A0 = gk3Var;
    }

    public pi3(PhotoViewer photoViewer, Context context, trb trbVar) {
        super(2131232713, trbVar, context, false);
        this.A0 = photoViewer;
    }
}
