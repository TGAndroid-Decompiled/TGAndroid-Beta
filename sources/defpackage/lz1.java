package defpackage;

import android.content.Context;
import android.view.View;
public final class lz1 extends View {
    public final byte a;
    public final ayc b;

    public lz1(Context context, ayc aycVar, byte b) {
        super(context);
        this.a = b;
        this.b = aycVar;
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
