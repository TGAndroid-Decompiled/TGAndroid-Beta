package defpackage;

import android.content.Context;
import android.os.Bundle;
public final class ps1 extends gw1 {
    public final byte f;
    public boolean h;

    public ps1(Context context, lr5 lr5Var, Bundle bundle, byte b) {
        super(context, lr5Var, bundle);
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
