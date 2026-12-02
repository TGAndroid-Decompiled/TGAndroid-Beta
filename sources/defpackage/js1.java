package defpackage;

import android.content.Context;
import android.os.Bundle;
public final class js1 extends jw1 {
    public final byte f;
    public boolean h;

    public js1(Context context, ro5 ro5Var, Bundle bundle, byte b) {
        super(context, ro5Var, bundle);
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
