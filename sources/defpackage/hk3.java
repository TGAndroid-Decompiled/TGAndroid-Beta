package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import org.telegram.ui.PhotoViewer;
public final class hk3 extends h02 {
    public final Object A0;
    public final byte z0 = 1;

    public hk3(tp9 tp9Var, Context context, nvb nvbVar) {
        super(2131232718, nvbVar, context, true);
        this.A0 = tp9Var;
    }

    @Override
    public final boolean b() {
        switch (this.z0) {
            case 0:
            case 1:
                return false;
            case 2:
                return ((yn9) this.A0).i0();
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
                if (!((yn9) obj).M0 && this.w <= 0) {
                    return false;
                }
                return true;
            case 3:
                if (!((tp9) obj).a0 && this.w <= 0) {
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
                int i = svb.og;
                Drawable[] drawableArr = PhotoViewer.e9;
                return ((PhotoViewer) obj).y0(i);
            case 4:
                return svb.w0(svb.S5, ((qla) obj).H0);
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
                accessibilityNodeInfo.setText(fg6.G(((xl3) this.A0).K2.size(), "AccDescrShareInChats", new Object[0]));
                accessibilityNodeInfo.setClassName(Button.class.getName());
                accessibilityNodeInfo.setLongClickable(true);
                accessibilityNodeInfo.setClickable(true);
                return;
            default:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                return;
        }
    }

    public hk3(yn9 yn9Var, Context context, int i, nvb nvbVar) {
        super(i, nvbVar, context, true);
        this.A0 = yn9Var;
    }

    public hk3(qla qlaVar, Context context, nvb nvbVar) {
        super(2131232718, nvbVar, context, false);
        this.A0 = qlaVar;
    }

    public hk3(xl3 xl3Var, Context context, nvb nvbVar) {
        super(2131232718, nvbVar, context, false);
        this.A0 = xl3Var;
    }

    public hk3(PhotoViewer photoViewer, Context context, nvb nvbVar) {
        super(2131232718, nvbVar, context, false);
        this.A0 = photoViewer;
    }
}
