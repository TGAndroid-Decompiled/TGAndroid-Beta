package defpackage;

import java.io.IOException;
public final class q4f extends IOException {
    public q4f(Exception exc) {
        super("Error in decoding CborValue from bytes", exc);
    }
}
