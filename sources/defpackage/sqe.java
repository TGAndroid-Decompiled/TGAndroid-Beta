package defpackage;
public final class sqe extends RuntimeException {
    public sqe() {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }
}
