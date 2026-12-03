package defpackage;

import android.content.Context;
import android.view.View;
public final class hz1 extends View {
    public final byte a;
    public final otc b;

    public hz1(Context context, otc otcVar, byte b) {
        super(context);
        this.a = b;
        this.b = otcVar;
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
