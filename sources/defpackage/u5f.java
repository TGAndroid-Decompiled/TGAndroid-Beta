package defpackage;

import java.io.IOException;
public final class u5f extends IOException {
    public u5f(Exception exc) {
        super("Error in decoding CborValue from bytes", exc);
    }
}
