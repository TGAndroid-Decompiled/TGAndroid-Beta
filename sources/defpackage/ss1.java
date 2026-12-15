package defpackage;

import android.content.Context;
import android.os.Bundle;
public final class ss1 extends pw1 {
    public final byte f;
    public boolean h;

    public ss1(Context context, ir5 ir5Var, Bundle bundle, byte b) {
        super(context, ir5Var, bundle);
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
