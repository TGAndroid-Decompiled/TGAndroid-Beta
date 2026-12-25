package defpackage;
public final class dtc extends RuntimeException {
    public dtc() {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }
}
