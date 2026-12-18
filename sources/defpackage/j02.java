package defpackage;

import android.content.Context;
import android.view.View;
public final class j02 extends View {
    public final byte a;
    public final j8d b;

    public j02(Context context, j8d j8dVar, byte b) {
        super(context);
        this.a = b;
        this.b = j8dVar;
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
