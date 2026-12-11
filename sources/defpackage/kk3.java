package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import org.telegram.ui.PhotoViewer;
public final class kk3 extends i02 {
    public final Object A0;
    public final byte z0 = 0;

    public kk3(hq9 hq9Var, Context context, ewb ewbVar) {
        super(2131232720, ewbVar, context, true);
        this.A0 = hq9Var;
    }

    @Override
    public final boolean b() {
        switch (this.z0) {
            case 0:
            case 1:
                return false;
            case 2:
                return ((ko9) this.A0).j0();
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
                if (!((ko9) obj).M0 && this.w <= 0) {
                    return false;
                }
                return true;
            case 3:
                if (!((hq9) obj).a0 && this.w <= 0) {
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
                int i = jwb.og;
                Drawable[] drawableArr = PhotoViewer.f9;
                return ((PhotoViewer) obj).y0(i);
            case 4:
                return jwb.w0(jwb.S5, ((gma) obj).H0);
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
                accessibilityNodeInfo.setText(jh6.G(((am3) this.A0).K2.size(), "AccDescrShareInChats", new Object[0]));
                accessibilityNodeInfo.setClassName(Button.class.getName());
                accessibilityNodeInfo.setLongClickable(true);
                accessibilityNodeInfo.setClickable(true);
                return;
            default:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                return;
        }
    }

    public kk3(ko9 ko9Var, Context context, int i, ewb ewbVar) {
        super(i, ewbVar, context, true);
        this.A0 = ko9Var;
    }

    public kk3(gma gmaVar, Context context, ewb ewbVar) {
        super(2131232720, ewbVar, context, false);
        this.A0 = gmaVar;
    }

    public kk3(am3 am3Var, Context context, ewb ewbVar) {
        super(2131232720, ewbVar, context, false);
        this.A0 = am3Var;
    }

    public kk3(PhotoViewer photoViewer, Context context, ewb ewbVar) {
        super(2131232720, ewbVar, context, false);
        this.A0 = photoViewer;
    }
}
