package defpackage;

import org.telegram.tgnet.tl.TL_stars;
public final class n78 implements ihc {
    public final byte a;
    public final TL_stars.TL_starGiftUnique b;
    public final long c;
    public final gr7 d;
    public final Object e;
    public final Object f;

    public n78(gr7 gr7Var, Object obj, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, Object obj2, byte b) {
        this.a = b;
        this.d = gr7Var;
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
        gr7 gr7Var = this.d;
        switch (b) {
            case 0:
                ((n88) gr7Var).G0((boolean[]) obj4, this.b, this.c, (k78) obj3, (wya) obj, (x01) obj2);
                return;
            default:
                tza tzaVar = (tza) gr7Var;
                vy4 vy4Var = (vy4) obj3;
                String str = (String) obj2;
                ((x01) obj4).b();
                if (((Boolean) obj).booleanValue()) {
                    fya fyaVar = tzaVar.I2;
                    if (fyaVar != null) {
                        if (vy4Var != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        fyaVar.a(this.b, this.c, z);
                    }
                    if (vy4Var != null) {
                        gl.d3(new oy4(vy4Var, (byte) 3));
                        tzaVar.M0 = true;
                    }
                    tzaVar.dismiss();
                    return;
                }
                return;
        }
    }
}
