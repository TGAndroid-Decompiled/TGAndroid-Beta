package defpackage;
public final class njc extends RuntimeException {
    public njc() {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }
}
