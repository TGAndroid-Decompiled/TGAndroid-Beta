package defpackage;
public final class pjc extends RuntimeException {
    public pjc() {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }
}
