package defpackage;
public final class bhc extends RuntimeException {
    public bhc() {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }
}
