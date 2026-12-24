package defpackage;
public final class dmc extends RuntimeException {
    public dmc() {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }
}
