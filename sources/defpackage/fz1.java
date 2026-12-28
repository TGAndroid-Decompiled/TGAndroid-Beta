package defpackage;

import android.content.Context;
import android.view.View;
public final class fz1 extends View {
    public final byte a;
    public final nkf b;

    public fz1(Context context, nkf nkfVar, byte b) {
        super(context);
        this.a = b;
        this.b = nkfVar;
    }

    @Override
    public final void setAlpha(float f) {
        switch (this.a) {
            case 0:
                super.setAlpha(f);
                this.b.setLanguagePillAlpha(f);
                return;
            default:
                super.setAlpha(f);
                this.b.setPillAlpha(f);
                return;
        }
    }
}
