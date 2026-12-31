package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
public final class qk6 implements RequestDelegate {
    public final byte a;
    public final yk6 b;
    public final Bundle c;

    public qk6(yk6 yk6Var, Bundle bundle, byte b) {
        this.a = b;
        this.b = yk6Var;
        this.c = bundle;
    }

    @Override
    public final void run(TLObject tLObject, jxb jxbVar) {
        switch (this.a) {
            case 0:
                yk6 yk6Var = this.b;
                if (tLObject != null) {
                    pm.h3(new dk6(yk6Var, this.c, tLObject, (byte) 4));
                    return;
                } else if (jxbVar != null && jxbVar.text != null) {
                    pm.h3(new mj6(yk6Var, jxbVar, (byte) 5));
                    return;
                } else {
                    return;
                }
            default:
                pm.h3(new tb5(this.b, jxbVar, this.c, tLObject, (byte) 18));
                return;
        }
    }
}
