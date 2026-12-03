package defpackage;
public final class ffc extends RuntimeException {
    public ffc() {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }
}
