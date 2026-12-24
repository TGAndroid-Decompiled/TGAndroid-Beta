package defpackage;
public final class gsf extends hid {
    public final uje b;

    public gsf(uje ujeVar) {
        super((byte) 11, false);
        this.b = ujeVar;
        attachInterface(this, "com.google.android.gms.safetynet.internal.ISafetyNetCallbacks");
    }
}
