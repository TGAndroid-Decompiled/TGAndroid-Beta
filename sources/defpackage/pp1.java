package defpackage;

import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class pp1 implements md, bc9, pz4 {
    public final byte a;
    public final long b;
    public final as7 c;
    public final Object d;
    public final Object e;
    public final Object f;

    public pp1(Object obj, KeyEvent.Callback callback, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.c = (as7) obj;
        this.d = callback;
        this.e = obj2;
        this.b = j;
        this.f = obj3;
    }

    @Override
    public final void b(TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        q0b q0bVar = (q0b) this.c;
        qz4 qz4Var = (qz4) this.d;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.e;
        wj wjVar = (wj) this.f;
        q0bVar.getClass();
        if (qz4Var.B1) {
            return;
        }
        q0bVar.b2.setLoading(true);
        qz4Var.A0(true);
        c3b u = c3b.u(q0bVar.a, wjVar);
        long j = this.b;
        u.E(tL_starGiftUnique, j, tL_textWithEntities, z, new hxa(q0bVar, qz4Var, wjVar, tL_starGiftUnique, j, tL_textWithEntities, z));
    }

    @Override
    public final boolean f0(View view) {
        return false;
    }

    @Override
    public final void h(final float r18, final float r19, int r20, android.view.View r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pp1.h(float, float, int, android.view.View):void");
    }

    @Override
    public final void n(pd pdVar, int i) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        as7 as7Var = this.c;
        switch (b) {
            case 0:
                ((bw1) as7Var).F9((TLRPC.TL_game) obj3, (t87) obj2, (String) obj, this.b);
                return;
            case 1:
            default:
                j7c j7cVar = (j7c) as7Var;
                ArrayList arrayList = (ArrayList) obj3;
                HashSet hashSet = (HashSet) obj2;
                rc rcVar = (rc) obj;
                int size = arrayList.size();
                int i2 = 0;
                while (true) {
                    long j = this.b;
                    if (i2 < size) {
                        Object obj4 = arrayList.get(i2);
                        i2++;
                        if (j == ((Integer) obj4).intValue()) {
                            j7cVar.k(0L, false);
                        }
                    } else {
                        j7cVar.l0.addAll(hashSet);
                        j7cVar.n();
                        b41.b0(j7cVar.s).U(pf6.J0(hashSet.size(), "TopicsDeleted"), false, new j69(j7cVar, hashSet, arrayList, j, (byte) 17), new ieb(j7cVar, arrayList, rcVar)).j();
                        pdVar.dismiss();
                        return;
                    }
                }
            case 2:
                ((q0b) as7Var).e1(this.b, ((TL_stars.starGiftDepositPayload[]) obj3)[0], ((long[]) obj2)[0], pdVar.g(i, true, true), (k05) obj);
                return;
        }
    }

    public pp1(q0b q0bVar, long j, TL_stars.starGiftDepositPayload[] stargiftdepositpayloadArr, long[] jArr, k05 k05Var) {
        this.a = (byte) 2;
        this.c = q0bVar;
        this.b = j;
        this.d = stargiftdepositpayloadArr;
        this.e = jArr;
        this.f = k05Var;
    }

    public pp1(j7c j7cVar, ArrayList arrayList, long j, HashSet hashSet, rc rcVar) {
        this.a = (byte) 4;
        this.c = j7cVar;
        this.d = arrayList;
        this.b = j;
        this.e = hashSet;
        this.f = rcVar;
    }

    public pp1(bw1 bw1Var, TLRPC.TL_game tL_game, t87 t87Var, String str, long j) {
        this.a = (byte) 0;
        this.c = bw1Var;
        this.d = tL_game;
        this.e = t87Var;
        this.f = str;
        this.b = j;
    }

    @Override
    public final void J(View view, float f, float f2) {
    }
}
