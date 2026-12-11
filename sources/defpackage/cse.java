package defpackage;

import java.io.IOException;
public final class cse extends IOException {
    public cse(Exception exc) {
        super("Error in decoding CborValue from bytes", exc);
    }
}
