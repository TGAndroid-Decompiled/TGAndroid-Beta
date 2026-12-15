package defpackage;

import java.io.IOException;
public final class jue extends IOException {
    public jue(Exception exc) {
        super("Error in decoding CborValue from bytes", exc);
    }
}
