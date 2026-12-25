package defpackage;

import android.content.Context;
import android.os.Bundle;
public final class fu1 extends fy1 {
    public final byte f;
    public boolean h;

    public fu1(Context context, dx5 dx5Var, Bundle bundle, byte b) {
        super(context, dx5Var, bundle);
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
