package defpackage;

import org.telegram.tgnet.ConnectionsManager;
public final class mbb implements Runnable {
    public final byte a;
    public final qbb b;

    public mbb(qbb qbbVar, byte b) {
        this.a = b;
        this.b = qbbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qbb qbbVar = this.b;
        switch (b) {
            case 0:
                pce pceVar = new pce();
                pceVar.message = qbbVar.S1.d.getText().toString();
                qbbVar.c2 = ConnectionsManager.getInstance(qbbVar.a).sendRequest(pceVar, new oka(qbbVar, (byte) 11));
                return;
            case 1:
                qbbVar.Y0();
                return;
            default:
                zv3 zv3Var = qbbVar.S1;
                if (qbbVar.isShowing()) {
                    zv3Var.d.requestFocus();
                    pm.J3(zv3Var.d);
                    return;
                }
                return;
        }
    }
}
