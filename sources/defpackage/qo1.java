package defpackage;

import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class qo1 implements fd, ga9, yx4 {
    public final byte a;
    public final long b;
    public final hq7 c;
    public final Object d;
    public final Object e;
    public final Object f;

    public qo1(Object obj, KeyEvent.Callback callback, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.c = (hq7) obj;
        this.d = callback;
        this.e = obj2;
        this.b = j;
        this.f = obj3;
    }

    @Override
    public final void b(TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        sya syaVar = (sya) this.c;
        zx4 zx4Var = (zx4) this.d;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.e;
        pj pjVar = (pj) this.f;
        syaVar.getClass();
        if (zx4Var.F1) {
            return;
        }
        syaVar.f2.setLoading(true);
        zx4Var.G0(true);
        e1b u = e1b.u(syaVar.a, pjVar);
        long j = this.b;
        u.E(tL_starGiftUnique, j, tL_textWithEntities, z, new jva(syaVar, zx4Var, pjVar, tL_starGiftUnique, j, tL_textWithEntities, z));
    }

    @Override
    public final void h(final float r18, final float r19, int r20, android.view.View r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qo1.h(float, float, int, android.view.View):void");
    }

    @Override
    public final boolean r(View view) {
        return false;
    }

    @Override
    public final void u(id idVar, int i) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        hq7 hq7Var = this.c;
        switch (b) {
            case 0:
                ((cv1) hq7Var).E9((TLRPC.TL_game) obj3, (a77) obj2, (String) obj, this.b);
                return;
            case 1:
            default:
                j5c j5cVar = (j5c) hq7Var;
                ArrayList arrayList = (ArrayList) obj3;
                HashSet hashSet = (HashSet) obj2;
                kc kcVar = (kc) obj;
                int size = arrayList.size();
                int i2 = 0;
                while (true) {
                    long j = this.b;
                    if (i2 < size) {
                        Object obj4 = arrayList.get(i2);
                        i2++;
                        if (j == ((Integer) obj4).intValue()) {
                            j5cVar.k(0L, false);
                        }
                    } else {
                        j5cVar.l0.addAll(hashSet);
                        j5cVar.n();
                        e31.b0(j5cVar.s).U(xd6.J0(hashSet.size(), "TopicsDeleted"), false, new n49(j5cVar, hashSet, arrayList, j, (byte) 17), new pcb(j5cVar, arrayList, kcVar)).j();
                        idVar.dismiss();
                        return;
                    }
                }
            case 2:
                ((sya) hq7Var).k1(this.b, ((TL_stars.starGiftDepositPayload[]) obj3)[0], ((long[]) obj2)[0], idVar.g(i, true, true), (ty4) obj);
                return;
        }
    }

    public qo1(sya syaVar, long j, TL_stars.starGiftDepositPayload[] stargiftdepositpayloadArr, long[] jArr, ty4 ty4Var) {
        this.a = (byte) 2;
        this.c = syaVar;
        this.b = j;
        this.d = stargiftdepositpayloadArr;
        this.e = jArr;
        this.f = ty4Var;
    }

    public qo1(j5c j5cVar, ArrayList arrayList, long j, HashSet hashSet, kc kcVar) {
        this.a = (byte) 4;
        this.c = j5cVar;
        this.d = arrayList;
        this.b = j;
        this.e = hashSet;
        this.f = kcVar;
    }

    public qo1(cv1 cv1Var, TLRPC.TL_game tL_game, a77 a77Var, String str, long j) {
        this.a = (byte) 0;
        this.c = cv1Var;
        this.d = tL_game;
        this.e = a77Var;
        this.f = str;
        this.b = j;
    }

    @Override
    public final void m(View view, float f, float f2) {
    }
}
