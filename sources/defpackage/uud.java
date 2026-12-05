package defpackage;
public final class uud extends acd {
    public final ekf b;

    public uud(ekf ekfVar) {
        super((byte) 3, false);
        attachInterface(this, "com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideServiceCallback");
        this.b = ekfVar;
    }
}
