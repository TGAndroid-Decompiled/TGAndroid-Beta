package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import org.telegram.ui.PhotoViewer;
public final class qo3 extends g22 {
    public final byte C0 = 3;
    public final Object D0;

    public qo3(g0a g0aVar, Context context, h8c h8cVar) {
        super(2131232725, h8cVar, context, true);
        this.D0 = g0aVar;
    }

    @Override
    public final boolean b() {
        switch (this.C0) {
            case 0:
            case 1:
                return false;
            case 2:
                return ((ly9) this.D0).p0();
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
                if (!((ly9) obj).P0 && this.w <= 0) {
                    return false;
                }
                return true;
            case 3:
                if (!((g0a) obj).d0 && this.w <= 0) {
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
                int i = l8c.ig;
                Drawable[] drawableArr = PhotoViewer.i9;
                return ((PhotoViewer) obj).z0(i);
            case 4:
                return l8c.u0(l8c.M5, ((jxa) obj).K0);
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
                accessibilityNodeInfo.setText(xo6.G(((gq3) this.D0).N2.size(), "AccDescrShareInChats", new Object[0]));
                accessibilityNodeInfo.setClassName(Button.class.getName());
                accessibilityNodeInfo.setLongClickable(true);
                accessibilityNodeInfo.setClickable(true);
                return;
            default:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                return;
        }
    }

    public qo3(ly9 ly9Var, Context context, int i, h8c h8cVar) {
        super(i, h8cVar, context, true);
        this.D0 = ly9Var;
    }

    public qo3(jxa jxaVar, Context context, h8c h8cVar) {
        super(2131232725, h8cVar, context, false);
        this.D0 = jxaVar;
    }

    public qo3(gq3 gq3Var, Context context, h8c h8cVar) {
        super(2131232725, h8cVar, context, false);
        this.D0 = gq3Var;
    }

    public qo3(PhotoViewer photoViewer, Context context, h8c h8cVar) {
        super(2131232725, h8cVar, context, false);
        this.D0 = photoViewer;
    }
}
