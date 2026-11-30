package defpackage;

import java.io.IOException;
public final class vne extends IOException {
    public vne(Exception exc) {
        super("Error in decoding CborValue from bytes", exc);
    }
}
