package defpackage;

import android.content.Context;
import android.view.View;
public final class hy1 extends View {
    public final byte a;
    public final eqc b;

    public hy1(Context context, eqc eqcVar, byte b) {
        super(context);
        this.a = b;
        this.b = eqcVar;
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
