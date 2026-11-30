package defpackage;
public final class bne extends RuntimeException {
    public bne() {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }
}
