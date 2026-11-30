package defpackage;

import android.content.Context;
import android.os.Bundle;
public final class lr1 extends kv1 {
    public final byte f;
    public boolean h;

    public lr1(Context context, zm5 zm5Var, Bundle bundle, byte b) {
        super(context, zm5Var, bundle);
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
