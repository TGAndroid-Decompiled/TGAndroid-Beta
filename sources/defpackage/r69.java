package defpackage;

import android.graphics.Paint;
import org.telegram.ui.ProfileActivity;
public final class r69 extends Paint {
    public final byte a;
    public final Object b;

    public r69(Object obj, byte b) {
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
                h5a h5aVar = (h5a) obj;
                h5aVar.a.setAlpha(Math.round(i * 0.2f));
                h5aVar.invalidate();
                return;
        }
    }
}
