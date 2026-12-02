package defpackage;

import org.telegram.tgnet.tl.TL_stars;
public final class h88 implements jic {
    public final byte a;
    public final TL_stars.TL_starGiftUnique b;
    public final long c;
    public final as7 d;
    public final Object e;
    public final Object f;

    public h88(as7 as7Var, Object obj, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, Object obj2, byte b) {
        this.a = b;
        this.d = as7Var;
        this.e = obj;
        this.b = tL_starGiftUnique;
        this.c = j;
        this.f = obj2;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        boolean z;
        byte b = this.a;
        Object obj3 = this.f;
        Object obj4 = this.e;
        as7 as7Var = this.d;
        switch (b) {
            case 0:
                ((h98) as7Var).H0((boolean[]) obj4, this.b, this.c, (e88) obj3, (tza) obj, (j11) obj2);
                return;
            default:
                q0b q0bVar = (q0b) as7Var;
                qz4 qz4Var = (qz4) obj3;
                String str = (String) obj2;
                ((j11) obj4).b();
                if (((Boolean) obj).booleanValue()) {
                    cza czaVar = q0bVar.I2;
                    if (czaVar != null) {
                        if (qz4Var != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        czaVar.b(this.b, this.c, z);
                    }
                    if (qz4Var != null) {
                        ol.d3(new jz4(qz4Var, (byte) 3));
                        q0bVar.M0 = true;
                    }
                    q0bVar.dismiss();
                    return;
                }
                return;
        }
    }
}
