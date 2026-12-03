package defpackage;

import android.content.Context;
import android.view.View;
public final class gz1 extends View {
    public final byte a;
    public final ntc b;

    public gz1(Context context, ntc ntcVar, byte b) {
        super(context);
        this.a = b;
        this.b = ntcVar;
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
