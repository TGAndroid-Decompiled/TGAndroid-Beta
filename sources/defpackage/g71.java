package defpackage;

import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.List;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class g71 implements pic {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public g71(int i, c1 c1Var, pf7 pf7Var) {
        this.a = (byte) 7;
        this.b = i;
        this.c = c1Var;
        this.d = pf7Var;
    }

    @Override
    public final void a(Object obj) {
        switch (this.a) {
            case 0:
                float f = this.b;
                ((p) this.c).a(Float.valueOf((yze.a(((Float) obj).floatValue(), 0.0f, 1.0f) * (1.0f / f)) + (((int[]) this.d)[0] / f)), Boolean.FALSE);
                return;
            case 1:
                e eVar = (e) this.c;
                TLRPC.Chat chat = (TLRPC.Chat) this.d;
                TLRPC.Chat chat2 = (TLRPC.Chat) obj;
                eVar.showDialog(new zo2(eVar.getContext(), chat, -chat2.id, new pq2(eVar, this.b, chat2, chat, (byte) 0)));
                return;
            case 2:
                hq4 hq4Var = (hq4) this.c;
                int i = this.b;
                hq4Var.r2 = ((Boolean) obj).booleanValue();
                hq4Var.dismiss();
                ((pic) this.d).a(Integer.valueOf(i));
                return;
            case 3:
                wq7 wq7Var = (wq7) this.c;
                tq7 tq7Var = (tq7) this.d;
                int i2 = this.b;
                jj7 jj7Var = (jj7) obj;
                if (!wq7Var.h) {
                    tq7Var.z = false;
                    tq7Var.A = true;
                    if (jj7Var != null) {
                        ArrayList arrayList = jj7Var.a;
                        ArrayList arrayList2 = jj7Var.c;
                        ArrayList arrayList3 = jj7Var.b;
                        if (!arrayList3.isEmpty()) {
                            wq7Var.getMessagesController().i4(arrayList3, true);
                        }
                        if (!arrayList2.isEmpty()) {
                            wq7Var.getMessagesController().b4(arrayList2, true);
                        }
                        if (tq7Var.a.isEmpty() && !arrayList.isEmpty()) {
                            int size = arrayList.size();
                            int i3 = 0;
                            while (i3 < size) {
                                Object obj2 = arrayList.get(i3);
                                i3++;
                                wq7Var.g0(tq7Var, (TLRPC.Message) obj2, -1);
                            }
                            tq7Var.F = jj7Var.d;
                            tq7Var.G = jj7Var.e;
                            tq7Var.t = true;
                            sq7 sq7Var = tq7Var.g;
                            if (sq7Var != null) {
                                sq7Var.g3.O(false);
                                tq7Var.g.post(new aq7(wq7Var, i2, (byte) 3));
                            }
                            wq7Var.U0(i2);
                            return;
                        }
                    }
                    if (!tq7Var.t) {
                        wq7Var.S0(i2, false);
                        return;
                    } else if (tq7Var.C) {
                        wq7Var.U0(i2);
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 4:
                nz8 nz8Var = (nz8) this.c;
                int i4 = this.b;
                ArrayList arrayList4 = (ArrayList) obj;
                e eVar2 = nz8Var.a;
                r2b r2bVar = nz8Var.e;
                r2bVar.a(i4, arrayList4);
                ((jz8) this.d).f(true);
                nz8Var.f(true);
                nz8Var.o();
                TL_stars.TL_starGiftCollection c = r2bVar.c(i4);
                if (c != null) {
                    if (arrayList4.size() > 1) {
                        t31 R = b41.b0(eVar2).R(((TL_stars.SavedStarGift) arrayList4.get(0)).gift.getDocument(), ol.T2(of6.K("Gift2AddedToCollectionMany", arrayList4.size(), ',', c.title)));
                        R.s = false;
                        R.j();
                        return;
                    } else if (arrayList4.size() == 1) {
                        TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) arrayList4.get(0);
                        t31 R2 = b41.b0(eVar2).R(savedStarGift.gift.getDocument(), ol.T2(of6.a0(null, null, 2131750346, p0b.o1(savedStarGift.gift), c.title)));
                        R2.s = false;
                        R2.j();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 5:
                ol.d3(new u76((TLRPC.UserFull) obj, (wu0) this.c, this.b, (TLRPC.User) this.d, (byte) 27));
                return;
            case 6:
                Utilities.i.c(new nb7((e9b) this.c, this.b, (List) obj, new ArrayList(), (ef8) this.d, (byte) 29));
                return;
            case 7:
                ol.d3(new ska(this.b, (c1) this.c, (SparseIntArray) obj, (pf7) this.d, (byte) 9));
                return;
            default:
                ((boolean[]) this.c)[this.b] = ((Boolean) obj).booleanValue();
                ((Runnable) this.d).run();
                return;
        }
    }

    public g71(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public g71(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
