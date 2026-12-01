package defpackage;
public final class kec extends RuntimeException {
    public kec() {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }
}
