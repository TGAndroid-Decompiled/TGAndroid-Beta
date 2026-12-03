package defpackage;

import android.graphics.Paint;
import org.telegram.ui.ProfileActivity;
public final class qv8 extends Paint {
    public final byte a;
    public final Object b;

    public qv8(Object obj, byte b) {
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
                ((ProfileActivity) obj).fragmentView.invalidate();
                return;
            default:
                super.setAlpha(i);
                wt9 wt9Var = (wt9) obj;
                wt9Var.a.setAlpha(Math.round(i * 0.2f));
                wt9Var.invalidate();
                return;
        }
    }
}
