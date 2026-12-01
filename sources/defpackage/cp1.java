package defpackage;

import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class cp1 implements ed, jb9, uy4 {
    public final byte a;
    public final long b;
    public final kr7 c;
    public final Object d;
    public final Object e;
    public final Object f;

    public cp1(Object obj, KeyEvent.Callback callback, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.c = (kr7) obj;
        this.d = callback;
        this.e = obj2;
        this.b = j;
        this.f = obj3;
    }

    @Override
    public final void b(TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        xza xzaVar = (xza) this.c;
        vy4 vy4Var = (vy4) this.d;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.e;
        oj ojVar = (oj) this.f;
        xzaVar.getClass();
        if (vy4Var.B1) {
            return;
        }
        xzaVar.b2.setLoading(true);
        vy4Var.A0(true);
        j2b u = j2b.u(xzaVar.a, ojVar);
        long j = this.b;
        u.E(tL_starGiftUnique, j, tL_textWithEntities, z, new owa(xzaVar, vy4Var, ojVar, tL_starGiftUnique, j, tL_textWithEntities, z));
    }

    @Override
    public final boolean f0(View view) {
        return false;
    }

    @Override
    public final void h(final float r18, final float r19, int r20, android.view.View r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cp1.h(float, float, int, android.view.View):void");
    }

    @Override
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        kr7 kr7Var = this.c;
        switch (b) {
            case 0:
                ((ov1) kr7Var).F9((TLRPC.TL_game) obj3, (z77) obj2, (String) obj, this.b);
                return;
            case 1:
            default:
                q6c q6cVar = (q6c) kr7Var;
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
                            q6cVar.k(0L, false);
                        }
                    } else {
                        q6cVar.l0.addAll(hashSet);
                        q6cVar.n();
                        p31.b0(q6cVar.s).U(ue6.J0(hashSet.size(), "TopicsDeleted"), false, new r59(q6cVar, hashSet, arrayList, j, (byte) 17), new pdb(q6cVar, arrayList, jcVar)).j();
                        hdVar.dismiss();
                        return;
                    }
                }
            case 2:
                ((xza) kr7Var).e1(this.b, ((TL_stars.starGiftDepositPayload[]) obj3)[0], ((long[]) obj2)[0], hdVar.g(i, true, true), (pz4) obj);
                return;
        }
    }

    public cp1(xza xzaVar, long j, TL_stars.starGiftDepositPayload[] stargiftdepositpayloadArr, long[] jArr, pz4 pz4Var) {
        this.a = (byte) 2;
        this.c = xzaVar;
        this.b = j;
        this.d = stargiftdepositpayloadArr;
        this.e = jArr;
        this.f = pz4Var;
    }

    public cp1(q6c q6cVar, ArrayList arrayList, long j, HashSet hashSet, jc jcVar) {
        this.a = (byte) 4;
        this.c = q6cVar;
        this.d = arrayList;
        this.b = j;
        this.e = hashSet;
        this.f = jcVar;
    }

    public cp1(ov1 ov1Var, TLRPC.TL_game tL_game, z77 z77Var, String str, long j) {
        this.a = (byte) 0;
        this.c = ov1Var;
        this.d = tL_game;
        this.e = z77Var;
        this.f = str;
        this.b = j;
    }

    @Override
    public final void H(View view, float f, float f2) {
    }
}
