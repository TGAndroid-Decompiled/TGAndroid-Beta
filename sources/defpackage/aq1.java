package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class aq1 implements vd, we9, i15 {
    public final byte a;
    public final long b;
    public final zu7 c;
    public final Object d;
    public final Object e;
    public final Object f;

    public aq1(kw1 kw1Var, TLRPC.TL_game tL_game, pa7 pa7Var, String str, long j) {
        this.a = (byte) 0;
        this.c = kw1Var;
        this.d = tL_game;
        this.e = pa7Var;
        this.f = str;
        this.b = j;
    }

    @Override
    public final void b(TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        h3b h3bVar = (h3b) this.c;
        j15 j15Var = (j15) this.d;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.e;
        jk jkVar = (jk) this.f;
        h3bVar.getClass();
        if (j15Var.B1) {
            return;
        }
        h3bVar.b2.setLoading(true);
        j15Var.A0(true);
        s5b u = s5b.u(h3bVar.a, jkVar);
        long j = this.b;
        u.E(tL_starGiftUnique, j, tL_textWithEntities, z, new b0b(h3bVar, j15Var, jkVar, tL_starGiftUnique, j, tL_textWithEntities, z));
    }

    @Override
    public final void c(final float r18, final float r19, int r20, android.view.View r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.aq1.c(float, float, int, android.view.View):void");
    }

    @Override
    public final void m(de deVar, int i) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        zu7 zu7Var = this.c;
        switch (b) {
            case 0:
                ((kw1) zu7Var).F9((TLRPC.TL_game) obj3, (pa7) obj2, (String) obj, this.b);
                return;
            case 3:
                ((h3b) zu7Var).e1(this.b, ((TL_stars.starGiftDepositPayload[]) obj3)[0], ((long[]) obj2)[0], deVar.h(i, true, true), (d25) obj);
                return;
            default:
                x9c x9cVar = (x9c) zu7Var;
                ArrayList arrayList = (ArrayList) obj3;
                HashSet hashSet = (HashSet) obj2;
                vc vcVar = (vc) obj;
                int size = arrayList.size();
                int i2 = 0;
                while (true) {
                    long j = this.b;
                    if (i2 < size) {
                        Object obj4 = arrayList.get(i2);
                        i2++;
                        if (j == ((Integer) obj4).intValue()) {
                            x9cVar.k(0L, false);
                        }
                    } else {
                        x9cVar.l0.addAll(hashSet);
                        x9cVar.n();
                        m41.b0(x9cVar.s).U(kh6.J0(hashSet.size(), "TopicsDeleted"), false, new g99(x9cVar, hashSet, arrayList, j, (byte) 17), new rqb(x9cVar, arrayList, vcVar)).j();
                        deVar.dismiss();
                        return;
                    }
                }
        }
    }

    @Override
    public final boolean p0(View view) {
        return false;
    }

    public aq1(zu7 zu7Var, Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.c = zu7Var;
        this.d = obj;
        this.e = obj2;
        this.b = j;
        this.f = obj3;
    }

    public aq1(h3b h3bVar, long j, TL_stars.starGiftDepositPayload[] stargiftdepositpayloadArr, long[] jArr, d25 d25Var) {
        this.a = (byte) 3;
        this.c = h3bVar;
        this.b = j;
        this.d = stargiftdepositpayloadArr;
        this.e = jArr;
        this.f = d25Var;
    }

    public aq1(x9c x9cVar, ArrayList arrayList, long j, HashSet hashSet, vc vcVar) {
        this.a = (byte) 5;
        this.c = x9cVar;
        this.d = arrayList;
        this.b = j;
        this.e = hashSet;
        this.f = vcVar;
    }

    @Override
    public final void Q(View view, float f, float f2) {
    }
}
