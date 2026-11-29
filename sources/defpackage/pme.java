package defpackage;

import java.io.IOException;
public final class pme extends IOException {
    public pme(Exception exc) {
        super("Error in decoding CborValue from bytes", exc);
    }
}
