package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import org.telegram.ui.PhotoViewer;
public final class oo3 extends e22 {
    public final byte C0 = 0;
    public final Object D0;

    public oo3(fz9 fz9Var, Context context, z6c z6cVar) {
        super(2131232725, z6cVar, context, true);
        this.D0 = fz9Var;
    }

    @Override
    public final boolean b() {
        switch (this.C0) {
            case 0:
            case 1:
                return false;
            case 2:
                return ((kx9) this.D0).p0();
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
                if (!((kx9) obj).P0 && this.w <= 0) {
                    return false;
                }
                return true;
            case 3:
                if (!((fz9) obj).d0 && this.w <= 0) {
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
                int i = d7c.ig;
                Drawable[] drawableArr = PhotoViewer.i9;
                return ((PhotoViewer) obj).z0(i);
            case 4:
                return d7c.u0(d7c.M5, ((jwa) obj).K0);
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
                accessibilityNodeInfo.setText(uo6.G(((eq3) this.D0).N2.size(), "AccDescrShareInChats", new Object[0]));
                accessibilityNodeInfo.setClassName(Button.class.getName());
                accessibilityNodeInfo.setLongClickable(true);
                accessibilityNodeInfo.setClickable(true);
                return;
            default:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                return;
        }
    }

    public oo3(kx9 kx9Var, Context context, int i, z6c z6cVar) {
        super(i, z6cVar, context, true);
        this.D0 = kx9Var;
    }

    public oo3(jwa jwaVar, Context context, z6c z6cVar) {
        super(2131232725, z6cVar, context, false);
        this.D0 = jwaVar;
    }

    public oo3(eq3 eq3Var, Context context, z6c z6cVar) {
        super(2131232725, z6cVar, context, false);
        this.D0 = eq3Var;
    }

    public oo3(PhotoViewer photoViewer, Context context, z6c z6cVar) {
        super(2131232725, z6cVar, context, false);
        this.D0 = photoViewer;
    }
}
