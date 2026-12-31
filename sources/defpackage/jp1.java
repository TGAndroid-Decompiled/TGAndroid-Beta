package defpackage;

import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class jp1 implements te, gb9, p05 {
    public final byte a;
    public final long b;
    public final ss7 c;
    public final Object d;
    public final Object e;
    public final Object f;

    public jp1(Object obj, KeyEvent.Callback callback, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.c = (ss7) obj;
        this.d = callback;
        this.e = obj2;
        this.b = j;
        this.f = obj3;
    }

    @Override
    public final void b(TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        zxa zxaVar = (zxa) this.c;
        q05 q05Var = (q05) this.d;
        nxc nxcVar = (nxc) this.e;
        xk xkVar = (xk) this.f;
        if (q05Var.F1) {
            return;
        }
        zxaVar.e2.setLoading(true);
        q05Var.z0(true);
        l0b u = l0b.u(zxaVar.a, xkVar);
        long j = this.b;
        u.E(nxcVar, j, tL_textWithEntities, z, new bva(zxaVar, q05Var, xkVar, nxcVar, j, tL_textWithEntities, z));
    }

    @Override
    public final void e(final float r18, final float r19, int r20, android.view.View r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jp1.e(float, float, int, android.view.View):void");
    }

    @Override
    public final void q(bf bfVar, int i) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        ss7 ss7Var = this.c;
        switch (b) {
            case 0:
                ((wu1) ss7Var).Q9((kyb) obj3, (z77) obj2, (String) obj, this.b);
                return;
            case 3:
                ((zxa) ss7Var).i1(this.b, ((drd[]) obj3)[0], ((long[]) obj2)[0], bfVar.h(i, true, true), (i15) obj);
                return;
            default:
                z7f z7fVar = (z7f) ss7Var;
                ArrayList arrayList = (ArrayList) obj3;
                HashSet hashSet = (HashSet) obj2;
                ud udVar = (ud) obj;
                int size = arrayList.size();
                int i2 = 0;
                while (true) {
                    long j = this.b;
                    if (i2 < size) {
                        Object obj4 = arrayList.get(i2);
                        i2++;
                        if (j == ((Integer) obj4).intValue()) {
                            z7fVar.k(0L, false);
                        }
                    } else {
                        z7fVar.o0.addAll(hashSet);
                        z7fVar.n();
                        j41.b0(z7fVar.s).U(rf6.J0(hashSet.size(), "TopicsDeleted"), false, new a69(z7fVar, hashSet, arrayList, j, (byte) 18), new mwe(z7fVar, arrayList, udVar)).j();
                        bfVar.dismiss();
                        return;
                    }
                }
        }
    }

    @Override
    public final boolean u(View view) {
        return false;
    }

    public jp1(zxa zxaVar, long j, drd[] drdVarArr, long[] jArr, i15 i15Var) {
        this.a = (byte) 3;
        this.c = zxaVar;
        this.b = j;
        this.d = drdVarArr;
        this.e = jArr;
        this.f = i15Var;
    }

    public jp1(z7f z7fVar, ArrayList arrayList, long j, HashSet hashSet, ud udVar) {
        this.a = (byte) 4;
        this.c = z7fVar;
        this.d = arrayList;
        this.b = j;
        this.e = hashSet;
        this.f = udVar;
    }

    public jp1(wu1 wu1Var, kyb kybVar, z77 z77Var, String str, long j) {
        this.a = (byte) 0;
        this.c = wu1Var;
        this.d = kybVar;
        this.e = z77Var;
        this.f = str;
        this.b = j;
    }

    @Override
    public final void o(View view, float f, float f2) {
    }
}
