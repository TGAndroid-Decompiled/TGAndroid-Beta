package defpackage;

import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.List;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class l81 implements yvc {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public l81(int i, b1 b1Var, ho7 ho7Var) {
        this.a = (byte) 6;
        this.b = i;
        this.c = b1Var;
        this.d = ho7Var;
    }

    @Override
    public final void a(Object obj) {
        switch (this.a) {
            case 0:
                float f = this.b;
                ((o) this.c).a(Float.valueOf((dff.a(((Float) obj).floatValue(), 0.0f, 1.0f) * (1.0f / f)) + (((int[]) this.d)[0] / f)), Boolean.FALSE);
                return;
            case 1:
                e eVar = (e) this.c;
                TLRPC.Chat chat = (TLRPC.Chat) this.d;
                TLRPC.Chat chat2 = (TLRPC.Chat) obj;
                eVar.showDialog(new zq2(eVar.getContext(), chat, -chat2.id, new ps2(eVar, this.b, chat2, chat, (byte) 0)));
                return;
            case 2:
                jv4 jv4Var = (jv4) this.c;
                int i = this.b;
                jv4Var.u2 = ((Boolean) obj).booleanValue();
                jv4Var.dismiss();
                ((yvc) this.d).a(Integer.valueOf(i));
                return;
            case 3:
                ea9 ea9Var = (ea9) this.c;
                int i2 = this.b;
                ArrayList arrayList = (ArrayList) obj;
                e eVar2 = ea9Var.a;
                qeb qebVar = ea9Var.e;
                qebVar.a(i2, arrayList);
                ((aa9) this.d).g(true);
                ea9Var.f(true);
                ea9Var.r();
                TL_stars.TL_starGiftCollection c = qebVar.c(i2);
                if (c != null) {
                    if (arrayList.size() > 1) {
                        w41 R = d51.b0(eVar2).R(((TL_stars.SavedStarGift) arrayList.get(0)).gift.getDocument(), cm.V2(on6.K("Gift2AddedToCollectionMany", arrayList.size(), ',', c.title)));
                        R.s = false;
                        R.j();
                        return;
                    } else if (arrayList.size() == 1) {
                        TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) arrayList.get(0);
                        w41 R2 = d51.b0(eVar2).R(savedStarGift.gift.getDocument(), cm.V2(on6.a0(null, null, 2131750320, pcb.q1(savedStarGift.gift), c.title)));
                        R2.s = false;
                        R2.j();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 4:
                cm.f3(new qta((TLRPC.UserFull) obj, (vv0) this.c, this.b, (TLRPC.User) this.d, (byte) 0));
                return;
            case 5:
                Utilities.i.b(new tj7((dlb) this.c, this.b, (List) obj, new ArrayList(), (np8) this.d, (byte) 29));
                return;
            case 6:
                cm.f3(new qta(this.b, (b1) this.c, (SparseIntArray) obj, (ho7) this.d, (byte) 13));
                return;
            default:
                ((boolean[]) this.c)[this.b] = ((Boolean) obj).booleanValue();
                ((Runnable) this.d).run();
                return;
        }
    }

    public l81(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public l81(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
