package defpackage;
public final class dpe extends RuntimeException {
    public dpe() {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }
}
