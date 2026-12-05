package defpackage;
public final class bmf extends acd {
    public final ode b;

    public bmf(ode odeVar) {
        super((byte) 11, false);
        this.b = odeVar;
        attachInterface(this, "com.google.android.gms.safetynet.internal.ISafetyNetCallbacks");
    }
}
