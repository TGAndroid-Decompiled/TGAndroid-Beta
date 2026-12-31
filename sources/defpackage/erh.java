package defpackage;
public final class erh extends RuntimeException {
    public erh() {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }
}
