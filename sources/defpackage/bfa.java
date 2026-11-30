package defpackage;
public final class bfa implements Runnable {
    public final byte a;
    public final mfa b;

    public bfa(mfa mfaVar, byte b) {
        this.a = b;
        this.b = mfaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mfa mfaVar = this.b;
        switch (b) {
            case 0:
                mfaVar.b0();
                return;
            case 1:
                n01.u(mfaVar.getParentActivity(), xd6.M0(2131752111, null));
                return;
            default:
                mfaVar.c.g3.O(true);
                return;
        }
    }
}
