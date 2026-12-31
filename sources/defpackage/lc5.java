package defpackage;

import android.graphics.Paint;
import android.view.ViewGroup;
import org.telegram.ui.ProfileActivity;
public final class lc5 extends Paint {
    public final byte a;
    public final Object b;

    public lc5(Object obj, byte b) {
        super(1);
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void setAlpha(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                super.setAlpha(i);
                ViewGroup viewGroup = ((rd5) obj).b;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                    return;
                }
                return;
            case 1:
                super.setAlpha(i);
                ((ProfileActivity) obj).fragmentView.invalidate();
                return;
            default:
                super.setAlpha(i);
                ms9 ms9Var = (ms9) obj;
                ms9Var.a.setAlpha(Math.round(i * 0.2f));
                ms9Var.invalidate();
                return;
        }
    }

    public lc5(rd5 rd5Var) {
        this.a = (byte) 0;
        this.b = rd5Var;
    }
}
