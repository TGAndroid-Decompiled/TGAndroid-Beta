package defpackage;

import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.List;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class j91 implements cxc {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public j91(int i, b1 b1Var, fp7 fp7Var) {
        this.a = (byte) 7;
        this.b = i;
        this.c = b1Var;
        this.d = fp7Var;
    }

    @Override
    public final void a(Object obj) {
        switch (this.a) {
            case 0:
                float f = this.b;
                ((o) this.c).a(Float.valueOf((igf.a(((Float) obj).floatValue(), 0.0f, 1.0f) * (1.0f / f)) + (((int[]) this.d)[0] / f)), Boolean.FALSE);
                return;
            case 1:
                e eVar = (e) this.c;
                TLRPC.Chat chat = (TLRPC.Chat) this.d;
                TLRPC.Chat chat2 = (TLRPC.Chat) obj;
                eVar.showDialog(new as2(eVar.getContext(), chat, -chat2.id, new qt2(eVar, this.b, chat2, chat, (byte) 0)));
                return;
            case 2:
                lw4 lw4Var = (lw4) this.c;
                int i = this.b;
                lw4Var.u2 = ((Boolean) obj).booleanValue();
                lw4Var.dismiss();
                ((cxc) this.d).a(Integer.valueOf(i));
                return;
            case 3:
                ((o08) this.c).o1((k08) this.d, this.b, (ls7) obj);
                return;
            case 4:
                ta9 ta9Var = (ta9) this.c;
                int i2 = this.b;
                ArrayList arrayList = (ArrayList) obj;
                e eVar2 = ta9Var.a;
                pfb pfbVar = ta9Var.e;
                pfbVar.a(i2, arrayList);
                ((pa9) this.d).g(true);
                ta9Var.f(true);
                ta9Var.r();
                TL_stars.TL_starGiftCollection c = pfbVar.c(i2);
                if (c != null) {
                    if (arrayList.size() > 1) {
                        u51 R = b61.b0(eVar2).R(((TL_stars.SavedStarGift) arrayList.get(0)).gift.getDocument(), cn.W2(uo6.K("Gift2AddedToCollectionMany", arrayList.size(), ',', c.title)));
                        R.s = false;
                        R.j();
                        return;
                    } else if (arrayList.size() == 1) {
                        TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) arrayList.get(0);
                        u51 R2 = b61.b0(eVar2).R(savedStarGift.gift.getDocument(), cn.W2(uo6.a0(null, null, 2131750273, ndb.s1(savedStarGift.gift), c.title)));
                        R2.s = false;
                        R2.j();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 5:
                cn.g3(new bh6((TLRPC.UserFull) obj, (tw0) this.c, this.b, (TLRPC.User) this.d, (byte) 28));
                return;
            case 6:
                Utilities.i.b(new tlb((cmb) this.c, this.b, (List) obj, new ArrayList(), (bq8) this.d, (byte) 0));
                return;
            case 7:
                cn.g3(new qwa(this.b, (b1) this.c, (SparseIntArray) obj, (fp7) this.d, (byte) 12));
                return;
            default:
                ((boolean[]) this.c)[this.b] = ((Boolean) obj).booleanValue();
                ((Runnable) this.d).run();
                return;
        }
    }

    public j91(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public j91(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
