package defpackage;
public final class esc extends RuntimeException {
    public esc() {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }
}
