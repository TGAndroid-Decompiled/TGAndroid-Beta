package defpackage;

import android.content.Context;
public final class m8a implements Runnable {
    public final byte a;
    public final t8a b;

    public m8a(t8a t8aVar, byte b) {
        this.a = b;
        this.b = t8aVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        t8a t8aVar = this.b;
        switch (b) {
            case 0:
                t8aVar.W0(false);
                return;
            case 1:
                t8aVar.W0(true);
                return;
            case 2:
                t8aVar.dismiss();
                return;
            case 3:
                zxa zxaVar = new zxa(t8aVar.getContext(), t8aVar.S1, t8aVar.T1, t8aVar.K0, null);
                long j = t8aVar.W1.id;
                String str = t8aVar.Z1;
                zxaVar.r3 = true;
                l0b.v(zxaVar.a, false).H(j, new li9(zxaVar, str, (byte) 13));
                return;
            case 4:
                Context context = t8aVar.getContext();
                a10.X0(t8aVar.W1, t8aVar.K0, context);
                return;
            default:
                new d2b(t8aVar.getContext(), t8aVar.K0).show();
                return;
        }
    }
}
