package defpackage;

import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.List;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class u71 implements qmc {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public u71(int i, c1 c1Var, ki7 ki7Var) {
        this.a = (byte) 6;
        this.b = i;
        this.c = c1Var;
        this.d = ki7Var;
    }

    @Override
    public final void a(Object obj) {
        switch (this.a) {
            case 0:
                float f = this.b;
                ((p) this.c).a(Float.valueOf((c4f.a(((Float) obj).floatValue(), 0.0f, 1.0f) * (1.0f / f)) + (((int[]) this.d)[0] / f)), Boolean.FALSE);
                return;
            case 1:
                e eVar = (e) this.c;
                TLRPC.Chat chat = (TLRPC.Chat) this.d;
                TLRPC.Chat chat2 = (TLRPC.Chat) obj;
                eVar.showDialog(new vp2(eVar.getContext(), chat, -chat2.id, new kr2(eVar, this.b, chat2, chat, (byte) 0)));
                return;
            case 2:
                kr4 kr4Var = (kr4) this.c;
                int i = this.b;
                kr4Var.r2 = ((Boolean) obj).booleanValue();
                kr4Var.dismiss();
                ((qmc) this.d).a(Integer.valueOf(i));
                return;
            case 3:
                g39 g39Var = (g39) this.c;
                int i2 = this.b;
                ArrayList arrayList = (ArrayList) obj;
                e eVar2 = g39Var.a;
                q6b q6bVar = g39Var.e;
                q6bVar.a(i2, arrayList);
                ((c39) this.d).g(true);
                g39Var.f(true);
                g39Var.r();
                TL_stars.TL_starGiftCollection c = q6bVar.c(i2);
                if (c != null) {
                    if (arrayList.size() > 1) {
                        e41 R = m41.b0(eVar2).R(((TL_stars.SavedStarGift) arrayList.get(0)).gift.getDocument(), bm.V2(fi6.K("Gift2AddedToCollectionMany", arrayList.size(), ',', c.title)));
                        R.s = false;
                        R.j();
                        return;
                    } else if (arrayList.size() == 1) {
                        TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) arrayList.get(0);
                        e41 R2 = m41.b0(eVar2).R(savedStarGift.gift.getDocument(), bm.V2(fi6.a0(null, null, 2131750344, p4b.p1(savedStarGift.gift), c.title)));
                        R2.s = false;
                        R2.j();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 4:
                bm.f3(new mla((TLRPC.UserFull) obj, (hv0) this.c, this.b, (TLRPC.User) this.d, (byte) 0));
                return;
            case 5:
                Utilities.i.b(new xd7((fdb) this.c, this.b, (List) obj, new ArrayList(), (ri8) this.d, (byte) 29));
                return;
            case 6:
                bm.f3(new mla(this.b, (c1) this.c, (SparseIntArray) obj, (ki7) this.d, (byte) 12));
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
