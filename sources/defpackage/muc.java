package defpackage;
public final class muc extends RuntimeException {
    public muc() {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }
}
