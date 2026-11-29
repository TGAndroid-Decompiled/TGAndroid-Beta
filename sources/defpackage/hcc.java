package defpackage;
public final class hcc extends RuntimeException {
    public hcc() {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }
}
