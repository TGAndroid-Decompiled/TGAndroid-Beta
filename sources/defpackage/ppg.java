package defpackage;
public final class ppg extends RuntimeException {
    public ppg() {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }
}
