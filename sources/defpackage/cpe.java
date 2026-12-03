package defpackage;
public final class cpe extends RuntimeException {
    public cpe() {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }
}
