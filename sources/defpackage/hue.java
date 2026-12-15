package defpackage;

import java.io.IOException;
public final class hue extends IOException {
    public hue(Exception exc) {
        super("Error in decoding CborValue from bytes", exc);
    }
}
