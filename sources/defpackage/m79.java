package defpackage;

import android.graphics.Paint;
import org.telegram.ui.ProfileActivity;
public final class m79 extends Paint {
    public final byte a;
    public final Object b;

    public m79(Object obj, byte b) {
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
                z5a z5aVar = (z5a) obj;
                z5aVar.a.setAlpha(Math.round(i * 0.2f));
                z5aVar.invalidate();
                return;
        }
    }
}
