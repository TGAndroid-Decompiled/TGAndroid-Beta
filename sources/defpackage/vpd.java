package defpackage;
public final class vpd extends d7d {
    public final hff b;

    public vpd(hff hffVar) {
        super((byte) 3, false);
        attachInterface(this, "com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideServiceCallback");
        this.b = hffVar;
    }
}
