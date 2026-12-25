package defpackage;

import org.telegram.tgnet.tl.TL_stars;
public final class cj8 implements vwc {
    public final byte a;
    public final TL_stars.TL_starGiftUnique b;
    public final long c;
    public final r28 d;
    public final Object e;
    public final Object f;

    public cj8(r28 r28Var, Object obj, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, Object obj2, byte b) {
        this.a = b;
        this.d = r28Var;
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
        r28 r28Var = this.d;
        switch (b) {
            case 0:
                ((ck8) r28Var).P0((boolean[]) obj4, this.b, this.c, (zi8) obj3, (qcb) obj, (j31) obj2);
                return;
            default:
                ndb ndbVar = (ndb) r28Var;
                j75 j75Var = (j75) obj3;
                String str = (String) obj2;
                ((j31) obj4).b();
                if (((Boolean) obj).booleanValue()) {
                    ybb ybbVar = ndbVar.O2;
                    if (ybbVar != null) {
                        if (j75Var != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        ybbVar.a(this.b, this.c, z);
                    }
                    if (j75Var != null) {
                        cn.g3(new b75(j75Var, (byte) 3));
                        ndbVar.P0 = true;
                    }
                    ndbVar.dismiss();
                    return;
                }
                return;
        }
    }
}
