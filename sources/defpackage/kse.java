package defpackage;

import java.io.IOException;
public final class kse extends IOException {
    public kse(Exception exc) {
        super("Error in decoding CborValue from bytes", exc);
    }
}
