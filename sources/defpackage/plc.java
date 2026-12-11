package defpackage;

import org.telegram.messenger.ImageReceiver;
public final class plc extends ImageReceiver {
    public final qlc K1;

    public plc(qlc qlcVar) {
        super(null);
        this.K1 = qlcVar;
    }

    @Override
    public final void invalidate() {
        this.K1.invalidate();
    }
}
