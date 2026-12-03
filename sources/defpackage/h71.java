package defpackage;

import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.List;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class h71 implements qic {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public h71(int i, c1 c1Var, rf7 rf7Var) {
        this.a = (byte) 7;
        this.b = i;
        this.c = c1Var;
        this.d = rf7Var;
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
                eVar.showDialog(new ap2(eVar.getContext(), chat, -chat2.id, new qq2(eVar, this.b, chat2, chat, (byte) 0)));
                return;
            case 2:
                jq4 jq4Var = (jq4) this.c;
                int i = this.b;
                jq4Var.r2 = ((Boolean) obj).booleanValue();
                jq4Var.dismiss();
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
                            xq7Var.getMessagesController().k4(arrayList3, true);
                        }
                        if (!arrayList2.isEmpty()) {
                            xq7Var.getMessagesController().d4(arrayList2, true);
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
                pz8 pz8Var = (pz8) this.c;
                int i4 = this.b;
                ArrayList arrayList4 = (ArrayList) obj;
                e eVar2 = pz8Var.a;
                s2b s2bVar = pz8Var.e;
                s2bVar.a(i4, arrayList4);
                ((lz8) this.d).g(true);
                pz8Var.f(true);
                pz8Var.q();
                TL_stars.TL_starGiftCollection c = s2bVar.c(i4);
                if (c != null) {
                    if (arrayList4.size() > 1) {
                        u31 R = c41.b0(eVar2).R(((TL_stars.SavedStarGift) arrayList4.get(0)).gift.getDocument(), pl.U2(qf6.K("Gift2AddedToCollectionMany", arrayList4.size(), ',', c.title)));
                        R.s = false;
                        R.j();
                        return;
                    } else if (arrayList4.size() == 1) {
                        TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) arrayList4.get(0);
                        u31 R2 = c41.b0(eVar2).R(savedStarGift.gift.getDocument(), pl.U2(qf6.a0(null, null, 2131750346, q0b.o1(savedStarGift.gift), c.title)));
                        R2.s = false;
                        R2.j();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 5:
                pl.e3(new w76((TLRPC.UserFull) obj, (xu0) this.c, this.b, (TLRPC.User) this.d, (byte) 27));
                return;
            case 6:
                Utilities.i.b(new ob7((f9b) this.c, this.b, (List) obj, new ArrayList(), (ff8) this.d, (byte) 29));
                return;
            case 7:
                pl.e3(new tka(this.b, (c1) this.c, (SparseIntArray) obj, (rf7) this.d, (byte) 9));
                return;
            default:
                ((boolean[]) this.c)[this.b] = ((Boolean) obj).booleanValue();
                ((Runnable) this.d).run();
                return;
        }
    }

    public h71(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public h71(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
