package defpackage;
public final class ejc extends RuntimeException {
    public ejc() {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }
}
