package defpackage;

import android.graphics.Paint;
import android.view.ViewGroup;
import org.telegram.ui.ProfileActivity;
public final class ef5 extends Paint {
    public final byte a;
    public final Object b;

    public ef5(Object obj, byte b) {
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
                ViewGroup viewGroup = ((mg5) obj).b;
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
                rw9 rw9Var = (rw9) obj;
                rw9Var.a.setAlpha(Math.round(i * 0.2f));
                rw9Var.invalidate();
                return;
        }
    }

    public ef5(mg5 mg5Var) {
        this.a = (byte) 0;
        this.b = mg5Var;
    }
}
