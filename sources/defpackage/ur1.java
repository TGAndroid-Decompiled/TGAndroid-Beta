package defpackage;

import android.content.Context;
import android.os.Bundle;
public final class ur1 extends ev1 {
    public final byte f;
    public boolean h;

    public ur1(Context context, fo5 fo5Var, Bundle bundle, byte b) {
        super(context, fo5Var, bundle);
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
