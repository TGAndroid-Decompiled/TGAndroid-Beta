package defpackage;
public final class ugc extends RuntimeException {
    public ugc() {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }
}
