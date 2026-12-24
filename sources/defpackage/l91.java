package defpackage;

import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.List;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class l91 implements kyc {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public l91(int i, b1 b1Var, sp7 sp7Var) {
        this.a = (byte) 7;
        this.b = i;
        this.c = b1Var;
        this.d = sp7Var;
    }

    @Override
    public final void a(Object obj) {
        switch (this.a) {
            case 0:
                float f = this.b;
                ((o) this.c).a(Float.valueOf((qhf.a(((Float) obj).floatValue(), 0.0f, 1.0f) * (1.0f / f)) + (((int[]) this.d)[0] / f)), Boolean.FALSE);
                return;
            case 1:
                e eVar = (e) this.c;
                TLRPC.Chat chat = (TLRPC.Chat) this.d;
                TLRPC.Chat chat2 = (TLRPC.Chat) obj;
                eVar.showDialog(new cs2(eVar.getContext(), chat, -chat2.id, new st2(eVar, this.b, chat2, chat, (byte) 0)));
                return;
            case 2:
                nw4 nw4Var = (nw4) this.c;
                int i = this.b;
                nw4Var.u2 = ((Boolean) obj).booleanValue();
                nw4Var.dismiss();
                ((kyc) this.d).a(Integer.valueOf(i));
                return;
            case 3:
                ((c18) this.c).o1((y08) this.d, this.b, (zs7) obj);
                return;
            case 4:
                sb9 sb9Var = (sb9) this.c;
                int i2 = this.b;
                ArrayList arrayList = (ArrayList) obj;
                e eVar2 = sb9Var.a;
                ogb ogbVar = sb9Var.e;
                ogbVar.a(i2, arrayList);
                ((ob9) this.d).g(true);
                sb9Var.f(true);
                sb9Var.r();
                TL_stars.TL_starGiftCollection c = ogbVar.c(i2);
                if (c != null) {
                    if (arrayList.size() > 1) {
                        w51 R = d61.b0(eVar2).R(((TL_stars.SavedStarGift) arrayList.get(0)).gift.getDocument(), cn.W2(xo6.K("Gift2AddedToCollectionMany", arrayList.size(), ',', c.title)));
                        R.s = false;
                        R.j();
                        return;
                    } else if (arrayList.size() == 1) {
                        TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) arrayList.get(0);
                        w51 R2 = d61.b0(eVar2).R(savedStarGift.gift.getDocument(), cn.W2(xo6.a0(null, null, 2131750274, meb.s1(savedStarGift.gift), c.title)));
                        R2.s = false;
                        R2.j();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 5:
                cn.g3(new dh6((TLRPC.UserFull) obj, (uw0) this.c, this.b, (TLRPC.User) this.d, (byte) 28));
                return;
            case 6:
                Utilities.i.b(new smb((bnb) this.c, this.b, (List) obj, new ArrayList(), (br8) this.d, (byte) 0));
                return;
            case 7:
                cn.g3(new qxa(this.b, (b1) this.c, (SparseIntArray) obj, (sp7) this.d, (byte) 12));
                return;
            default:
                ((boolean[]) this.c)[this.b] = ((Boolean) obj).booleanValue();
                ((Runnable) this.d).run();
                return;
        }
    }

    public l91(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public l91(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
