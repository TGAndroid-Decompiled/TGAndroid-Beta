package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import org.telegram.ui.PhotoViewer;
public final class ij3 extends pz1 {
    public final Object A0;
    public final byte z0 = 4;

    public ij3(jn9 jn9Var, Context context, vsb vsbVar) {
        super(2131232713, vsbVar, context, true);
        this.A0 = jn9Var;
    }

    @Override
    public final boolean b() {
        switch (this.z0) {
            case 0:
            case 1:
                return false;
            case 2:
                return ((nl9) this.A0).h0();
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
                if (!((nl9) obj).M0 && this.w <= 0) {
                    return false;
                }
                return true;
            case 3:
                if (!((jn9) obj).a0 && this.w <= 0) {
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
                int i = zsb.qg;
                Drawable[] drawableArr = PhotoViewer.e9;
                return ((PhotoViewer) obj).y0(i);
            case 4:
                return zsb.v0(zsb.S5, ((fja) obj).H0);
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
                accessibilityNodeInfo.setText(ue6.G(((yk3) this.A0).K2.size(), "AccDescrShareInChats", new Object[0]));
                accessibilityNodeInfo.setClassName(Button.class.getName());
                accessibilityNodeInfo.setLongClickable(true);
                accessibilityNodeInfo.setClickable(true);
                return;
            default:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                return;
        }
    }

    public ij3(nl9 nl9Var, Context context, int i, vsb vsbVar) {
        super(i, vsbVar, context, true);
        this.A0 = nl9Var;
    }

    public ij3(fja fjaVar, Context context, vsb vsbVar) {
        super(2131232713, vsbVar, context, false);
        this.A0 = fjaVar;
    }

    public ij3(yk3 yk3Var, Context context, vsb vsbVar) {
        super(2131232713, vsbVar, context, false);
        this.A0 = yk3Var;
    }

    public ij3(PhotoViewer photoViewer, Context context, vsb vsbVar) {
        super(2131232713, vsbVar, context, false);
        this.A0 = photoViewer;
    }
}
