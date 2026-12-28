package defpackage;

import android.content.Context;
import android.os.Bundle;
public final class ns1 extends gw1 {
    public final byte f;
    public boolean h;

    public ns1(Context context, jr5 jr5Var, Bundle bundle, byte b) {
        super(context, jr5Var, bundle);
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
