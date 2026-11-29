package defpackage;

import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.List;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class i71 implements rfc {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public i71(int i, c1 c1Var, pd7 pd7Var) {
        this.a = (byte) 6;
        this.b = i;
        this.c = c1Var;
        this.d = pd7Var;
    }

    @Override
    public final void a(Object obj) {
        switch (this.a) {
            case 0:
                float f = this.b;
                ((p) this.c).a(Float.valueOf((owe.a(((Float) obj).floatValue(), 0.0f, 1.0f) * (1.0f / f)) + (((int[]) this.d)[0] / f)), Boolean.FALSE);
                return;
            case 1:
                e eVar = (e) this.c;
                TLRPC.Chat chat = (TLRPC.Chat) this.d;
                TLRPC.Chat chat2 = (TLRPC.Chat) obj;
                eVar.showDialog(new qo2(eVar.getContext(), chat, -chat2.id, new fq2(eVar, this.b, chat2, chat, (byte) 0)));
                return;
            case 2:
                so4 so4Var = (so4) this.c;
                int i = this.b;
                so4Var.v2 = ((Boolean) obj).booleanValue();
                so4Var.dismiss();
                ((rfc) this.d).a(Integer.valueOf(i));
                return;
            case 3:
                uw8 uw8Var = (uw8) this.c;
                int i2 = this.b;
                ArrayList arrayList = (ArrayList) obj;
                e eVar2 = uw8Var.a;
                uza uzaVar = uw8Var.e;
                uzaVar.a(i2, arrayList);
                ((qw8) this.d).f(true);
                uw8Var.f(true);
                uw8Var.o();
                TL_stars.TL_starGiftCollection c = uzaVar.c(i2);
                if (c != null) {
                    if (arrayList.size() > 1) {
                        v31 R = d41.b0(eVar2).R(((TL_stars.SavedStarGift) arrayList.get(0)).gift.getDocument(), hm.S2(nd6.K("Gift2AddedToCollectionMany", arrayList.size(), ',', c.title)));
                        R.s = false;
                        R.j();
                        return;
                    } else if (arrayList.size() == 1) {
                        TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) arrayList.get(0);
                        v31 R2 = d41.b0(eVar2).R(savedStarGift.gift.getDocument(), hm.S2(nd6.a0(null, null, 2131750322, sxa.u1(savedStarGift.gift), c.title)));
                        R2.s = false;
                        R2.j();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 4:
                hm.c3(new v56((TLRPC.UserFull) obj, (yu0) this.c, this.b, (TLRPC.User) this.d, (byte) 27));
                return;
            case 5:
                Utilities.i.c(new o97((h6b) this.c, this.b, (List) obj, new ArrayList(), (nc8) this.d, (byte) 28));
                return;
            case 6:
                hm.c3(new yha(this.b, (c1) this.c, (SparseIntArray) obj, (pd7) this.d, (byte) 9));
                return;
            default:
                ((boolean[]) this.c)[this.b] = ((Boolean) obj).booleanValue();
                ((Runnable) this.d).run();
                return;
        }
    }

    public i71(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public i71(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
