package defpackage;

import org.telegram.tgnet.ConnectionsManager;
public final class vgb implements Runnable {
    public final byte a;
    public final zgb b;

    public vgb(zgb zgbVar, byte b) {
        this.a = b;
        this.b = zgbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zgb zgbVar = this.b;
        switch (b) {
            case 0:
                r0e r0eVar = new r0e();
                r0eVar.message = zgbVar.S1.d.getText().toString();
                zgbVar.c2 = ConnectionsManager.getInstance(zgbVar.a).sendRequest(r0eVar, new kpa(zgbVar, (byte) 11));
                return;
            case 1:
                zgbVar.Y0();
                return;
            default:
                px3 px3Var = zgbVar.S1;
                if (zgbVar.isShowing()) {
                    px3Var.d.requestFocus();
                    nm.J3(px3Var.d);
                    return;
                }
                return;
        }
    }
}
