package defpackage;

import android.content.Context;
import android.view.View;
public final class ez1 extends View {
    public final byte a;
    public final h1d b;

    public ez1(Context context, h1d h1dVar, byte b) {
        super(context);
        this.a = b;
        this.b = h1dVar;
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
