package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class hcb implements RequestDelegate {
    public final byte a;
    public final pdb b;

    public hcb(pdb pdbVar, byte b) {
        this.a = b;
        this.b = pdbVar;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        pdb pdbVar = this.b;
        switch (b) {
            case 0:
                pdbVar.i0(tLObject);
                return;
            default:
                pdbVar.j0(tLObject);
                return;
        }
    }
}
