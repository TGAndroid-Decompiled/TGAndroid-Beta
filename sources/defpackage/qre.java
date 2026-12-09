package defpackage;
public final class qre extends RuntimeException {
    public qre() {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }
}
