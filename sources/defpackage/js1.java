package defpackage;

import android.content.Context;
import android.os.Bundle;
public final class js1 extends hw1 {
    public final byte f;
    public boolean h;

    public js1(Context context, qm5 qm5Var, Bundle bundle, byte b) {
        super(context, qm5Var, bundle);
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
