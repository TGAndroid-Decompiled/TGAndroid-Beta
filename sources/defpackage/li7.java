package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.m;
public final class li7 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public li7(wi7 wi7Var, LongSparseIntArray longSparseIntArray, LongSparseIntArray longSparseIntArray2, bm6 bm6Var, LongSparseIntArray longSparseIntArray3) {
        this.a = (byte) 0;
        this.b = wi7Var;
        this.c = longSparseIntArray;
        this.d = longSparseIntArray2;
        this.f = bm6Var;
        this.e = longSparseIntArray3;
    }

    private final void a() {
        l0b l0bVar = (l0b) this.b;
        jxb jxbVar = (jxb) this.c;
        ly4 ly4Var = (ly4) this.d;
        TLObject tLObject = (TLObject) this.e;
        u2c u2cVar = (u2c) this.f;
        if (jxbVar != null) {
            ly4Var.a(Boolean.FALSE, jxbVar.text);
            return;
        }
        m mVar = null;
        if (tLObject instanceof hqd) {
            hqd hqdVar = (hqd) tLObject;
            hqdVar.invoice.recurring = true;
            gg7.w1(l0bVar.a).o4(hqdVar.users, false);
            mVar = new m(hqdVar, u2cVar, null);
        } else if (tLObject instanceof lqd) {
            mVar = new m((lqd) tLObject);
        }
        if (mVar != null) {
            mVar.d1 = new uv9(ly4Var, (byte) 20);
            e R = LaunchActivity.R();
            if (R == 0) {
                return;
            }
            if (pm.w1(R)) {
                ?? obj = new Object();
                obj.a = true;
                R.showAsSheet(mVar, obj);
                return;
            }
            R.presentFragment(mVar);
            return;
        }
        ly4Var.a(Boolean.FALSE, "UNKNOWN_RESPONSE");
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.li7.run():void");
    }

    public li7(vu7 vu7Var, ArrayList arrayList, bm6 bm6Var, ArrayList arrayList2, Collection collection) {
        this.a = (byte) 2;
        this.b = vu7Var;
        this.c = arrayList;
        this.f = bm6Var;
        this.d = arrayList2;
        this.e = collection;
    }

    public li7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }
}
