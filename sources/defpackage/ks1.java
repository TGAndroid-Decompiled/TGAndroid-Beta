package defpackage;

import android.content.Context;
import android.os.Bundle;
public final class ks1 extends kw1 {
    public final byte f;
    public boolean h;

    public ks1(Context context, so5 so5Var, Bundle bundle, byte b) {
        super(context, so5Var, bundle);
        this.f = b;
    }

    @Override
    public final void a() {
        switch (this.f) {
            case 0:
                if (!this.h) {
                    this.h = true;
                    super.a();
                    return;
                }
                return;
            default:
                if (!this.h) {
                    this.h = true;
                    super.a();
                    return;
                }
                return;
        }
    }
}
