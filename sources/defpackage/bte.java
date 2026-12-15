package defpackage;
public final class bte extends RuntimeException {
    public bte() {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }
}
