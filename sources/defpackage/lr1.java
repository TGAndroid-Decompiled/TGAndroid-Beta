package defpackage;

import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class lr1 implements ve, do9, f75 {
    public final byte a;
    public final long b;
    public final a38 c;
    public final Object d;
    public final Object e;
    public final Object f;

    public lr1(Object obj, KeyEvent.Callback callback, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.c = (a38) obj;
        this.d = callback;
        this.e = obj2;
        this.b = j;
        this.f = obj3;
    }

    @Override
    public final void a(TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        geb gebVar = (geb) this.c;
        g75 g75Var = (g75) this.d;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.e;
        il ilVar = (il) this.f;
        if (g75Var.F1) {
            return;
        }
        gebVar.e2.setLoading(true);
        g75Var.A0(true);
        sgb u = sgb.u(gebVar.a, ilVar);
        long j = this.b;
        u.E(tL_starGiftUnique, j, tL_textWithEntities, z, new vab(gebVar, g75Var, ilVar, tL_starGiftUnique, j, tL_textWithEntities, z));
    }

    @Override
    public final void d(final float r18, final float r19, int r20, android.view.View r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lr1.d(float, float, int, android.view.View):void");
    }

    @Override
    public final void o(df dfVar, int i) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        a38 a38Var = this.c;
        switch (b) {
            case 0:
                ((rx1) a38Var).Q9((TLRPC.TL_game) obj3, (vh7) obj2, (String) obj, this.b);
                return;
            case 3:
                ((geb) a38Var).i1(this.b, ((qoc[]) obj3)[0], ((long[]) obj2)[0], dfVar.h(i, true, true), (b85) obj);
                return;
            default:
                m5e m5eVar = (m5e) a38Var;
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
                            m5eVar.k(0L, false);
                        }
                    } else {
                        m5eVar.o0.addAll(hashSet);
                        m5eVar.n();
                        x51.b0(m5eVar.s).U(qo6.J0(hashSet.size(), "TopicsDeleted"), false, new ni9(m5eVar, hashSet, arrayList, j, (byte) 18), new rud(m5eVar, arrayList, wdVar)).j();
                        dfVar.dismiss();
                        return;
                    }
                }
        }
    }

    @Override
    public final boolean u(View view) {
        return false;
    }

    public lr1(geb gebVar, long j, qoc[] qocVarArr, long[] jArr, b85 b85Var) {
        this.a = (byte) 3;
        this.c = gebVar;
        this.b = j;
        this.d = qocVarArr;
        this.e = jArr;
        this.f = b85Var;
    }

    public lr1(m5e m5eVar, ArrayList arrayList, long j, HashSet hashSet, wd wdVar) {
        this.a = (byte) 4;
        this.c = m5eVar;
        this.d = arrayList;
        this.b = j;
        this.e = hashSet;
        this.f = wdVar;
    }

    public lr1(rx1 rx1Var, TLRPC.TL_game tL_game, vh7 vh7Var, String str, long j) {
        this.a = (byte) 0;
        this.c = rx1Var;
        this.d = tL_game;
        this.e = vh7Var;
        this.f = str;
        this.b = j;
    }

    @Override
    public final void q(View view, float f, float f2) {
    }
}
