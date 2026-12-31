package defpackage;
public final class l9a implements Runnable {
    public final byte a;
    public final hba b;
    public final fac c;
    public final int d;

    public l9a(hba hbaVar, fac facVar, int i, byte b) {
        this.a = b;
        this.b = hbaVar;
        this.c = facVar;
        this.d = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.d;
        fac facVar = this.c;
        hba hbaVar = this.b;
        boolean z = true;
        switch (b) {
            case 0:
                facVar.send_state = 2;
                hbaVar.getNotificationCenter().k(23, Integer.valueOf(facVar.id));
                hbaVar.c0(facVar.id);
                int i2 = facVar.id;
                if (i == 0) {
                    z = false;
                }
                hbaVar.h0(i2, z);
                return;
            default:
                facVar.send_state = 0;
                hbaVar.getNotificationCenter().k(20, Integer.valueOf(i));
                return;
        }
    }
}
