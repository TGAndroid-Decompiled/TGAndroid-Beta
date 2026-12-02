package defpackage;
public final class cte extends mad {
    public final jne b;

    public cte(jne jneVar) {
        super((byte) 5, false);
        this.b = jneVar;
        attachInterface(this, "com.google.android.gms.clearcut.internal.IClearcutLoggerCallbacks");
    }
}
