package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
public final class vi6 implements RequestDelegate {
    public final byte a;
    public final ej6 b;
    public final String c;

    public vi6(ej6 ej6Var, String str, byte b) {
        this.a = b;
        this.b = ej6Var;
        this.c = str;
    }

    @Override
    public final void run(TLObject tLObject, jxb jxbVar) {
        byte b = this.a;
        String str = this.c;
        ej6 ej6Var = this.b;
        switch (b) {
            case 0:
                pm.h3(new wi6(ej6Var, jxbVar, str, tLObject));
                return;
            default:
                pm.h3(new wi6(ej6Var, jxbVar, tLObject, str));
                return;
        }
    }
}
