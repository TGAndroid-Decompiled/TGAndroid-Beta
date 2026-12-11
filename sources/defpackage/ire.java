package defpackage;
public final class ire extends RuntimeException {
    public ire() {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }
}
