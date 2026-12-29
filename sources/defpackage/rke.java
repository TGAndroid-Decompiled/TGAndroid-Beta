package defpackage;

import android.text.TextUtils;
public final class rke implements Runnable {
    public final byte a;
    public final ske b;

    public rke(ske skeVar, byte b) {
        this.a = b;
        this.b = skeVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ske skeVar = this.b;
        switch (b) {
            case 0:
                skeVar.l0();
                return;
            default:
                for (y3f y3fVar : skeVar.f) {
                    y3fVar.e();
                }
                xa xaVar = skeVar.a;
                if (xaVar != null && xaVar.j3 != null) {
                    if (skeVar.r != qi6.c() || !TextUtils.equals(skeVar.s, ske.n0())) {
                        skeVar.a.j3.O(true);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
