package defpackage;

import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.List;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class g71 implements qic {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public g71(int i, c1 c1Var, qf7 qf7Var) {
        this.a = (byte) 7;
        this.b = i;
        this.c = c1Var;
        this.d = qf7Var;
    }

    @Override
    public final void a(Object obj) {
        switch (this.a) {
            case 0:
                float f = this.b;
                ((p) this.c).a(Float.valueOf((zze.a(((Float) obj).floatValue(), 0.0f, 1.0f) * (1.0f / f)) + (((int[]) this.d)[0] / f)), Boolean.FALSE);
                return;
            case 1:
                e eVar = (e) this.c;
                TLRPC.Chat chat = (TLRPC.Chat) this.d;
                TLRPC.Chat chat2 = (TLRPC.Chat) obj;
                eVar.showDialog(new zo2(eVar.getContext(), chat, -chat2.id, new pq2(eVar, this.b, chat2, chat, (byte) 0)));
                return;
            case 2:
                iq4 iq4Var = (iq4) this.c;
                int i = this.b;
                iq4Var.r2 = ((Boolean) obj).booleanValue();
                iq4Var.dismiss();
                ((qic) this.d).a(Integer.valueOf(i));
                return;
            case 3:
                xq7 xq7Var = (xq7) this.c;
                uq7 uq7Var = (uq7) this.d;
                int i2 = this.b;
                kj7 kj7Var = (kj7) obj;
                if (!xq7Var.h) {
                    uq7Var.z = false;
                    uq7Var.A = true;
                    if (kj7Var != null) {
                        ArrayList arrayList = kj7Var.a;
                        ArrayList arrayList2 = kj7Var.c;
                        ArrayList arrayList3 = kj7Var.b;
                        if (!arrayList3.isEmpty()) {
                            xq7Var.getMessagesController().i4(arrayList3, true);
                        }
                        if (!arrayList2.isEmpty()) {
                            xq7Var.getMessagesController().b4(arrayList2, true);
                        }
                        if (uq7Var.a.isEmpty() && !arrayList.isEmpty()) {
                            int size = arrayList.size();
                            int i3 = 0;
                            while (i3 < size) {
                                Object obj2 = arrayList.get(i3);
                                i3++;
                                xq7Var.g0(uq7Var, (TLRPC.Message) obj2, -1);
                            }
                            uq7Var.F = kj7Var.d;
                            uq7Var.G = kj7Var.e;
                            uq7Var.t = true;
                            tq7 tq7Var = uq7Var.g;
                            if (tq7Var != null) {
                                tq7Var.g3.O(false);
                                uq7Var.g.post(new bq7(xq7Var, i2, (byte) 3));
                            }
                            xq7Var.U0(i2);
                            return;
                        }
                    }
                    if (!uq7Var.t) {
                        xq7Var.S0(i2, false);
                        return;
                    } else if (uq7Var.C) {
                        xq7Var.U0(i2);
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 4:
                oz8 oz8Var = (oz8) this.c;
                int i4 = this.b;
                ArrayList arrayList4 = (ArrayList) obj;
                e eVar2 = oz8Var.a;
                s2b s2bVar = oz8Var.e;
                s2bVar.a(i4, arrayList4);
                ((kz8) this.d).f(true);
                oz8Var.f(true);
                oz8Var.o();
                TL_stars.TL_starGiftCollection c = s2bVar.c(i4);
                if (c != null) {
                    if (arrayList4.size() > 1) {
                        t31 R = b41.b0(eVar2).R(((TL_stars.SavedStarGift) arrayList4.get(0)).gift.getDocument(), ol.T2(pf6.K("Gift2AddedToCollectionMany", arrayList4.size(), ',', c.title)));
                        R.s = false;
                        R.j();
                        return;
                    } else if (arrayList4.size() == 1) {
                        TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) arrayList4.get(0);
                        t31 R2 = b41.b0(eVar2).R(savedStarGift.gift.getDocument(), ol.T2(pf6.a0(null, null, 2131750346, q0b.o1(savedStarGift.gift), c.title)));
                        R2.s = false;
                        R2.j();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 5:
                ol.d3(new v76((TLRPC.UserFull) obj, (wu0) this.c, this.b, (TLRPC.User) this.d, (byte) 27));
                return;
            case 6:
                Utilities.i.c(new ob7((f9b) this.c, this.b, (List) obj, new ArrayList(), (ff8) this.d, (byte) 29));
                return;
            case 7:
                ol.d3(new tka(this.b, (c1) this.c, (SparseIntArray) obj, (qf7) this.d, (byte) 9));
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
