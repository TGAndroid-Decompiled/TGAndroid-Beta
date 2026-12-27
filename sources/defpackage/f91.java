package defpackage;

import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.List;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class f91 implements qhe {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public f91(int i, b1 b1Var, np7 np7Var) {
        this.a = (byte) 7;
        this.b = i;
        this.c = b1Var;
        this.d = np7Var;
    }

    @Override
    public final void a(Object obj) {
        switch (this.a) {
            case 0:
                float f = this.b;
                ((o) this.c).a(Float.valueOf((x0h.a(((Float) obj).floatValue(), 0.0f, 1.0f) * (1.0f / f)) + (((int[]) this.d)[0] / f)), Boolean.FALSE);
                return;
            case 1:
                e eVar = (e) this.c;
                TLRPC.Chat chat = (TLRPC.Chat) this.d;
                TLRPC.Chat chat2 = (TLRPC.Chat) obj;
                eVar.showDialog(new ur2(eVar.getContext(), chat, -chat2.id, new kt2(eVar, this.b, chat2, chat, (byte) 0)));
                return;
            case 2:
                hw4 hw4Var = (hw4) this.c;
                int i = this.b;
                hw4Var.u2 = ((Boolean) obj).booleanValue();
                hw4Var.dismiss();
                ((qhe) this.d).a(Integer.valueOf(i));
                return;
            case 3:
                ((y08) this.c).o1((u08) this.d, this.b, (vs7) obj);
                return;
            case 4:
                ob9 ob9Var = (ob9) this.c;
                int i2 = this.b;
                ArrayList arrayList = (ArrayList) obj;
                e eVar2 = ob9Var.a;
                igb igbVar = ob9Var.e;
                igbVar.a(i2, arrayList);
                ((kb9) this.d).g(true);
                ob9Var.f(true);
                ob9Var.r();
                TL_stars.TL_starGiftCollection c = igbVar.c(i2);
                if (c != null) {
                    if (arrayList.size() > 1) {
                        q51 R = x51.b0(eVar2).R(((TL_stars.SavedStarGift) arrayList.get(0)).gift.getDocument(), an.X2(qo6.K("Gift2AddedToCollectionMany", arrayList.size(), ',', c.title)));
                        R.s = false;
                        R.j();
                        return;
                    } else if (arrayList.size() == 1) {
                        TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) arrayList.get(0);
                        q51 R2 = x51.b0(eVar2).R(savedStarGift.gift.getDocument(), an.X2(qo6.a0(null, null, 2131750273, geb.s1(savedStarGift.gift), c.title)));
                        R2.s = false;
                        R2.j();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 5:
                an.h3(new wg6((TLRPC.UserFull) obj, (pw0) this.c, this.b, (TLRPC.User) this.d, (byte) 28));
                return;
            case 6:
                Utilities.i.b(new lmb((umb) this.c, this.b, (List) obj, new ArrayList(), (wq8) this.d, (byte) 0));
                return;
            case 7:
                an.h3(new ixa(this.b, (b1) this.c, (SparseIntArray) obj, (np7) this.d, (byte) 12));
                return;
            default:
                ((boolean[]) this.c)[this.b] = ((Boolean) obj).booleanValue();
                ((Runnable) this.d).run();
                return;
        }
    }

    public f91(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public f91(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
