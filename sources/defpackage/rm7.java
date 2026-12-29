package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.m;
public final class rm7 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public rm7(cn7 cn7Var, LongSparseIntArray longSparseIntArray, LongSparseIntArray longSparseIntArray2, sp6 sp6Var, LongSparseIntArray longSparseIntArray3) {
        this.a = (byte) 0;
        this.b = cn7Var;
        this.c = longSparseIntArray;
        this.d = longSparseIntArray2;
        this.f = sp6Var;
        this.e = longSparseIntArray3;
    }

    private final void a() {
        h7b h7bVar = (h7b) this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        b15 b15Var = (b15) this.d;
        TLObject tLObject = (TLObject) this.e;
        q7c q7cVar = (q7c) this.f;
        if (tL_error != null) {
            b15Var.a(Boolean.FALSE, tL_error.text);
            return;
        }
        m mVar = null;
        if (tLObject instanceof shd) {
            shd shdVar = (shd) tLObject;
            shdVar.invoice.recurring = true;
            mk7.w1(h7bVar.a).o4(shdVar.users, false);
            mVar = new m(shdVar, q7cVar, null);
        } else if (tLObject instanceof whd) {
            mVar = new m((whd) tLObject);
        }
        if (mVar != null) {
            mVar.d1 = new w6a(b15Var, (byte) 17);
            e R = LaunchActivity.R();
            if (R == 0) {
                return;
            }
            if (nm.w1(R)) {
                ?? obj = new Object();
                obj.a = true;
                R.showAsSheet(mVar, obj);
                return;
            }
            R.presentFragment(mVar);
            return;
        }
        b15Var.a(Boolean.FALSE, "UNKNOWN_RESPONSE");
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rm7.run():void");
    }

    public rm7(dz7 dz7Var, ArrayList arrayList, sp6 sp6Var, ArrayList arrayList2, Collection collection) {
        this.a = (byte) 2;
        this.b = dz7Var;
        this.c = arrayList;
        this.f = sp6Var;
        this.d = arrayList2;
        this.e = collection;
    }

    public rm7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }
}
