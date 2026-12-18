package defpackage;

import android.graphics.Paint;
import org.telegram.ui.ProfileActivity;
public final class b69 extends Paint {
    public final byte a;
    public final Object b;

    public b69(Object obj, byte b) {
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
                t4a t4aVar = (t4a) obj;
                t4aVar.a.setAlpha(Math.round(i * 0.2f));
                t4aVar.invalidate();
                return;
        }
    }
}
