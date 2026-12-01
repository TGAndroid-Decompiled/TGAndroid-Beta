package defpackage;
public final class eoe extends RuntimeException {
    public eoe() {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }
}
