package defpackage;

import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class op1 implements fe, j99, zx4 {
    public final byte a;
    public final long b;
    public final kp7 c;
    public final Object d;
    public final Object e;
    public final Object f;

    public op1(Object obj, KeyEvent.Callback callback, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.c = (kp7) obj;
        this.d = callback;
        this.e = obj2;
        this.b = j;
        this.f = obj3;
    }

    @Override
    public final void b(TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        sxa sxaVar = (sxa) this.c;
        ay4 ay4Var = (ay4) this.d;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.e;
        pk pkVar = (pk) this.f;
        sxaVar.getClass();
        if (ay4Var.F1) {
            return;
        }
        sxaVar.f2.setLoading(true);
        ay4Var.G0(true);
        e0b u = e0b.u(sxaVar.a, pkVar);
        long j = this.b;
        u.E(tL_starGiftUnique, j, tL_textWithEntities, z, new kua(sxaVar, ay4Var, pkVar, tL_starGiftUnique, j, tL_textWithEntities, z));
    }

    @Override
    public final void h(final float r18, final float r19, int r20, android.view.View r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.op1.h(float, float, int, android.view.View):void");
    }

    @Override
    public final boolean u(View view) {
        return false;
    }

    @Override
    public final void v(ie ieVar, int i) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        kp7 kp7Var = this.c;
        switch (b) {
            case 0:
                ((zv1) kp7Var).G9((TLRPC.TL_game) obj3, (s67) obj2, (String) obj, this.b);
                return;
            case 1:
            default:
                m4c m4cVar = (m4c) kp7Var;
                ArrayList arrayList = (ArrayList) obj3;
                HashSet hashSet = (HashSet) obj2;
                kd kdVar = (kd) obj;
                int size = arrayList.size();
                int i2 = 0;
                while (true) {
                    long j = this.b;
                    if (i2 < size) {
                        Object obj4 = arrayList.get(i2);
                        i2++;
                        if (j == ((Integer) obj4).intValue()) {
                            m4cVar.k(0L, false);
                        }
                    } else {
                        m4cVar.l0.addAll(hashSet);
                        m4cVar.n();
                        d41.b0(m4cVar.s).U(nd6.J0(hashSet.size(), "TopicsDeleted"), false, new o39(m4cVar, hashSet, arrayList, j, (byte) 17), new wbb(m4cVar, arrayList, kdVar)).j();
                        ieVar.dismiss();
                        return;
                    }
                }
            case 2:
                ((sxa) kp7Var).k1(this.b, ((TL_stars.starGiftDepositPayload[]) obj3)[0], ((long[]) obj2)[0], ieVar.g(i, true, true), (uy4) obj);
                return;
        }
    }

    public op1(sxa sxaVar, long j, TL_stars.starGiftDepositPayload[] stargiftdepositpayloadArr, long[] jArr, uy4 uy4Var) {
        this.a = (byte) 2;
        this.c = sxaVar;
        this.b = j;
        this.d = stargiftdepositpayloadArr;
        this.e = jArr;
        this.f = uy4Var;
    }

    public op1(m4c m4cVar, ArrayList arrayList, long j, HashSet hashSet, kd kdVar) {
        this.a = (byte) 4;
        this.c = m4cVar;
        this.d = arrayList;
        this.b = j;
        this.e = hashSet;
        this.f = kdVar;
    }

    public op1(zv1 zv1Var, TLRPC.TL_game tL_game, s67 s67Var, String str, long j) {
        this.a = (byte) 0;
        this.c = zv1Var;
        this.d = tL_game;
        this.e = s67Var;
        this.f = str;
        this.b = j;
    }

    @Override
    public final void r(View view, float f, float f2) {
    }
}
