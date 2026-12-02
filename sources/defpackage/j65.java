package defpackage;

import org.telegram.tgnet.tl.TL_wallet;
public final class j65 implements AutoCloseable {
    public TL_wallet.sendTransfer a;
    public m65 b;
    public byte[] c;

    @Override
    public final void close() {
        this.b.close();
    }
}
