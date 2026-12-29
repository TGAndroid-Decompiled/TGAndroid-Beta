package defpackage;

import org.telegram.tgnet.ConnectionsManager;
public final class qib implements Runnable {
    public final byte a;
    public final uib b;

    public qib(uib uibVar, byte b) {
        this.a = b;
        this.b = uibVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        uib uibVar = this.b;
        switch (b) {
            case 0:
                o3e o3eVar = new o3e();
                o3eVar.message = uibVar.S1.d.getText().toString();
                uibVar.c2 = ConnectionsManager.getInstance(uibVar.a).sendRequest(o3eVar, new dra(uibVar, (byte) 11));
                return;
            case 1:
                uibVar.Y0();
                return;
            default:
                qx3 qx3Var = uibVar.S1;
                if (uibVar.isShowing()) {
                    qx3Var.d.requestFocus();
                    nm.J3(qx3Var.d);
                    return;
                }
                return;
        }
    }
}
