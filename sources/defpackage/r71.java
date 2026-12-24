package defpackage;

import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.List;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class r71 implements cqc {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public r71(int i, c1 c1Var, sj7 sj7Var) {
        this.a = (byte) 7;
        this.b = i;
        this.c = c1Var;
        this.d = sj7Var;
    }

    @Override
    public final void a(Object obj) {
        switch (this.a) {
            case 0:
                float f = this.b;
                ((p) this.c).a(Float.valueOf((u7f.a(((Float) obj).floatValue(), 0.0f, 1.0f) * (1.0f / f)) + (((int[]) this.d)[0] / f)), Boolean.FALSE);
                return;
            case 1:
                e eVar = (e) this.c;
                TLRPC.Chat chat = (TLRPC.Chat) this.d;
                TLRPC.Chat chat2 = (TLRPC.Chat) obj;
                eVar.showDialog(new tp2(eVar.getContext(), chat, -chat2.id, new ir2(eVar, this.b, chat2, chat, (byte) 0)));
                return;
            case 2:
                mr4 mr4Var = (mr4) this.c;
                int i = this.b;
                mr4Var.r2 = ((Boolean) obj).booleanValue();
                mr4Var.dismiss();
                ((cqc) this.d).a(Integer.valueOf(i));
                return;
            case 3:
                ((su7) this.c).h1((ou7) this.d, this.b, (zm7) obj);
                return;
            case 4:
                b59 b59Var = (b59) this.c;
                int i2 = this.b;
                ArrayList arrayList = (ArrayList) obj;
                e eVar2 = b59Var.a;
                q8b q8bVar = b59Var.e;
                q8bVar.a(i2, arrayList);
                ((x49) this.d).g(true);
                b59Var.f(true);
                b59Var.r();
                TL_stars.TL_starGiftCollection c = q8bVar.c(i2);
                if (c != null) {
                    if (arrayList.size() > 1) {
                        b41 R = j41.b0(eVar2).R(((TL_stars.SavedStarGift) arrayList.get(0)).gift.getDocument(), bm.W2(wi6.K("Gift2AddedToCollectionMany", arrayList.size(), ',', c.title)));
                        R.s = false;
                        R.j();
                        return;
                    } else if (arrayList.size() == 1) {
                        TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) arrayList.get(0);
                        b41 R2 = j41.b0(eVar2).R(savedStarGift.gift.getDocument(), bm.W2(wi6.a0(null, null, 2131750307, o6b.s1(savedStarGift.gift), c.title)));
                        R2.s = false;
                        R2.j();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 5:
                bm.g3(new cb6((TLRPC.UserFull) obj, (dv0) this.c, this.b, (TLRPC.User) this.d, (byte) 28));
                return;
            case 6:
                Utilities.i.b(new xeb((gfb) this.c, this.b, (List) obj, new ArrayList(), (mk8) this.d, (byte) 0));
                return;
            case 7:
                bm.g3(new aqa(this.b, (c1) this.c, (SparseIntArray) obj, (sj7) this.d, (byte) 12));
                return;
            default:
                ((boolean[]) this.c)[this.b] = ((Boolean) obj).booleanValue();
                ((Runnable) this.d).run();
                return;
        }
    }

    public r71(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public r71(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
