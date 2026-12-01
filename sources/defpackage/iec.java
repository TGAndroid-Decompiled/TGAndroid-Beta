package defpackage;
public final class iec extends RuntimeException {
    public iec() {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }
}
