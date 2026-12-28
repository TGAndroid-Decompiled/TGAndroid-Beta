package defpackage;

import java.io.IOException;
public final class qgh extends IOException {
    public qgh(Exception exc) {
        super("Error in decoding CborValue from bytes", exc);
    }
}
