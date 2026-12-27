package defpackage;

import android.content.Context;
import android.os.Bundle;
public final class au1 extends ay1 {
    public final byte f;
    public boolean h;

    public au1(Context context, yw5 yw5Var, Bundle bundle, byte b) {
        super(context, yw5Var, bundle);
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
