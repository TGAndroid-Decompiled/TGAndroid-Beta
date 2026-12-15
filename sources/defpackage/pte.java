package defpackage;
public final class pte extends RuntimeException {
    public pte() {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }
}
