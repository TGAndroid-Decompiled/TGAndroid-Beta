package defpackage;

import org.telegram.messenger.ImageReceiver;
public final class unc extends ImageReceiver {
    public final vnc K1;

    public unc(vnc vncVar) {
        super(null);
        this.K1 = vncVar;
    }

    @Override
    public final void invalidate() {
        this.K1.invalidate();
    }
}
