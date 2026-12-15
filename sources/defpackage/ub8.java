package defpackage;

import org.telegram.tgnet.tl.TL_stars;
public final class ub8 implements jmc {
    public final byte a;
    public final TL_stars.TL_starGiftUnique b;
    public final long c;
    public final kv7 d;
    public final Object e;
    public final Object f;

    public ub8(kv7 kv7Var, Object obj, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, Object obj2, byte b) {
        this.a = b;
        this.d = kv7Var;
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
        kv7 kv7Var = this.d;
        switch (b) {
            case 0:
                ((uc8) kv7Var).I0((boolean[]) obj4, this.b, this.c, (rb8) obj3, (r3b) obj, (u11) obj2);
                return;
            default:
                p4b p4bVar = (p4b) kv7Var;
                y15 y15Var = (y15) obj3;
                String str = (String) obj2;
                ((u11) obj4).b();
                if (((Boolean) obj).booleanValue()) {
                    z2b z2bVar = p4bVar.L2;
                    if (z2bVar != null) {
                        if (y15Var != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        z2bVar.a(this.b, this.c, z);
                    }
                    if (y15Var != null) {
                        bm.f3(new r15(y15Var, (byte) 3));
                        p4bVar.M0 = true;
                    }
                    p4bVar.dismiss();
                    return;
                }
                return;
        }
    }
}
