package defpackage;
public final class ljc extends RuntimeException {
    public ljc() {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }
}
