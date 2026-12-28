package defpackage;

import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class aq1 implements re, ze9, e35 {
    public final byte a;
    public final long b;
    public final uv7 c;
    public final Object d;
    public final Object e;
    public final Object f;

    public aq1(Object obj, KeyEvent.Callback callback, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.c = (uv7) obj;
        this.d = callback;
        this.e = obj2;
        this.b = j;
        this.f = obj3;
    }

    @Override
    public final void b(TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        c3b c3bVar = (c3b) this.c;
        f35 f35Var = (f35) this.d;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.e;
        vk vkVar = (vk) this.f;
        if (f35Var.F1) {
            return;
        }
        c3bVar.e2.setLoading(true);
        f35Var.A0(true);
        o5b u = o5b.u(c3bVar.a, vkVar);
        long j = this.b;
        u.E(tL_starGiftUnique, j, tL_textWithEntities, z, new uza(c3bVar, f35Var, vkVar, tL_starGiftUnique, j, tL_textWithEntities, z));
    }

    @Override
    public final void e(final float r18, final float r19, int r20, android.view.View r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.aq1.e(float, float, int, android.view.View):void");
    }

    @Override
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        uv7 uv7Var = this.c;
        switch (b) {
            case 0:
                ((yv1) uv7Var).Q9((s0c) obj3, (xa7) obj2, (String) obj, this.b);
                return;
            case 1:
            default:
                nwe nweVar = (nwe) uv7Var;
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
                            nweVar.k(0L, false);
                        }
                    } else {
                        nweVar.o0.addAll(hashSet);
                        nweVar.n();
                        u41.b0(nweVar.s).U(ki6.J0(hashSet.size(), "TopicsDeleted"), false, new o99(nweVar, hashSet, arrayList, j, (byte) 18), new joe(nweVar, arrayList, sdVar)).j();
                        zeVar.dismiss();
                        return;
                    }
                }
            case 2:
                ((c3b) uv7Var).i1(this.b, ((rfd[]) obj3)[0], ((long[]) obj2)[0], zeVar.h(i, true, true), (z35) obj);
                return;
        }
    }

    @Override
    public final boolean z(View view) {
        return false;
    }

    public aq1(c3b c3bVar, long j, rfd[] rfdVarArr, long[] jArr, z35 z35Var) {
        this.a = (byte) 2;
        this.c = c3bVar;
        this.b = j;
        this.d = rfdVarArr;
        this.e = jArr;
        this.f = z35Var;
    }

    public aq1(nwe nweVar, ArrayList arrayList, long j, HashSet hashSet, sd sdVar) {
        this.a = (byte) 4;
        this.c = nweVar;
        this.d = arrayList;
        this.b = j;
        this.e = hashSet;
        this.f = sdVar;
    }

    public aq1(yv1 yv1Var, s0c s0cVar, xa7 xa7Var, String str, long j) {
        this.a = (byte) 0;
        this.c = yv1Var;
        this.d = s0cVar;
        this.e = xa7Var;
        this.f = str;
        this.b = j;
    }

    @Override
    public final void r(View view, float f, float f2) {
    }
}
