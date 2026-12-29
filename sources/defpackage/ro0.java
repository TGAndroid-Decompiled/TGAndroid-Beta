package defpackage;

import org.telegram.ui.LaunchActivity;
public final class ro0 implements Runnable {
    public final byte a = 0;
    public final bxb b;

    public ro0(v4b v4bVar, bxb bxbVar) {
        this.b = bxbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bxb bxbVar = this.b;
        switch (b) {
            case 0:
                if (bxbVar != null) {
                    ?? obj = new Object();
                    obj.a = true;
                    LaunchActivity.R().showAsSheet(new hq0(-bxbVar.id), obj);
                    return;
                }
                return;
            default:
                v4b.h2(sbb.m0(bxbVar, true));
                return;
        }
    }

    public ro0(bxb bxbVar) {
        this.b = bxbVar;
    }
}
