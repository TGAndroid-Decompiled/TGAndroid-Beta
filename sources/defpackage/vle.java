package defpackage;
public final class vle extends RuntimeException {
    public vle() {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }
}
