package defpackage;
public final class efc extends RuntimeException {
    public efc() {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }
}
