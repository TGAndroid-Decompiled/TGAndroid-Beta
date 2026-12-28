package defpackage;

import org.telegram.ui.LaunchActivity;
public final class ro0 implements Runnable {
    public final byte a = 1;
    public final tub b;

    public ro0(c3b c3bVar, tub tubVar) {
        this.b = tubVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        tub tubVar = this.b;
        switch (b) {
            case 0:
                if (tubVar != null) {
                    ?? obj = new Object();
                    obj.a = true;
                    LaunchActivity.R().showAsSheet(new hq0(-tubVar.id), obj);
                    return;
                }
                return;
            default:
                c3b.h2(z9b.m0(tubVar, true));
                return;
        }
    }

    public ro0(tub tubVar) {
        this.b = tubVar;
    }
}
