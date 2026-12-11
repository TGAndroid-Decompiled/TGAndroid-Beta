package defpackage;

import org.telegram.tgnet.TLRPC;
public final class fm implements mm {
    public final byte a;
    public final pm b;

    public fm(pm pmVar, byte b) {
        this.a = b;
        this.b = pmVar;
    }

    @Override
    public final void a(TLRPC.Document document) {
        byte b = this.a;
        pm pmVar = this.b;
        switch (b) {
            case 0:
                pmVar.e = document;
                pmVar.i(false);
                return;
            default:
                pmVar.e = document;
                pmVar.i(false);
                return;
        }
    }
}
