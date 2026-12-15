package defpackage;
public final class qxd extends xed {
    public final bnf b;

    public qxd(bnf bnfVar) {
        super((byte) 3, false);
        attachInterface(this, "com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideServiceCallback");
        this.b = bnfVar;
    }
}
