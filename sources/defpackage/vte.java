package defpackage;

import java.io.IOException;
public final class vte extends IOException {
    public vte(Exception exc) {
        super("Error in decoding CborValue from bytes", exc);
    }
}
