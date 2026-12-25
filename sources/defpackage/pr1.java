package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class pr1 implements we, jn9, i75 {
    public final byte a;
    public final long b;
    public final r28 c;
    public final Object d;
    public final Object e;
    public final Object f;

    public pr1(wx1 wx1Var, TLRPC.TL_game tL_game, qh7 qh7Var, String str, long j) {
        this.a = (byte) 0;
        this.c = wx1Var;
        this.d = tL_game;
        this.e = qh7Var;
        this.f = str;
        this.b = j;
    }

    @Override
    public final boolean G(View view) {
        return false;
    }

    @Override
    public final void a(TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        ndb ndbVar = (ndb) this.c;
        j75 j75Var = (j75) this.d;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.e;
        kl klVar = (kl) this.f;
        if (j75Var.F1) {
            return;
        }
        ndbVar.e2.setLoading(true);
        j75Var.A0(true);
        zfb u = zfb.u(ndbVar.a, klVar);
        long j = this.b;
        u.E(tL_starGiftUnique, j, tL_textWithEntities, z, new dab(ndbVar, j75Var, klVar, tL_starGiftUnique, j, tL_textWithEntities, z));
    }

    @Override
    public final void f(final float r18, final float r19, int r20, android.view.View r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pr1.f(float, float, int, android.view.View):void");
    }

    @Override
    public final void y(ef efVar, int i) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        r28 r28Var = this.c;
        switch (b) {
            case 0:
                ((wx1) r28Var).N9((TLRPC.TL_game) obj3, (qh7) obj2, (String) obj, this.b);
                return;
            case 4:
                ((ndb) r28Var).i1(this.b, ((TL_stars.starGiftDepositPayload[]) obj3)[0], ((long[]) obj2)[0], efVar.h(i, true, true), (e85) obj);
                return;
            default:
                ykc ykcVar = (ykc) r28Var;
                ArrayList arrayList = (ArrayList) obj3;
                HashSet hashSet = (HashSet) obj2;
                wd wdVar = (wd) obj;
                int size = arrayList.size();
                int i2 = 0;
                while (true) {
                    long j = this.b;
                    if (i2 < size) {
                        Object obj4 = arrayList.get(i2);
                        i2++;
                        if (j == ((Integer) obj4).intValue()) {
                            ykcVar.k(0L, false);
                        }
                    } else {
                        ykcVar.o0.addAll(hashSet);
                        ykcVar.n();
                        b61.b0(ykcVar.s).U(uo6.J0(hashSet.size(), "TopicsDeleted"), false, new th9(ykcVar, hashSet, arrayList, j, (byte) 18), new wbc(ykcVar, arrayList, wdVar)).j();
                        efVar.dismiss();
                        return;
                    }
                }
        }
    }

    public pr1(r28 r28Var, Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.c = r28Var;
        this.d = obj;
        this.e = obj2;
        this.b = j;
        this.f = obj3;
    }

    public pr1(ndb ndbVar, long j, TL_stars.starGiftDepositPayload[] stargiftdepositpayloadArr, long[] jArr, e85 e85Var) {
        this.a = (byte) 4;
        this.c = ndbVar;
        this.b = j;
        this.d = stargiftdepositpayloadArr;
        this.e = jArr;
        this.f = e85Var;
    }

    public pr1(ykc ykcVar, ArrayList arrayList, long j, HashSet hashSet, wd wdVar) {
        this.a = (byte) 5;
        this.c = ykcVar;
        this.d = arrayList;
        this.b = j;
        this.e = hashSet;
        this.f = wdVar;
    }

    @Override
    public final void x(View view, float f, float f2) {
    }
}
