package defpackage;

import org.telegram.tlgen.TLMethod_wallet_sendTransfer;
public final class ve5 implements AutoCloseable {
    public TLMethod_wallet_sendTransfer a;
    public ye5 b;
    public byte[] c;

    @Override
    public final void close() {
        this.b.close();
    }
}
