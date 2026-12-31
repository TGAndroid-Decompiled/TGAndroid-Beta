package defpackage;

import org.telegram.ui.LaunchActivity;
public final class lo0 implements Runnable {
    public final byte a = 0;
    public final iqb b;

    public lo0(zxa zxaVar, iqb iqbVar) {
        this.b = iqbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        iqb iqbVar = this.b;
        switch (b) {
            case 0:
                if (iqbVar != null) {
                    ?? obj = new Object();
                    obj.a = true;
                    LaunchActivity.R().showAsSheet(new zp0(-iqbVar.id), obj);
                    return;
                }
                return;
            default:
                zxa.i2(t4b.l0(true, iqbVar));
                return;
        }
    }

    public lo0(iqb iqbVar) {
        this.b = iqbVar;
    }
}
