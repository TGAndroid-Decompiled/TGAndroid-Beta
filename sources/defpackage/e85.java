package defpackage;

import org.telegram.tgnet.tl.TL_wallet;
public final class e85 implements AutoCloseable {
    public TL_wallet.sendTransfer a;
    public h85 b;
    public byte[] c;

    @Override
    public final void close() {
        this.b.close();
    }
}
