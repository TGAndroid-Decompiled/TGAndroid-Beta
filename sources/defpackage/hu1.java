package defpackage;

import android.content.Context;
import android.os.Bundle;
public final class hu1 extends hy1 {
    public final byte f;
    public boolean h;

    public hu1(Context context, hx5 hx5Var, Bundle bundle, byte b) {
        super(context, hx5Var, bundle);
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
