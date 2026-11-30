package defpackage;

import org.telegram.tgnet.tl.TL_stars;
public final class f58 implements zec {
    public final byte a;
    public final TL_stars.TL_starGiftUnique b;
    public final long c;
    public final ap7 d;
    public final Object e;
    public final Object f;

    public f58(ap7 ap7Var, Object obj, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, Object obj2, byte b) {
        this.a = b;
        this.d = ap7Var;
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
        ap7 ap7Var = this.d;
        switch (b) {
            case 0:
                ((g68) ap7Var).G0((boolean[]) obj4, this.b, this.c, (c58) obj3, (nwa) obj, (m01) obj2);
                return;
            default:
                kxa kxaVar = (kxa) ap7Var;
                ex4 ex4Var = (ex4) obj3;
                String str = (String) obj2;
                ((m01) obj4).b();
                if (((Boolean) obj).booleanValue()) {
                    wva wvaVar = kxaVar.M2;
                    if (wvaVar != null) {
                        if (ex4Var != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        wvaVar.a(this.b, this.c, z);
                    }
                    if (ex4Var != null) {
                        gl.d3(new xw4(ex4Var, (byte) 3));
                        kxaVar.O0 = true;
                    }
                    kxaVar.dismiss();
                    return;
                }
                return;
        }
    }
}
