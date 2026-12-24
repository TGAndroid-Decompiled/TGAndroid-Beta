package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class up1 implements vd, qh9, j25 {
    public final byte a;
    public final long b;
    public final tw7 c;
    public final Object d;
    public final Object e;
    public final Object f;

    public up1(zv1 zv1Var, TLRPC.TL_game tL_game, fc7 fc7Var, String str, long j) {
        this.a = (byte) 0;
        this.c = zv1Var;
        this.d = tL_game;
        this.e = fc7Var;
        this.f = str;
        this.b = j;
    }

    @Override
    public final void b(TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        o6b o6bVar = (o6b) this.c;
        k25 k25Var = (k25) this.d;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.e;
        jk jkVar = (jk) this.f;
        if (k25Var.B1) {
            return;
        }
        o6bVar.b2.setLoading(true);
        k25Var.A0(true);
        a9b u = a9b.u(o6bVar.a, jkVar);
        long j = this.b;
        u.E(tL_starGiftUnique, j, tL_textWithEntities, z, new g3b(o6bVar, k25Var, jkVar, tL_starGiftUnique, j, tL_textWithEntities, z));
    }

    @Override
    public final void f(final float r18, final float r19, int r20, android.view.View r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.up1.f(float, float, int, android.view.View):void");
    }

    @Override
    public final void u(de deVar, int i) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        tw7 tw7Var = this.c;
        switch (b) {
            case 0:
                ((zv1) tw7Var).E9((TLRPC.TL_game) obj3, (fc7) obj2, (String) obj, this.b);
                return;
            case 4:
                ((o6b) tw7Var).i1(this.b, ((TL_stars.starGiftDepositPayload[]) obj3)[0], ((long[]) obj2)[0], deVar.h(i, true, true), (e35) obj);
                return;
            default:
                kec kecVar = (kec) tw7Var;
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
                            kecVar.k(0L, false);
                        }
                    } else {
                        kecVar.l0.addAll(hashSet);
                        kecVar.n();
                        j41.b0(kecVar.s).U(wi6.J0(hashSet.size(), "TopicsDeleted"), false, new zb9(kecVar, hashSet, arrayList, j, (byte) 18), new ijb(kecVar, arrayList, vcVar)).j();
                        deVar.dismiss();
                        return;
                    }
                }
        }
    }

    @Override
    public final boolean v(View view) {
        return false;
    }

    public up1(tw7 tw7Var, Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.c = tw7Var;
        this.d = obj;
        this.e = obj2;
        this.b = j;
        this.f = obj3;
    }

    public up1(o6b o6bVar, long j, TL_stars.starGiftDepositPayload[] stargiftdepositpayloadArr, long[] jArr, e35 e35Var) {
        this.a = (byte) 4;
        this.c = o6bVar;
        this.b = j;
        this.d = stargiftdepositpayloadArr;
        this.e = jArr;
        this.f = e35Var;
    }

    public up1(kec kecVar, ArrayList arrayList, long j, HashSet hashSet, vc vcVar) {
        this.a = (byte) 5;
        this.c = kecVar;
        this.d = arrayList;
        this.b = j;
        this.e = hashSet;
        this.f = vcVar;
    }

    @Override
    public final void s(View view, float f, float f2) {
    }
}
