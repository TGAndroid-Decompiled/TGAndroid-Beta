package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.m;
public final class ml7 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public ml7(xl7 xl7Var, LongSparseIntArray longSparseIntArray, LongSparseIntArray longSparseIntArray2, xo6 xo6Var, LongSparseIntArray longSparseIntArray3) {
        this.a = (byte) 0;
        this.b = xl7Var;
        this.c = longSparseIntArray;
        this.d = longSparseIntArray2;
        this.f = xo6Var;
        this.e = longSparseIntArray3;
    }

    private final void a() {
        o5b o5bVar = (o5b) this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        a15 a15Var = (a15) this.d;
        TLObject tLObject = (TLObject) this.e;
        z4c z4cVar = (z4c) this.f;
        if (tL_error != null) {
            a15Var.a(Boolean.FALSE, tL_error.text);
            return;
        }
        m mVar = null;
        if (tLObject instanceof yed) {
            yed yedVar = (yed) tLObject;
            yedVar.invoice.recurring = true;
            gj7.w1(o5bVar.a).q4(yedVar.users, false);
            mVar = new m(yedVar, z4cVar, null);
        } else if (tLObject instanceof cfd) {
            mVar = new m((cfd) tLObject);
        }
        if (mVar != null) {
            mVar.d1 = new saa(a15Var, (byte) 14);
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
        a15Var.a(Boolean.FALSE, "UNKNOWN_RESPONSE");
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ml7.run():void");
    }

    public ml7(xx7 xx7Var, ArrayList arrayList, xo6 xo6Var, ArrayList arrayList2, Collection collection) {
        this.a = (byte) 2;
        this.b = xx7Var;
        this.c = arrayList;
        this.f = xo6Var;
        this.d = arrayList2;
        this.e = collection;
    }

    public ml7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }
}
