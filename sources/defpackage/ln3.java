package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import org.telegram.ui.PhotoViewer;
public final class ln3 extends j12 {
    public final byte C0 = 0;
    public final Object D0;

    public ln3(py9 py9Var, Context context, f6c f6cVar) {
        super(2131232724, f6cVar, context, true);
        this.D0 = py9Var;
    }

    @Override
    public final boolean b() {
        switch (this.C0) {
            case 0:
            case 1:
                return false;
            case 2:
                return ((tw9) this.D0).p0();
            default:
                return super.b();
        }
    }

    @Override
    public final boolean e() {
        byte b = this.C0;
        Object obj = this.D0;
        switch (b) {
            case 0:
            case 1:
                return true;
            case 2:
                if (!((tw9) obj).P0 && this.w <= 0) {
                    return false;
                }
                return true;
            case 3:
                if (!((py9) obj).d0 && this.w <= 0) {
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
                int i = j6c.ig;
                Drawable[] drawableArr = PhotoViewer.i9;
                return ((PhotoViewer) obj).x0(i);
            case 4:
                return j6c.u0(j6c.M5, ((tva) obj).K0);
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
                accessibilityNodeInfo.setText(on6.G(((bp3) this.D0).N2.size(), "AccDescrShareInChats", new Object[0]));
                accessibilityNodeInfo.setClassName(Button.class.getName());
                accessibilityNodeInfo.setLongClickable(true);
                accessibilityNodeInfo.setClickable(true);
                return;
            default:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                return;
        }
    }

    public ln3(tw9 tw9Var, Context context, int i, f6c f6cVar) {
        super(i, f6cVar, context, true);
        this.D0 = tw9Var;
    }

    public ln3(tva tvaVar, Context context, f6c f6cVar) {
        super(2131232724, f6cVar, context, false);
        this.D0 = tvaVar;
    }

    public ln3(bp3 bp3Var, Context context, f6c f6cVar) {
        super(2131232724, f6cVar, context, false);
        this.D0 = bp3Var;
    }

    public ln3(PhotoViewer photoViewer, Context context, f6c f6cVar) {
        super(2131232724, f6cVar, context, false);
        this.D0 = photoViewer;
    }
}
