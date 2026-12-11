package defpackage;
public final class smf extends scd {
    public final fee b;

    public smf(fee feeVar) {
        super((byte) 11, false);
        this.b = feeVar;
        attachInterface(this, "com.google.android.gms.safetynet.internal.ISafetyNetCallbacks");
    }
}
