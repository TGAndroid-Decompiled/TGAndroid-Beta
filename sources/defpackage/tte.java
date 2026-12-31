package defpackage;

import android.text.TextUtils;
public final class tte implements Runnable {
    public final byte a;
    public final ute b;

    public tte(ute uteVar, byte b) {
        this.a = b;
        this.b = uteVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ute uteVar = this.b;
        switch (b) {
            case 0:
                uteVar.k0();
                return;
            default:
                for (fcf fcfVar : uteVar.f) {
                    fcfVar.e();
                }
                za zaVar = uteVar.a;
                if (zaVar != null && zaVar.j3 != null) {
                    if (uteVar.r != cf6.c() || !TextUtils.equals(uteVar.s, ute.m0())) {
                        uteVar.a.j3.O(true);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
