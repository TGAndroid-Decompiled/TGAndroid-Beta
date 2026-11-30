package defpackage;
public final class ddc extends RuntimeException {
    public ddc() {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }
}
