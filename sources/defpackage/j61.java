package defpackage;

import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.List;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class j61 implements ngc {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public j61(int i, c1 c1Var, vd7 vd7Var) {
        this.a = (byte) 6;
        this.b = i;
        this.c = c1Var;
        this.d = vd7Var;
    }

    @Override
    public final void a(Object obj) {
        switch (this.a) {
            case 0:
                float f = this.b;
                ((p) this.c).a(Float.valueOf((xxe.a(((Float) obj).floatValue(), 0.0f, 1.0f) * (1.0f / f)) + (((int[]) this.d)[0] / f)), Boolean.FALSE);
                return;
            case 1:
                e eVar = (e) this.c;
                TLRPC.Chat chat = (TLRPC.Chat) this.d;
                TLRPC.Chat chat2 = (TLRPC.Chat) obj;
                eVar.showDialog(new un2(eVar.getContext(), chat, -chat2.id, new jp2(eVar, this.b, chat2, chat, (byte) 0)));
                return;
            case 2:
                so4 so4Var = (so4) this.c;
                int i = this.b;
                so4Var.v2 = ((Boolean) obj).booleanValue();
                so4Var.dismiss();
                ((ngc) this.d).a(Integer.valueOf(i));
                return;
            case 3:
                tx8 tx8Var = (tx8) this.c;
                int i2 = this.b;
                ArrayList arrayList = (ArrayList) obj;
                e eVar2 = tx8Var.a;
                t0b t0bVar = tx8Var.e;
                t0bVar.a(i2, arrayList);
                ((px8) this.d).f(true);
                tx8Var.f(true);
                tx8Var.o();
                TL_stars.TL_starGiftCollection c = t0bVar.c(i2);
                if (c != null) {
                    if (arrayList.size() > 1) {
                        w21 R = e31.b0(eVar2).R(((TL_stars.SavedStarGift) arrayList.get(0)).gift.getDocument(), hl.T2(xd6.K("Gift2AddedToCollectionMany", arrayList.size(), ',', c.title)));
                        R.s = false;
                        R.j();
                        return;
                    } else if (arrayList.size() == 1) {
                        TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) arrayList.get(0);
                        w21 R2 = e31.b0(eVar2).R(savedStarGift.gift.getDocument(), hl.T2(xd6.a0(null, null, 2131750346, sya.u1(savedStarGift.gift), c.title)));
                        R2.s = false;
                        R2.j();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 4:
                hl.d3(new d66((TLRPC.UserFull) obj, (yt0) this.c, this.b, (TLRPC.User) this.d, (byte) 26));
                return;
            case 5:
                Utilities.i.c(new u97((g7b) this.c, this.b, (List) obj, new ArrayList(), (ld8) this.d, (byte) 28));
                return;
            case 6:
                hl.d3(new lja(this.b, (c1) this.c, (SparseIntArray) obj, (vd7) this.d, (byte) 8));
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
