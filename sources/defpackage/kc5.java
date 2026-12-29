package defpackage;

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;
public final class kc5 implements nbf {
    public final byte a = 0;
    public final int b;
    public final long c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final TLObject g;
    public final Object h;
    public final Object i;

    public kc5(uc5 uc5Var, ac5 ac5Var, dmd dmdVar, kvc kvcVar, String str, byte[] bArr, long j, int i) {
        this.d = uc5Var;
        this.e = ac5Var;
        this.f = dmdVar;
        this.g = kvcVar;
        this.h = str;
        this.i = bArr;
        this.c = j;
        this.b = i;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                uc5 uc5Var = (uc5) this.d;
                ac5 ac5Var = (ac5) this.e;
                dmd dmdVar = (dmd) this.f;
                kvc kvcVar = (kvc) this.g;
                String str = (String) this.h;
                byte[] bArr = (byte[]) this.i;
                long j = this.c;
                int i = this.b;
                pa5 pa5Var = (pa5) obj;
                String str2 = (String) obj2;
                uc5Var.getClass();
                if (pa5Var != null && str2 == null) {
                    pa5 b = pa5Var.b();
                    Utilities.e.b(new wt0(uc5Var, dmdVar, kvcVar, b, str, bArr, new kg2(b, ac5Var, (byte) 25), j, i));
                    return;
                }
                uc5Var.h = false;
                if (str2 == null) {
                    str2 = "Recovery phrase is unavailable";
                }
                ac5Var.a(null, str2);
                return;
            default:
                v4b v4bVar = (v4b) this.d;
                o1b o1bVar = (o1b) this.e;
                c cVar = (c) this.f;
                int i2 = this.b;
                long j2 = this.c;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.g;
                wq2 wq2Var = (wq2) this.h;
                wy6 wy6Var = (wy6) this.i;
                lid lidVar = (lid) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (lidVar == null) {
                    v4bVar.U0().g0(tL_error, false);
                    o1bVar.run();
                    return;
                } else if (cVar.C() < lidVar.amount) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, v4bVar.K0, v4bVar.getContext());
                    alertDialog$Builder.a.V = fj6.M0(2131742473, null);
                    alertDialog$Builder.a.X = fj6.V(null, null, 2131742472, c.t(lidVar.amount, false));
                    alertDialog$Builder.g(fj6.M0(2131742471, null), null);
                    alertDialog$Builder.j(fj6.M0(2131742315, null), new oi(v4bVar, i2, (byte) 22));
                    alertDialog$Builder.o();
                    o1bVar.run();
                    return;
                } else {
                    cVar.j(mk7.w1(i2).b2(Long.valueOf(j2)), cVar.g(tL_starGiftUnique), lidVar, new yn9(v4bVar, o1bVar, (byte) 15), new oh1(v4bVar, wq2Var, tL_starGiftUnique, wy6Var, i2, j2));
                    return;
                }
        }
    }

    public kc5(v4b v4bVar, o1b o1bVar, c cVar, int i, long j, TL_stars.TL_starGiftUnique tL_starGiftUnique, wq2 wq2Var, wy6 wy6Var) {
        this.d = v4bVar;
        this.e = o1bVar;
        this.f = cVar;
        this.b = i;
        this.c = j;
        this.g = tL_starGiftUnique;
        this.h = wq2Var;
        this.i = wy6Var;
    }
}
