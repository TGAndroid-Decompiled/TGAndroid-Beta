package defpackage;

import java.io.IOException;
public final class mre extends IOException {
    public mre(Exception exc) {
        super("Error in decoding CborValue from bytes", exc);
    }
}
