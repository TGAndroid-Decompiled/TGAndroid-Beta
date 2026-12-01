package defpackage;
public final class aoe extends RuntimeException {
    public aoe() {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }
}
