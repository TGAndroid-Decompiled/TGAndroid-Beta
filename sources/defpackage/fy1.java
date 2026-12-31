package defpackage;

import android.content.Context;
import android.view.View;
public final class fy1 extends View {
    public final byte a;
    public final lwf b;

    public fy1(Context context, lwf lwfVar, byte b) {
        super(context);
        this.a = b;
        this.b = lwfVar;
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
