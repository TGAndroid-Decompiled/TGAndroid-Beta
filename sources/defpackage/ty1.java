package defpackage;

import android.content.Context;
import android.view.View;
public final class ty1 extends View {
    public final byte a;
    public final tsc b;

    public ty1(Context context, tsc tscVar, byte b) {
        super(context);
        this.a = b;
        this.b = tscVar;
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
