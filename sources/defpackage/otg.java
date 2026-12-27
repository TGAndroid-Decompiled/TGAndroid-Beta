package defpackage;
public final class otg extends dbf {
    public final vng b;

    public otg(vng vngVar) {
        super((byte) 5, false);
        this.b = vngVar;
        attachInterface(this, "com.google.android.gms.clearcut.internal.IClearcutLoggerCallbacks");
    }
}
