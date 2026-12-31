package defpackage;
public final class egf extends RuntimeException {
    public egf() {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }
}
