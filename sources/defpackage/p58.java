package defpackage;

import org.telegram.tgnet.tl.TL_stars;
public final class p58 implements kfc {
    public final byte a;
    public final TL_stars.TL_starGiftUnique b;
    public final long c;
    public final kp7 d;
    public final Object e;
    public final Object f;

    public p58(kp7 kp7Var, Object obj, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, Object obj2, byte b) {
        this.a = b;
        this.d = kp7Var;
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
        kp7 kp7Var = this.d;
        switch (b) {
            case 0:
                ((p68) kp7Var).H0((boolean[]) obj4, this.b, this.c, (m58) obj3, (vwa) obj, (l11) obj2);
                return;
            default:
                sxa sxaVar = (sxa) kp7Var;
                ay4 ay4Var = (ay4) obj3;
                String str = (String) obj2;
                ((l11) obj4).b();
                if (((Boolean) obj).booleanValue()) {
                    dwa dwaVar = sxaVar.M2;
                    if (dwaVar != null) {
                        if (ay4Var != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        dwaVar.a(this.b, this.c, z);
                    }
                    if (ay4Var != null) {
                        hm.c3(new sx4(ay4Var, (byte) 3));
                        sxaVar.O0 = true;
                    }
                    sxaVar.dismiss();
                    return;
                }
                return;
        }
    }
}
