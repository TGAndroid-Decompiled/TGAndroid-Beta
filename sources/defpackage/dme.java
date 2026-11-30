package defpackage;

import java.io.IOException;
public final class dme extends IOException {
    public dme(Exception exc) {
        super("Error in decoding CborValue from bytes", exc);
    }
}
