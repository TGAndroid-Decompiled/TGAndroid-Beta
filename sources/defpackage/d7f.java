package defpackage;

import java.io.IOException;
public final class d7f extends IOException {
    public d7f(Exception exc) {
        super("Error in decoding CborValue from bytes", exc);
    }
}
