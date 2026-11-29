package defpackage;

import org.telegram.tgnet.tl.TL_wallet;
public final class s45 implements AutoCloseable {
    public TL_wallet.sendTransfer a;
    public v45 b;
    public byte[] c;

    @Override
    public final void close() {
        this.b.close();
    }
}
