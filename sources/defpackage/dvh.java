package defpackage;
public final class dvh extends xcg {
    public final kph b;

    public dvh(kph kphVar) {
        super((byte) 5, false);
        this.b = kphVar;
        attachInterface(this, "com.google.android.gms.clearcut.internal.IClearcutLoggerCallbacks");
    }
}
