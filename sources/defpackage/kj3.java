package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import org.telegram.ui.PhotoViewer;
public final class kj3 extends a02 {
    public final Object A0;
    public final byte z0 = 0;

    public kj3(ml9 ml9Var, Context context, wqb wqbVar) {
        super(2131232711, wqbVar, context, true);
        this.A0 = ml9Var;
    }

    @Override
    public final boolean b() {
        switch (this.z0) {
            case 0:
            case 1:
                return false;
            case 2:
                return ((qj9) this.A0).i0();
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
                if (!((qj9) obj).M0 && this.w <= 0) {
                    return false;
                }
                return true;
            case 3:
                if (!((ml9) obj).a0 && this.w <= 0) {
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
                int i = brb.qg;
                Drawable[] drawableArr = PhotoViewer.e9;
                return ((PhotoViewer) obj).y0(i);
            case 4:
                return brb.v0(brb.S5, ((dha) obj).J0);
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
                accessibilityNodeInfo.setText(nd6.G(((bl3) this.A0).K2.size(), "AccDescrShareInChats", new Object[0]));
                accessibilityNodeInfo.setClassName(Button.class.getName());
                accessibilityNodeInfo.setLongClickable(true);
                accessibilityNodeInfo.setClickable(true);
                return;
            default:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                return;
        }
    }

    public kj3(qj9 qj9Var, Context context, int i, wqb wqbVar) {
        super(i, wqbVar, context, true);
        this.A0 = qj9Var;
    }

    public kj3(dha dhaVar, Context context, wqb wqbVar) {
        super(2131232711, wqbVar, context, false);
        this.A0 = dhaVar;
    }

    public kj3(bl3 bl3Var, Context context, wqb wqbVar) {
        super(2131232711, wqbVar, context, false);
        this.A0 = bl3Var;
    }

    public kj3(PhotoViewer photoViewer, Context context, wqb wqbVar) {
        super(2131232711, wqbVar, context, false);
        this.A0 = photoViewer;
    }
}
