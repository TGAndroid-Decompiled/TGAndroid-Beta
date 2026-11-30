package defpackage;
public final class jle extends RuntimeException {
    public jle() {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }
}
