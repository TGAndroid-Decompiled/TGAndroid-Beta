package defpackage;

import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.List;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class j61 implements gfc {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public j61(int i, c1 c1Var, tc7 tc7Var) {
        this.a = (byte) 6;
        this.b = i;
        this.c = c1Var;
        this.d = tc7Var;
    }

    @Override
    public final void a(Object obj) {
        switch (this.a) {
            case 0:
                float f = this.b;
                ((p) this.c).a(Float.valueOf((bwe.a(((Float) obj).floatValue(), 0.0f, 1.0f) * (1.0f / f)) + (((int[]) this.d)[0] / f)), Boolean.FALSE);
                return;
            case 1:
                e eVar = (e) this.c;
                TLRPC.Chat chat = (TLRPC.Chat) this.d;
                TLRPC.Chat chat2 = (TLRPC.Chat) obj;
                eVar.showDialog(new tn2(eVar.getContext(), chat, -chat2.id, new ip2(eVar, this.b, chat2, chat, (byte) 0)));
                return;
            case 2:
                no4 no4Var = (no4) this.c;
                int i = this.b;
                no4Var.v2 = ((Boolean) obj).booleanValue();
                no4Var.dismiss();
                ((gfc) this.d).a(Integer.valueOf(i));
                return;
            case 3:
                kw8 kw8Var = (kw8) this.c;
                int i2 = this.b;
                ArrayList arrayList = (ArrayList) obj;
                e eVar2 = kw8Var.a;
                mza mzaVar = kw8Var.e;
                mzaVar.a(i2, arrayList);
                ((gw8) this.d).f(true);
                kw8Var.f(true);
                kw8Var.o();
                TL_stars.TL_starGiftCollection c = mzaVar.c(i2);
                if (c != null) {
                    if (arrayList.size() > 1) {
                        w21 R = e31.b0(eVar2).R(((TL_stars.SavedStarGift) arrayList.get(0)).gift.getDocument(), gl.T2(sc6.K("Gift2AddedToCollectionMany", arrayList.size(), ',', c.title)));
                        R.s = false;
                        R.j();
                        return;
                    } else if (arrayList.size() == 1) {
                        TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) arrayList.get(0);
                        w21 R2 = e31.b0(eVar2).R(savedStarGift.gift.getDocument(), gl.T2(sc6.a0(null, null, 2131750346, kxa.u1(savedStarGift.gift), c.title)));
                        R2.s = false;
                        R2.j();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 4:
                gl.d3(new a56((TLRPC.UserFull) obj, (yt0) this.c, this.b, (TLRPC.User) this.d, (byte) 26));
                return;
            case 5:
                Utilities.i.c(new s87((a6b) this.c, this.b, (List) obj, new ArrayList(), (ec8) this.d, (byte) 27));
                return;
            case 6:
                gl.d3(new fia(this.b, (c1) this.c, (SparseIntArray) obj, (tc7) this.d, (byte) 8));
                return;
            default:
                ((boolean[]) this.c)[this.b] = ((Boolean) obj).booleanValue();
                ((Runnable) this.d).run();
                return;
        }
    }

    public j61(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public j61(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
