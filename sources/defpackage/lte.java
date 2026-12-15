package defpackage;
public final class lte extends RuntimeException {
    public lte() {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }
}
