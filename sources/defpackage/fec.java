package defpackage;
public final class fec extends RuntimeException {
    public fec() {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }
}
