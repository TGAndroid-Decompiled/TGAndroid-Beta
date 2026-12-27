package defpackage;
public final class qde extends RuntimeException {
    public qde() {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }
}
