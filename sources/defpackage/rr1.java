package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class rr1 implements we, jo9, l75 {
    public final byte a;
    public final long b;
    public final f38 c;
    public final Object d;
    public final Object e;
    public final Object f;

    public rr1(yx1 yx1Var, TLRPC.TL_game tL_game, fi7 fi7Var, String str, long j) {
        this.a = (byte) 0;
        this.c = yx1Var;
        this.d = tL_game;
        this.e = fi7Var;
        this.f = str;
        this.b = j;
    }

    @Override
    public final boolean G(View view) {
        return false;
    }

    @Override
    public final void a(TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        meb mebVar = (meb) this.c;
        m75 m75Var = (m75) this.d;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.e;
        kl klVar = (kl) this.f;
        if (m75Var.E1) {
            return;
        }
        mebVar.e2.setLoading(true);
        m75Var.A0(true);
        ygb u = ygb.u(mebVar.a, klVar);
        long j = this.b;
        u.E(tL_starGiftUnique, j, tL_textWithEntities, z, new dbb(mebVar, m75Var, klVar, tL_starGiftUnique, j, tL_textWithEntities, z));
    }

    @Override
    public final void f(final float r18, final float r19, int r20, android.view.View r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rr1.f(float, float, int, android.view.View):void");
    }

    @Override
    public final void y(ef efVar, int i) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        f38 f38Var = this.c;
        switch (b) {
            case 0:
                ((yx1) f38Var).M9((TLRPC.TL_game) obj3, (fi7) obj2, (String) obj, this.b);
                return;
            case 4:
                ((meb) f38Var).i1(this.b, ((TL_stars.starGiftDepositPayload[]) obj3)[0], ((long[]) obj2)[0], efVar.h(i, true, true), (g85) obj);
                return;
            default:
                imc imcVar = (imc) f38Var;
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
                            imcVar.k(0L, false);
                        }
                    } else {
                        imcVar.o0.addAll(hashSet);
                        imcVar.n();
                        d61.b0(imcVar.s).U(xo6.J0(hashSet.size(), "TopicsDeleted"), false, new ti9(imcVar, hashSet, arrayList, j, (byte) 18), new y9c(imcVar, arrayList, wdVar)).j();
                        efVar.dismiss();
                        return;
                    }
                }
        }
    }

    public rr1(f38 f38Var, Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.c = f38Var;
        this.d = obj;
        this.e = obj2;
        this.b = j;
        this.f = obj3;
    }

    public rr1(meb mebVar, long j, TL_stars.starGiftDepositPayload[] stargiftdepositpayloadArr, long[] jArr, g85 g85Var) {
        this.a = (byte) 4;
        this.c = mebVar;
        this.b = j;
        this.d = stargiftdepositpayloadArr;
        this.e = jArr;
        this.f = g85Var;
    }

    public rr1(imc imcVar, ArrayList arrayList, long j, HashSet hashSet, wd wdVar) {
        this.a = (byte) 5;
        this.c = imcVar;
        this.d = arrayList;
        this.b = j;
        this.e = hashSet;
        this.f = wdVar;
    }

    @Override
    public final void x(View view, float f, float f2) {
    }
}
