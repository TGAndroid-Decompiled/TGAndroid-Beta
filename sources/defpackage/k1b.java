package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class k1b implements RequestDelegate {
    public final byte a;
    public final i2b b;

    public k1b(i2b i2bVar, byte b) {
        this.a = b;
        this.b = i2bVar;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        i2b i2bVar = this.b;
        switch (b) {
            case 0:
                gl.d3(new n0b(i2bVar, tLObject, (byte) 1));
                return;
            case 1:
                gl.d3(new n0b(i2bVar, tLObject, (byte) 2));
                return;
            case 2:
                gl.d3(new n0b(i2bVar, tLObject, (byte) 3));
                return;
            case 3:
                gl.d3(new n0b(i2bVar, tLObject, (byte) 4));
                return;
            default:
                gl.d3(new n0b(i2bVar, tLObject, (byte) 0));
                return;
        }
    }
}
