package defpackage;

import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class qo1 implements ed, a99, dx4 {
    public final byte a;
    public final long b;
    public final ap7 c;
    public final Object d;
    public final Object e;
    public final Object f;

    public qo1(Object obj, KeyEvent.Callback callback, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.c = (ap7) obj;
        this.d = callback;
        this.e = obj2;
        this.b = j;
        this.f = obj3;
    }

    @Override
    public final boolean C(View view) {
        return false;
    }

    @Override
    public final void b(TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        kxa kxaVar = (kxa) this.c;
        ex4 ex4Var = (ex4) this.d;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.e;
        oj ojVar = (oj) this.f;
        kxaVar.getClass();
        if (ex4Var.F1) {
            return;
        }
        kxaVar.f2.setLoading(true);
        ex4Var.G0(true);
        wza u = wza.u(kxaVar.a, ojVar);
        long j = this.b;
        u.E(tL_starGiftUnique, j, tL_textWithEntities, z, new bua(kxaVar, ex4Var, ojVar, tL_starGiftUnique, j, tL_textWithEntities, z));
    }

    @Override
    public final void d(final float r18, final float r19, int r20, android.view.View r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qo1.d(float, float, int, android.view.View):void");
    }

    @Override
    public final void w(hd hdVar, int i) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        ap7 ap7Var = this.c;
        switch (b) {
            case 0:
                ((cv1) ap7Var).F9((TLRPC.TL_game) obj3, (y57) obj2, (String) obj, this.b);
                return;
            case 1:
            default:
                c4c c4cVar = (c4c) ap7Var;
                ArrayList arrayList = (ArrayList) obj3;
                HashSet hashSet = (HashSet) obj2;
                jc jcVar = (jc) obj;
                int size = arrayList.size();
                int i2 = 0;
                while (true) {
                    long j = this.b;
                    if (i2 < size) {
                        Object obj4 = arrayList.get(i2);
                        i2++;
                        if (j == ((Integer) obj4).intValue()) {
                            c4cVar.k(0L, false);
                        }
                    } else {
                        c4cVar.l0.addAll(hashSet);
                        c4cVar.n();
                        e31.b0(c4cVar.s).U(sc6.J0(hashSet.size(), "TopicsDeleted"), false, new h39(c4cVar, hashSet, arrayList, j, (byte) 17), new pbb(c4cVar, arrayList, jcVar)).j();
                        hdVar.dismiss();
                        return;
                    }
                }
            case 2:
                ((kxa) ap7Var).k1(this.b, ((TL_stars.starGiftDepositPayload[]) obj3)[0], ((long[]) obj2)[0], hdVar.g(i, true, true), (yx4) obj);
                return;
        }
    }

    public qo1(kxa kxaVar, long j, TL_stars.starGiftDepositPayload[] stargiftdepositpayloadArr, long[] jArr, yx4 yx4Var) {
        this.a = (byte) 2;
        this.c = kxaVar;
        this.b = j;
        this.d = stargiftdepositpayloadArr;
        this.e = jArr;
        this.f = yx4Var;
    }

    public qo1(c4c c4cVar, ArrayList arrayList, long j, HashSet hashSet, jc jcVar) {
        this.a = (byte) 4;
        this.c = c4cVar;
        this.d = arrayList;
        this.b = j;
        this.e = hashSet;
        this.f = jcVar;
    }

    public qo1(cv1 cv1Var, TLRPC.TL_game tL_game, y57 y57Var, String str, long j) {
        this.a = (byte) 0;
        this.c = cv1Var;
        this.d = tL_game;
        this.e = y57Var;
        this.f = str;
        this.b = j;
    }

    @Override
    public final void u(View view, float f, float f2) {
    }
}
