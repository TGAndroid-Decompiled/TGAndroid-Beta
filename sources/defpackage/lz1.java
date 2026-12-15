package defpackage;

import android.content.Context;
import android.view.View;
public final class lz1 extends View {
    public final byte a;
    public final nxc b;

    public lz1(Context context, nxc nxcVar, byte b) {
        super(context);
        this.a = b;
        this.b = nxcVar;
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
