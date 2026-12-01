package defpackage;

import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.List;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class u61 implements phc {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public u61(int i, c1 c1Var, we7 we7Var) {
        this.a = (byte) 6;
        this.b = i;
        this.c = c1Var;
        this.d = we7Var;
    }

    @Override
    public final void a(Object obj) {
        switch (this.a) {
            case 0:
                float f = this.b;
                ((p) this.c).a(Float.valueOf((xye.a(((Float) obj).floatValue(), 0.0f, 1.0f) * (1.0f / f)) + (((int[]) this.d)[0] / f)), Boolean.FALSE);
                return;
            case 1:
                e eVar = (e) this.c;
                TLRPC.Chat chat = (TLRPC.Chat) this.d;
                TLRPC.Chat chat2 = (TLRPC.Chat) obj;
                eVar.showDialog(new mo2(eVar.getContext(), chat, -chat2.id, new cq2(eVar, this.b, chat2, chat, (byte) 0)));
                return;
            case 2:
                op4 op4Var = (op4) this.c;
                int i = this.b;
                op4Var.r2 = ((Boolean) obj).booleanValue();
                op4Var.dismiss();
                ((phc) this.d).a(Integer.valueOf(i));
                return;
            case 3:
                ty8 ty8Var = (ty8) this.c;
                int i2 = this.b;
                ArrayList arrayList = (ArrayList) obj;
                e eVar2 = ty8Var.a;
                u1b u1bVar = ty8Var.e;
                u1bVar.a(i2, arrayList);
                ((py8) this.d).f(true);
                ty8Var.f(true);
                ty8Var.o();
                TL_stars.TL_starGiftCollection c = u1bVar.c(i2);
                if (c != null) {
                    if (arrayList.size() > 1) {
                        h31 R = p31.b0(eVar2).R(((TL_stars.SavedStarGift) arrayList.get(0)).gift.getDocument(), gl.T2(ue6.K("Gift2AddedToCollectionMany", arrayList.size(), ',', c.title)));
                        R.s = false;
                        R.j();
                        return;
                    } else if (arrayList.size() == 1) {
                        TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) arrayList.get(0);
                        h31 R2 = p31.b0(eVar2).R(savedStarGift.gift.getDocument(), gl.T2(ue6.a0(null, null, 2131750346, tza.o1(savedStarGift.gift), c.title)));
                        R2.s = false;
                        R2.j();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 4:
                gl.d3(new a76((TLRPC.UserFull) obj, (ku0) this.c, this.b, (TLRPC.User) this.d, (byte) 26));
                return;
            case 5:
                Utilities.i.c(new va7((i8b) this.c, this.b, (List) obj, new ArrayList(), (le8) this.d, (byte) 28));
                return;
            case 6:
                gl.d3(new nka(this.b, (c1) this.c, (SparseIntArray) obj, (we7) this.d, (byte) 8));
                return;
            default:
                ((boolean[]) this.c)[this.b] = ((Boolean) obj).booleanValue();
                ((Runnable) this.d).run();
                return;
        }
    }

    public u61(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public u61(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
