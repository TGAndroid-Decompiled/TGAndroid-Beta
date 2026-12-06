package defpackage;

import java.io.IOException;
public final class rre extends IOException {
    public rre(Exception exc) {
        super("Error in decoding CborValue from bytes", exc);
    }
}
