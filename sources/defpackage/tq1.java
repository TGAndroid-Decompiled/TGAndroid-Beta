package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class tq1 implements wd, qm9, d65 {
    public final byte a;
    public final long b;
    public final r18 c;
    public final Object d;
    public final Object e;
    public final Object f;

    public tq1(zw1 zw1Var, TLRPC.TL_game tL_game, ug7 ug7Var, String str, long j) {
        this.a = (byte) 0;
        this.c = zw1Var;
        this.d = tL_game;
        this.e = ug7Var;
        this.f = str;
        this.b = j;
    }

    @Override
    public final boolean J(View view) {
        return false;
    }

    @Override
    public final void a(TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        pcb pcbVar = (pcb) this.c;
        e65 e65Var = (e65) this.d;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.e;
        kk kkVar = (kk) this.f;
        if (e65Var.E1) {
            return;
        }
        pcbVar.e2.setLoading(true);
        e65Var.y0(true);
        afb u = afb.u(pcbVar.a, kkVar);
        long j = this.b;
        u.E(tL_starGiftUnique, j, tL_textWithEntities, z, new c9b(pcbVar, e65Var, kkVar, tL_starGiftUnique, j, tL_textWithEntities, z));
    }

    @Override
    public final void f(final float r18, final float r19, int r20, android.view.View r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tq1.f(float, float, int, android.view.View):void");
    }

    @Override
    public final void p(ee eeVar, int i) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        r18 r18Var = this.c;
        switch (b) {
            case 0:
                ((zw1) r18Var).J9((TLRPC.TL_game) obj3, (ug7) obj2, (String) obj, this.b);
                return;
            case 3:
                ((pcb) r18Var).g1(this.b, ((TL_stars.starGiftDepositPayload[]) obj3)[0], ((long[]) obj2)[0], eeVar.h(i, true, true), (y65) obj);
                return;
            default:
                ekc ekcVar = (ekc) r18Var;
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
                            ekcVar.k(0L, false);
                        }
                    } else {
                        ekcVar.o0.addAll(hashSet);
                        ekcVar.n();
                        d51.b0(ekcVar.s).U(on6.J0(hashSet.size(), "TopicsDeleted"), false, new zg9(ekcVar, hashSet, arrayList, j, (byte) 18), new nic(ekcVar, arrayList, vcVar)).j();
                        eeVar.dismiss();
                        return;
                    }
                }
        }
    }

    public tq1(r18 r18Var, Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.c = r18Var;
        this.d = obj;
        this.e = obj2;
        this.b = j;
        this.f = obj3;
    }

    public tq1(pcb pcbVar, long j, TL_stars.starGiftDepositPayload[] stargiftdepositpayloadArr, long[] jArr, y65 y65Var) {
        this.a = (byte) 3;
        this.c = pcbVar;
        this.b = j;
        this.d = stargiftdepositpayloadArr;
        this.e = jArr;
        this.f = y65Var;
    }

    public tq1(ekc ekcVar, ArrayList arrayList, long j, HashSet hashSet, vc vcVar) {
        this.a = (byte) 5;
        this.c = ekcVar;
        this.d = arrayList;
        this.b = j;
        this.e = hashSet;
        this.f = vcVar;
    }

    @Override
    public final void y(View view, float f, float f2) {
    }
}
