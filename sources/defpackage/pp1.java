package defpackage;

import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class pp1 implements md, ac9, oz4 {
    public final byte a;
    public final long b;
    public final zr7 c;
    public final Object d;
    public final Object e;
    public final Object f;

    public pp1(Object obj, KeyEvent.Callback callback, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.c = (zr7) obj;
        this.d = callback;
        this.e = obj2;
        this.b = j;
        this.f = obj3;
    }

    @Override
    public final void b(TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        p0b p0bVar = (p0b) this.c;
        pz4 pz4Var = (pz4) this.d;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.e;
        wj wjVar = (wj) this.f;
        p0bVar.getClass();
        if (pz4Var.B1) {
            return;
        }
        p0bVar.b2.setLoading(true);
        pz4Var.A0(true);
        b3b u = b3b.u(p0bVar.a, wjVar);
        long j = this.b;
        u.E(tL_starGiftUnique, j, tL_textWithEntities, z, new gxa(p0bVar, pz4Var, wjVar, tL_starGiftUnique, j, tL_textWithEntities, z));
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
        zr7 zr7Var = this.c;
        switch (b) {
            case 0:
                ((bw1) zr7Var).F9((TLRPC.TL_game) obj3, (s87) obj2, (String) obj, this.b);
                return;
            case 1:
            default:
                i7c i7cVar = (i7c) zr7Var;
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
                            i7cVar.k(0L, false);
                        }
                    } else {
                        i7cVar.l0.addAll(hashSet);
                        i7cVar.n();
                        b41.b0(i7cVar.s).U(of6.J0(hashSet.size(), "TopicsDeleted"), false, new i69(i7cVar, hashSet, arrayList, j, (byte) 17), new heb(i7cVar, arrayList, rcVar)).j();
                        pdVar.dismiss();
                        return;
                    }
                }
            case 2:
                ((p0b) zr7Var).e1(this.b, ((TL_stars.starGiftDepositPayload[]) obj3)[0], ((long[]) obj2)[0], pdVar.g(i, true, true), (j05) obj);
                return;
        }
    }

    public pp1(p0b p0bVar, long j, TL_stars.starGiftDepositPayload[] stargiftdepositpayloadArr, long[] jArr, j05 j05Var) {
        this.a = (byte) 2;
        this.c = p0bVar;
        this.b = j;
        this.d = stargiftdepositpayloadArr;
        this.e = jArr;
        this.f = j05Var;
    }

    public pp1(i7c i7cVar, ArrayList arrayList, long j, HashSet hashSet, rc rcVar) {
        this.a = (byte) 4;
        this.c = i7cVar;
        this.d = arrayList;
        this.b = j;
        this.e = hashSet;
        this.f = rcVar;
    }

    public pp1(bw1 bw1Var, TLRPC.TL_game tL_game, s87 s87Var, String str, long j) {
        this.a = (byte) 0;
        this.c = bw1Var;
        this.d = tL_game;
        this.e = s87Var;
        this.f = str;
        this.b = j;
    }

    @Override
    public final void J(View view, float f, float f2) {
    }
}
