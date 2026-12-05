package defpackage;

import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class qp1 implements nd, id9, yz4 {
    public final byte a;
    public final long b;
    public final nt7 c;
    public final Object d;
    public final Object e;
    public final Object f;

    public qp1(Object obj, KeyEvent.Callback callback, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.c = (nt7) obj;
        this.d = callback;
        this.e = obj2;
        this.b = j;
        this.f = obj3;
    }

    @Override
    public final void b(TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        d2b d2bVar = (d2b) this.c;
        zz4 zz4Var = (zz4) this.d;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.e;
        xj xjVar = (xj) this.f;
        d2bVar.getClass();
        if (zz4Var.B1) {
            return;
        }
        d2bVar.b2.setLoading(true);
        zz4Var.A0(true);
        o4b u = o4b.u(d2bVar.a, xjVar);
        long j = this.b;
        u.E(tL_starGiftUnique, j, tL_textWithEntities, z, new vya(d2bVar, zz4Var, xjVar, tL_starGiftUnique, j, tL_textWithEntities, z));
    }

    @Override
    public final boolean e0(View view) {
        return false;
    }

    @Override
    public final void f(final float r18, final float r19, int r20, android.view.View r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qp1.f(float, float, int, android.view.View):void");
    }

    @Override
    public final void n(qd qdVar, int i) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        nt7 nt7Var = this.c;
        switch (b) {
            case 0:
                ((bw1) nt7Var).F9((TLRPC.TL_game) obj3, (e97) obj2, (String) obj, this.b);
                return;
            case 1:
            default:
                x8c x8cVar = (x8c) nt7Var;
                ArrayList arrayList = (ArrayList) obj3;
                HashSet hashSet = (HashSet) obj2;
                sc scVar = (sc) obj;
                int size = arrayList.size();
                int i2 = 0;
                while (true) {
                    long j = this.b;
                    if (i2 < size) {
                        Object obj4 = arrayList.get(i2);
                        i2++;
                        if (j == ((Integer) obj4).intValue()) {
                            x8cVar.k(0L, false);
                        }
                    } else {
                        x8cVar.l0.addAll(hashSet);
                        x8cVar.n();
                        c41.b0(x8cVar.s).U(ag6.J0(hashSet.size(), "TopicsDeleted"), false, new s79(x8cVar, hashSet, arrayList, j, (byte) 17), new q0c(x8cVar, arrayList, scVar)).j();
                        qdVar.dismiss();
                        return;
                    }
                }
            case 2:
                ((d2b) nt7Var).e1(this.b, ((TL_stars.starGiftDepositPayload[]) obj3)[0], ((long[]) obj2)[0], qdVar.g(i, true, true), (t05) obj);
                return;
        }
    }

    public qp1(d2b d2bVar, long j, TL_stars.starGiftDepositPayload[] stargiftdepositpayloadArr, long[] jArr, t05 t05Var) {
        this.a = (byte) 2;
        this.c = d2bVar;
        this.b = j;
        this.d = stargiftdepositpayloadArr;
        this.e = jArr;
        this.f = t05Var;
    }

    public qp1(x8c x8cVar, ArrayList arrayList, long j, HashSet hashSet, sc scVar) {
        this.a = (byte) 4;
        this.c = x8cVar;
        this.d = arrayList;
        this.b = j;
        this.e = hashSet;
        this.f = scVar;
    }

    public qp1(bw1 bw1Var, TLRPC.TL_game tL_game, e97 e97Var, String str, long j) {
        this.a = (byte) 0;
        this.c = bw1Var;
        this.d = tL_game;
        this.e = e97Var;
        this.f = str;
        this.b = j;
    }

    @Override
    public final void H(View view, float f, float f2) {
    }
}
