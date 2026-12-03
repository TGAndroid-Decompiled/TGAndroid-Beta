package defpackage;

import org.telegram.tgnet.tl.TL_wallet;
public final class k65 implements AutoCloseable {
    public TL_wallet.sendTransfer a;
    public n65 b;
    public byte[] c;

    @Override
    public final void close() {
        this.b.close();
    }
}
