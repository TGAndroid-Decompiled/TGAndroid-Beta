package defpackage;

import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class ok8 implements kyc {
    public final byte a;
    public final pk8 b;

    public ok8(pk8 pk8Var, byte b) {
        this.a = b;
        this.b = pk8Var;
    }

    @Override
    public final void a(Object obj) {
        TL_stars.StarGift starGift;
        int i;
        wk8 wk8Var;
        bl8 bl8Var;
        wk8 wk8Var2;
        byte b = this.a;
        pk8 pk8Var = this.b;
        switch (b) {
            case 0:
                Integer num = (Integer) obj;
                wk8 wk8Var3 = pk8Var.e;
                if (num.intValue() == 0) {
                    starGift = null;
                } else {
                    starGift = (TL_stars.StarGift) wk8Var3.Q.get(num);
                }
                wk8Var3.O = starGift;
                dl8 dl8Var = wk8Var3.t0;
                pu9 pu9Var = wk8Var3.N;
                if (starGift == null) {
                    if (pu9Var != null) {
                        pu9Var.i();
                        wk8Var3.N = null;
                    }
                } else if (pu9Var == null || !pu9Var.k(starGift.id)) {
                    i = ((e) dl8Var).currentAccount;
                    pu9 pu9Var2 = new pu9(i, wk8Var3.O.id, new ok8(pk8Var, (byte) 2));
                    pu9Var2.x = true;
                    wk8Var3.N = pu9Var2;
                    pu9Var2.q(false);
                }
                wk8Var3.e();
                if (dl8Var.M.getCurrentPosition() == 1) {
                    wk8Var = dl8Var.n;
                } else {
                    wk8Var = dl8Var.h;
                }
                wk8Var.d();
                return;
            case 1:
                wk8 wk8Var4 = pk8Var.e;
                wk8Var4.h = ((Integer) obj).intValue();
                wk8Var4.r = null;
                wk8Var4.s = null;
                wk8Var4.M = null;
                wk8Var4.j(true);
                wk8Var4.i();
                wk8Var4.f(true);
                vk8 vk8Var = wk8Var4.H;
                if (vk8Var != null) {
                    vk8Var.invalidate();
                }
                dl8 dl8Var2 = wk8Var4.t0;
                wk8 wk8Var5 = dl8Var2.n;
                if (wk8Var5 != null && (bl8Var = wk8Var5.a) != null && (wk8Var2 = dl8Var2.h) != null) {
                    bl8Var.a(wk8Var2.h);
                    return;
                }
                return;
            default:
                Boolean bool = (Boolean) obj;
                pk8Var.e.d();
                return;
        }
    }
}
