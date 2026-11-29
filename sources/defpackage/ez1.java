package defpackage;

import android.content.Context;
import android.view.View;
public final class ez1 extends View {
    public final byte a;
    public final oqc b;

    public ez1(Context context, oqc oqcVar, byte b) {
        super(context);
        this.a = b;
        this.b = oqcVar;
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
