package defpackage;
public final class doe extends RuntimeException {
    public doe() {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }
}
