package defpackage;

import android.content.Context;
import android.view.View;
public final class h12 extends View {
    public final byte a;
    public final vad b;

    public h12(Context context, vad vadVar, byte b) {
        super(context);
        this.a = b;
        this.b = vadVar;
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
