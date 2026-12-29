package defpackage;

import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class cq1 implements re, rg9, f35 {
    public final byte a;
    public final long b;
    public final ax7 c;
    public final Object d;
    public final Object e;
    public final Object f;

    public cq1(Object obj, KeyEvent.Callback callback, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.c = (ax7) obj;
        this.d = callback;
        this.e = obj2;
        this.b = j;
        this.f = obj3;
    }

    @Override
    public final void b(TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        v4b v4bVar = (v4b) this.c;
        g35 g35Var = (g35) this.d;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.e;
        vk vkVar = (vk) this.f;
        if (g35Var.F1) {
            return;
        }
        v4bVar.e2.setLoading(true);
        g35Var.A0(true);
        h7b u = h7b.u(v4bVar.a, vkVar);
        long j = this.b;
        u.E(tL_starGiftUnique, j, tL_textWithEntities, z, new q1b(v4bVar, g35Var, vkVar, tL_starGiftUnique, j, tL_textWithEntities, z));
    }

    @Override
    public final void e(final float r18, final float r19, int r20, android.view.View r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cq1.e(float, float, int, android.view.View):void");
    }

    @Override
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        ax7 ax7Var = this.c;
        switch (b) {
            case 0:
                ((yv1) ax7Var).Q9((j3c) obj3, (dc7) obj2, (String) obj, this.b);
                return;
            case 1:
            default:
                rze rzeVar = (rze) ax7Var;
                ArrayList arrayList = (ArrayList) obj3;
                HashSet hashSet = (HashSet) obj2;
                sd sdVar = (sd) obj;
                int size = arrayList.size();
                int i2 = 0;
                while (true) {
                    long j = this.b;
                    if (i2 < size) {
                        Object obj4 = arrayList.get(i2);
                        i2++;
                        if (j == ((Integer) obj4).intValue()) {
                            rzeVar.k(0L, false);
                        }
                    } else {
                        rzeVar.o0.addAll(hashSet);
                        rzeVar.n();
                        v41.b0(rzeVar.s).U(fj6.J0(hashSet.size(), "TopicsDeleted"), false, new hb9(rzeVar, hashSet, arrayList, j, (byte) 18), new lne(rzeVar, arrayList, sdVar)).j();
                        zeVar.dismiss();
                        return;
                    }
                }
            case 2:
                ((v4b) ax7Var).i1(this.b, ((lid[]) obj3)[0], ((long[]) obj2)[0], zeVar.h(i, true, true), (a45) obj);
                return;
        }
    }

    @Override
    public final boolean z(View view) {
        return false;
    }

    public cq1(v4b v4bVar, long j, lid[] lidVarArr, long[] jArr, a45 a45Var) {
        this.a = (byte) 2;
        this.c = v4bVar;
        this.b = j;
        this.d = lidVarArr;
        this.e = jArr;
        this.f = a45Var;
    }

    public cq1(rze rzeVar, ArrayList arrayList, long j, HashSet hashSet, sd sdVar) {
        this.a = (byte) 4;
        this.c = rzeVar;
        this.d = arrayList;
        this.b = j;
        this.e = hashSet;
        this.f = sdVar;
    }

    public cq1(yv1 yv1Var, j3c j3cVar, dc7 dc7Var, String str, long j) {
        this.a = (byte) 0;
        this.c = yv1Var;
        this.d = j3cVar;
        this.e = dc7Var;
        this.f = str;
        this.b = j;
    }

    @Override
    public final void r(View view, float f, float f2) {
    }
}
