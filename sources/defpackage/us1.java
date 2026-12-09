package defpackage;

import android.content.Context;
import android.os.Bundle;
public final class us1 extends sw1 {
    public final byte f;
    public boolean h;

    public us1(Context context, jq5 jq5Var, Bundle bundle, byte b) {
        super(context, jq5Var, bundle);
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
