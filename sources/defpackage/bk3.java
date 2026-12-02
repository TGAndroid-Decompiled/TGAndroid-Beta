package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import org.telegram.ui.PhotoViewer;
public final class bk3 extends c02 {
    public final Object A0;
    public final byte z0 = 3;

    public bk3(do9 do9Var, Context context, stb stbVar) {
        super(2131232714, stbVar, context, true);
        this.A0 = do9Var;
    }

    @Override
    public final boolean b() {
        switch (this.z0) {
            case 0:
            case 1:
                return false;
            case 2:
                return ((hm9) this.A0).i0();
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
                if (!((hm9) obj).M0 && this.w <= 0) {
                    return false;
                }
                return true;
            case 3:
                if (!((do9) obj).a0 && this.w <= 0) {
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
                int i = xtb.qg;
                Drawable[] drawableArr = PhotoViewer.e9;
                return ((PhotoViewer) obj).y0(i);
            case 4:
                return xtb.v0(xtb.S5, ((zja) obj).H0);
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
                accessibilityNodeInfo.setText(pf6.G(((rl3) this.A0).K2.size(), "AccDescrShareInChats", new Object[0]));
                accessibilityNodeInfo.setClassName(Button.class.getName());
                accessibilityNodeInfo.setLongClickable(true);
                accessibilityNodeInfo.setClickable(true);
                return;
            default:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                return;
        }
    }

    public bk3(hm9 hm9Var, Context context, int i, stb stbVar) {
        super(i, stbVar, context, true);
        this.A0 = hm9Var;
    }

    public bk3(zja zjaVar, Context context, stb stbVar) {
        super(2131232714, stbVar, context, false);
        this.A0 = zjaVar;
    }

    public bk3(rl3 rl3Var, Context context, stb stbVar) {
        super(2131232714, stbVar, context, false);
        this.A0 = rl3Var;
    }

    public bk3(PhotoViewer photoViewer, Context context, stb stbVar) {
        super(2131232714, stbVar, context, false);
        this.A0 = photoViewer;
    }
}
