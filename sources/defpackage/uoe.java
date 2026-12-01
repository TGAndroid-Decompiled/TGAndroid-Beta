package defpackage;

import java.io.IOException;
public final class uoe extends IOException {
    public uoe(Exception exc) {
        super("Error in decoding CborValue from bytes", exc);
    }
}
