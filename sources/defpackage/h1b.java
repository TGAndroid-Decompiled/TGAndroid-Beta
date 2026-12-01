package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class h1b implements RequestDelegate {
    public final byte a;
    public final f2b b;

    public h1b(f2b f2bVar, byte b) {
        this.a = b;
        this.b = f2bVar;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        f2b f2bVar = this.b;
        switch (b) {
            case 0:
                gl.d3(new k0b(f2bVar, tLObject, (byte) 1));
                return;
            case 1:
                gl.d3(new k0b(f2bVar, tLObject, (byte) 2));
                return;
            case 2:
                gl.d3(new k0b(f2bVar, tLObject, (byte) 3));
                return;
            case 3:
                gl.d3(new k0b(f2bVar, tLObject, (byte) 4));
                return;
            default:
                gl.d3(new k0b(f2bVar, tLObject, (byte) 0));
                return;
        }
    }
}
