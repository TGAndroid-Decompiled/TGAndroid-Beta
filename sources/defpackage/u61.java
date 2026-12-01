package defpackage;

import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.List;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class u61 implements vhc {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public u61(int i, c1 c1Var, we7 we7Var) {
        this.a = (byte) 7;
        this.b = i;
        this.c = c1Var;
        this.d = we7Var;
    }

    @Override
    public final void a(Object obj) {
        switch (this.a) {
            case 0:
                float f = this.b;
                ((p) this.c).a(Float.valueOf((bze.a(((Float) obj).floatValue(), 0.0f, 1.0f) * (1.0f / f)) + (((int[]) this.d)[0] / f)), Boolean.FALSE);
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
                ((vhc) this.d).a(Integer.valueOf(i));
                return;
            case 3:
                hq7 hq7Var = (hq7) this.c;
                eq7 eq7Var = (eq7) this.d;
                int i2 = this.b;
                qi7 qi7Var = (qi7) obj;
                if (!hq7Var.h) {
                    eq7Var.z = false;
                    eq7Var.A = true;
                    if (qi7Var != null) {
                        ArrayList arrayList = qi7Var.a;
                        ArrayList arrayList2 = qi7Var.c;
                        ArrayList arrayList3 = qi7Var.b;
                        if (!arrayList3.isEmpty()) {
                            hq7Var.getMessagesController().j4(arrayList3, true);
                        }
                        if (!arrayList2.isEmpty()) {
                            hq7Var.getMessagesController().c4(arrayList2, true);
                        }
                        if (eq7Var.a.isEmpty() && !arrayList.isEmpty()) {
                            int size = arrayList.size();
                            int i3 = 0;
                            while (i3 < size) {
                                Object obj2 = arrayList.get(i3);
                                i3++;
                                hq7Var.g0(eq7Var, (TLRPC.Message) obj2, -1);
                            }
                            eq7Var.F = qi7Var.d;
                            eq7Var.G = qi7Var.e;
                            eq7Var.t = true;
                            dq7 dq7Var = eq7Var.g;
                            if (dq7Var != null) {
                                dq7Var.g3.O(false);
                                eq7Var.g.post(new lp7(hq7Var, i2, (byte) 3));
                            }
                            hq7Var.S0(i2);
                            return;
                        }
                    }
                    if (!eq7Var.t) {
                        hq7Var.Q0(i2, false);
                        return;
                    } else if (eq7Var.C) {
                        hq7Var.S0(i2);
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 4:
                xy8 xy8Var = (xy8) this.c;
                int i4 = this.b;
                ArrayList arrayList4 = (ArrayList) obj;
                e eVar2 = xy8Var.a;
                z1b z1bVar = xy8Var.e;
                z1bVar.a(i4, arrayList4);
                ((ty8) this.d).f(true);
                xy8Var.f(true);
                xy8Var.o();
                TL_stars.TL_starGiftCollection c = z1bVar.c(i4);
                if (c != null) {
                    if (arrayList4.size() > 1) {
                        h31 R = p31.b0(eVar2).R(((TL_stars.SavedStarGift) arrayList4.get(0)).gift.getDocument(), gl.T2(ue6.K("Gift2AddedToCollectionMany", arrayList4.size(), ',', c.title)));
                        R.s = false;
                        R.j();
                        return;
                    } else if (arrayList4.size() == 1) {
                        TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) arrayList4.get(0);
                        h31 R2 = p31.b0(eVar2).R(savedStarGift.gift.getDocument(), gl.T2(ue6.a0(null, null, 2131750346, xza.o1(savedStarGift.gift), c.title)));
                        R2.s = false;
                        R2.j();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 5:
                gl.d3(new a76((TLRPC.UserFull) obj, (ku0) this.c, this.b, (TLRPC.User) this.d, (byte) 27));
                return;
            case 6:
                Utilities.i.c(new va7((m8b) this.c, this.b, (List) obj, new ArrayList(), (pe8) this.d, (byte) 29));
                return;
            case 7:
                gl.d3(new dka(this.b, (c1) this.c, (SparseIntArray) obj, (we7) this.d, (byte) 9));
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
