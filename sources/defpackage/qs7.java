package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.p;
public final class qs7 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public qs7(at7 at7Var, LongSparseIntArray longSparseIntArray, LongSparseIntArray longSparseIntArray2, fv6 fv6Var, LongSparseIntArray longSparseIntArray3) {
        this.a = (byte) 0;
        this.b = at7Var;
        this.c = longSparseIntArray;
        this.d = longSparseIntArray2;
        this.f = fv6Var;
        this.e = longSparseIntArray3;
    }

    private final void a() {
        sgb sgbVar = (sgb) this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        vi2 vi2Var = (vi2) this.d;
        TLObject tLObject = (TLObject) this.e;
        TLRPC.TL_inputInvoiceStars tL_inputInvoiceStars = (TLRPC.TL_inputInvoiceStars) this.f;
        if (tL_error != null) {
            vi2Var.a(Boolean.FALSE, tL_error.text);
            return;
        }
        p pVar = null;
        if (tLObject instanceof TLRPC.PaymentForm) {
            TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject;
            paymentForm.invoice.recurring = true;
            kq7.w1(sgbVar.a).q4(paymentForm.users, false);
            pVar = new p(paymentForm, tL_inputInvoiceStars, null);
        } else if (tLObject instanceof doc) {
            pVar = new p((doc) tLObject);
        }
        if (pVar != null) {
            pVar.d1 = new qha(vi2Var, (byte) 17);
            e R = LaunchActivity.R();
            if (R == 0) {
                return;
            }
            if (an.w1(R)) {
                ?? obj = new Object();
                obj.a = true;
                R.showAsSheet(pVar, obj);
                return;
            }
            R.presentFragment(pVar);
            return;
        }
        vi2Var.a(Boolean.FALSE, "UNKNOWN_RESPONSE");
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qs7.run():void");
    }

    public qs7(c58 c58Var, ArrayList arrayList, fv6 fv6Var, ArrayList arrayList2, Collection collection) {
        this.a = (byte) 2;
        this.b = c58Var;
        this.c = arrayList;
        this.f = fv6Var;
        this.d = arrayList2;
        this.e = collection;
    }

    public qs7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }
}
