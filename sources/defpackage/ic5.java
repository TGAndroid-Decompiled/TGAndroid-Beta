package defpackage;

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;
public final class ic5 implements w7f {
    public final byte a = 1;
    public final int b;
    public final long c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final TLObject g;
    public final Object h;
    public final Object i;

    public ic5(sc5 sc5Var, yb5 yb5Var, jjd jjdVar, rsc rscVar, String str, byte[] bArr, long j, int i) {
        this.d = sc5Var;
        this.e = yb5Var;
        this.f = jjdVar;
        this.g = rscVar;
        this.h = str;
        this.i = bArr;
        this.c = j;
        this.b = i;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                sc5 sc5Var = (sc5) this.d;
                yb5 yb5Var = (yb5) this.e;
                jjd jjdVar = (jjd) this.f;
                rsc rscVar = (rsc) this.g;
                String str = (String) this.h;
                byte[] bArr = (byte[]) this.i;
                long j = this.c;
                int i = this.b;
                oa5 oa5Var = (oa5) obj;
                String str2 = (String) obj2;
                sc5Var.getClass();
                if (oa5Var != null && str2 == null) {
                    oa5 b = oa5Var.b();
                    Utilities.e.b(new wt0(sc5Var, jjdVar, rscVar, b, str, bArr, new jg2(b, yb5Var, (byte) 25), j, i));
                    return;
                }
                sc5Var.h = false;
                if (str2 == null) {
                    str2 = "Recovery phrase is unavailable";
                }
                yb5Var.a(null, str2);
                return;
            default:
                c3b c3bVar = (c3b) this.d;
                r0b r0bVar = (r0b) this.e;
                c cVar = (c) this.f;
                int i2 = this.b;
                long j2 = this.c;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.g;
                vq2 vq2Var = (vq2) this.h;
                bg7 bg7Var = (bg7) this.i;
                rfd rfdVar = (rfd) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (rfdVar == null) {
                    c3bVar.U0().g0(tL_error, false);
                    r0bVar.run();
                    return;
                } else if (cVar.C() < rfdVar.amount) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, c3bVar.K0, c3bVar.getContext());
                    alertDialog$Builder.a.V = ki6.M0(2131742508, null);
                    alertDialog$Builder.a.X = ki6.V(null, null, 2131742507, c.t(rfdVar.amount, false));
                    alertDialog$Builder.g(ki6.M0(2131742506, null), null);
                    alertDialog$Builder.j(ki6.M0(2131742350, null), new oi(c3bVar, i2, (byte) 22));
                    alertDialog$Builder.o();
                    r0bVar.run();
                    return;
                } else {
                    cVar.j(gj7.w1(i2).b2(Long.valueOf(j2)), cVar.g(tL_starGiftUnique), rfdVar, new jl9(c3bVar, r0bVar, (byte) 16), new nh1(c3bVar, vq2Var, tL_starGiftUnique, bg7Var, i2, j2));
                    return;
                }
        }
    }

    public ic5(c3b c3bVar, r0b r0bVar, c cVar, int i, long j, TL_stars.TL_starGiftUnique tL_starGiftUnique, vq2 vq2Var, bg7 bg7Var) {
        this.d = c3bVar;
        this.e = r0bVar;
        this.f = cVar;
        this.b = i;
        this.c = j;
        this.g = tL_starGiftUnique;
        this.h = vq2Var;
        this.i = bg7Var;
    }
}
