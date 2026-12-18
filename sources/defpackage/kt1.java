package defpackage;

import android.content.Context;
import android.os.Bundle;
public final class kt1 extends ix1 {
    public final byte f;
    public boolean h;

    public kt1(Context context, aw5 aw5Var, Bundle bundle, byte b) {
        super(context, aw5Var, bundle);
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
