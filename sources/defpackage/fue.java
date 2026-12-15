package defpackage;

import java.io.IOException;
public final class fue extends IOException {
    public fue(Exception exc) {
        super("Error in decoding CborValue from bytes", exc);
    }
}
