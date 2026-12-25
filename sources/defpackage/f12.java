package defpackage;

import android.content.Context;
import android.view.View;
public final class f12 extends View {
    public final byte a;
    public final j9d b;

    public f12(Context context, j9d j9dVar, byte b) {
        super(context);
        this.a = b;
        this.b = j9dVar;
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
