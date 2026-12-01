package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import org.telegram.ui.PhotoViewer;
public final class ij3 extends pz1 {
    public final Object A0;
    public final byte z0 = 4;

    public ij3(nn9 nn9Var, Context context, atb atbVar) {
        super(2131232714, atbVar, context, true);
        this.A0 = nn9Var;
    }

    @Override
    public final boolean b() {
        switch (this.z0) {
            case 0:
            case 1:
                return false;
            case 2:
                return ((rl9) this.A0).i0();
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
                if (!((rl9) obj).M0 && this.w <= 0) {
                    return false;
                }
                return true;
            case 3:
                if (!((nn9) obj).a0 && this.w <= 0) {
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
                int i = etb.qg;
                Drawable[] drawableArr = PhotoViewer.e9;
                return ((PhotoViewer) obj).y0(i);
            case 4:
                return etb.v0(etb.S5, ((jja) obj).H0);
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

    public ij3(rl9 rl9Var, Context context, int i, atb atbVar) {
        super(i, atbVar, context, true);
        this.A0 = rl9Var;
    }

    public ij3(jja jjaVar, Context context, atb atbVar) {
        super(2131232714, atbVar, context, false);
        this.A0 = jjaVar;
    }

    public ij3(yk3 yk3Var, Context context, atb atbVar) {
        super(2131232714, atbVar, context, false);
        this.A0 = yk3Var;
    }

    public ij3(PhotoViewer photoViewer, Context context, atb atbVar) {
        super(2131232714, atbVar, context, false);
        this.A0 = photoViewer;
    }
}
