package defpackage;

import java.io.IOException;
public final class kkh extends IOException {
    public kkh(Exception exc) {
        super("Error in decoding CborValue from bytes", exc);
    }
}
