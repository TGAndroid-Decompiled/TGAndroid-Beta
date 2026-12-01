package defpackage;

import org.telegram.tgnet.tl.TL_wallet;
public final class o55 implements AutoCloseable {
    public TL_wallet.sendTransfer a;
    public r55 b;
    public byte[] c;

    @Override
    public final void close() {
        this.b.close();
    }
}
