package defpackage;
public final class lhc extends RuntimeException {
    public lhc() {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }
}
