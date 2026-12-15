package defpackage;

import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.List;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class u71 implements zmc {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public u71(int i, c1 c1Var, oi7 oi7Var) {
        this.a = (byte) 6;
        this.b = i;
        this.c = c1Var;
        this.d = oi7Var;
    }

    @Override
    public final void a(Object obj) {
        switch (this.a) {
            case 0:
                float f = this.b;
                ((p) this.c).a(Float.valueOf((o4f.a(((Float) obj).floatValue(), 0.0f, 1.0f) * (1.0f / f)) + (((int[]) this.d)[0] / f)), Boolean.FALSE);
                return;
            case 1:
                e eVar = (e) this.c;
                TLRPC.Chat chat = (TLRPC.Chat) this.d;
                TLRPC.Chat chat2 = (TLRPC.Chat) obj;
                eVar.showDialog(new vp2(eVar.getContext(), chat, -chat2.id, new kr2(eVar, this.b, chat2, chat, (byte) 0)));
                return;
            case 2:
                nr4 nr4Var = (nr4) this.c;
                int i = this.b;
                nr4Var.r2 = ((Boolean) obj).booleanValue();
                nr4Var.dismiss();
                ((zmc) this.d).a(Integer.valueOf(i));
                return;
            case 3:
                k39 k39Var = (k39) this.c;
                int i2 = this.b;
                ArrayList arrayList = (ArrayList) obj;
                e eVar2 = k39Var.a;
                u6b u6bVar = k39Var.e;
                u6bVar.a(i2, arrayList);
                ((g39) this.d).g(true);
                k39Var.f(true);
                k39Var.r();
                TL_stars.TL_starGiftCollection c = u6bVar.c(i2);
                if (c != null) {
                    if (arrayList.size() > 1) {
                        e41 R = m41.b0(eVar2).R(((TL_stars.SavedStarGift) arrayList.get(0)).gift.getDocument(), bm.V2(ii6.K("Gift2AddedToCollectionMany", arrayList.size(), ',', c.title)));
                        R.s = false;
                        R.j();
                        return;
                    } else if (arrayList.size() == 1) {
                        TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) arrayList.get(0);
                        e41 R2 = m41.b0(eVar2).R(savedStarGift.gift.getDocument(), bm.V2(ii6.a0(null, null, 2131750344, t4b.p1(savedStarGift.gift), c.title)));
                        R2.s = false;
                        R2.j();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 4:
                bm.f3(new qla((TLRPC.UserFull) obj, (hv0) this.c, this.b, (TLRPC.User) this.d, (byte) 0));
                return;
            case 5:
                Utilities.i.b(new be7((jdb) this.c, this.b, (List) obj, new ArrayList(), (vi8) this.d, (byte) 29));
                return;
            case 6:
                bm.f3(new qla(this.b, (c1) this.c, (SparseIntArray) obj, (oi7) this.d, (byte) 13));
                return;
            default:
                ((boolean[]) this.c)[this.b] = ((Boolean) obj).booleanValue();
                ((Runnable) this.d).run();
                return;
        }
    }

    public u71(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public u71(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
