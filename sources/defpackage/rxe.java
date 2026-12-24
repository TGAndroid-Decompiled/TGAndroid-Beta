package defpackage;

import java.io.IOException;
public final class rxe extends IOException {
    public rxe(Exception exc) {
        super("Error in decoding CborValue from bytes", exc);
    }
}
