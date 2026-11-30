package defpackage;

import android.content.Context;
import android.view.View;
public final class hy1 extends View {
    public final byte a;
    public final orc b;

    public hy1(Context context, orc orcVar, byte b) {
        super(context);
        this.a = b;
        this.b = orcVar;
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
