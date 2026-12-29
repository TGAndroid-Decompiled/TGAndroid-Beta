package defpackage;
public final class qjh extends RuntimeException {
    public qjh() {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }
}
