package defpackage;
public final class i4f extends RuntimeException {
    public i4f() {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }
}
