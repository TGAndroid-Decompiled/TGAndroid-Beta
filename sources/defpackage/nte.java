package defpackage;
public final class nte extends RuntimeException {
    public nte() {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }
}
