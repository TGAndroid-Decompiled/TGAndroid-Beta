package defpackage;
public final class vhc extends RuntimeException {
    public vhc() {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }
}
