package defpackage;

import org.telegram.tgnet.ConnectionsManager;
public final class gsb implements Runnable {
    public final byte a;
    public final ksb b;

    public gsb(ksb ksbVar, byte b) {
        this.a = b;
        this.b = ksbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ksb ksbVar = this.b;
        switch (b) {
            case 0:
                t8d t8dVar = new t8d();
                t8dVar.message = ksbVar.S1.d.getText().toString();
                ksbVar.c2 = ConnectionsManager.getInstance(ksbVar.a).sendRequest(t8dVar, new sja(ksbVar, (byte) 12));
                return;
            case 1:
                ksbVar.Y0();
                return;
            default:
                q04 q04Var = ksbVar.S1;
                if (ksbVar.isShowing()) {
                    q04Var.d.requestFocus();
                    an.J3(q04Var.d);
                    return;
                }
                return;
        }
    }
}
