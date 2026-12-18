package defpackage;

import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.p;
public final class uf8 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public uf8(wla wlaVar, TLObject tLObject, TLRPC.TL_inputStorePaymentGiftPremium tL_inputStorePaymentGiftPremium, TLRPC.TL_error tL_error, TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore) {
        this.a = (byte) 21;
        this.c = wlaVar;
        this.d = tLObject;
        this.e = tL_inputStorePaymentGiftPremium;
        this.b = tL_error;
        this.f = tL_payments_canPurchaseStore;
    }

    private final void a() {
        noa noaVar = (noa) this.c;
        zna znaVar = (zna) this.b;
        TLRPC.Document document = (TLRPC.Document) this.e;
        ug7 ug7Var = (ug7) this.f;
        znaVar.l = null;
        znaVar.m.k.attachPath = ((File) this.d).toString();
        if (!document.thumbs.isEmpty()) {
            TLRPC.PhotoSize photoSize = document.thumbs.get(0);
            if (!(photoSize instanceof TLRPC.TL_photoStrippedSize)) {
                znaVar.g = photoSize;
                znaVar.h = document;
            }
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(ug7Var.k);
        noaVar.getMessagesStorage().n1(arrayList, false, true, false, 0, false, ug7Var.r1 ? 1 : 0, 0L);
        znaVar.p = true;
        noaVar.L(znaVar, -1);
        noaVar.getNotificationCenter().k(v18.n0, znaVar.m.k);
    }

    private final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uf8.b():void");
    }

    private final void c() {
        afb afbVar = (afb) this.c;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.b;
        ai2 ai2Var = (ai2) this.d;
        TLObject tLObject = (TLObject) this.e;
        TLRPC.TL_inputInvoiceStars tL_inputInvoiceStars = (TLRPC.TL_inputInvoiceStars) this.f;
        if (tL_error != null) {
            ai2Var.a(Boolean.FALSE, tL_error.text);
            return;
        }
        p pVar = null;
        if (tLObject instanceof TLRPC.PaymentForm) {
            TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject;
            paymentForm.invoice.recurring = true;
            ep7.s1(afbVar.a).k4(paymentForm.users, false);
            pVar = new p(paymentForm, tL_inputInvoiceStars, null);
        } else if (tLObject instanceof TLRPC.PaymentReceipt) {
            pVar = new p((TLRPC.PaymentReceipt) tLObject);
        }
        if (pVar != null) {
            pVar.d1 = new uva(ai2Var, (byte) 12);
            e Q = LaunchActivity.Q();
            if (Q == 0) {
                return;
            }
            if (cm.v1(Q)) {
                ?? obj = new Object();
                obj.a = true;
                Q.showAsSheet(pVar, obj);
                return;
            }
            Q.presentFragment(pVar);
            return;
        }
        ai2Var.a(Boolean.FALSE, "UNKNOWN_RESPONSE");
    }

    private final void d() {
        afb afbVar = (afb) this.c;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.b;
        c45 c45Var = (c45) this.d;
        TLObject tLObject = (TLObject) this.e;
        TLRPC.TL_inputInvoiceStars tL_inputInvoiceStars = (TLRPC.TL_inputInvoiceStars) this.f;
        if (tL_error != null) {
            c45Var.a(Boolean.FALSE, tL_error.text);
            return;
        }
        p pVar = null;
        if (tLObject instanceof TLRPC.PaymentForm) {
            TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject;
            paymentForm.invoice.recurring = true;
            ep7.s1(afbVar.a).k4(paymentForm.users, false);
            pVar = new p(paymentForm, tL_inputInvoiceStars, null);
        } else if (tLObject instanceof TLRPC.PaymentReceipt) {
            pVar = new p((TLRPC.PaymentReceipt) tLObject);
        }
        if (pVar != null) {
            pVar.d1 = new uva(c45Var, (byte) 11);
            e Q = LaunchActivity.Q();
            if (Q == 0) {
                return;
            }
            if (cm.v1(Q)) {
                ?? obj = new Object();
                obj.a = true;
                Q.showAsSheet(pVar, obj);
                return;
            }
            Q.presentFragment(pVar);
            return;
        }
        c45Var.a(Boolean.FALSE, "UNKNOWN_RESPONSE");
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uf8.run():void");
    }

    public uf8(byte b, Object obj, Object obj2, Object obj3, Object obj4, TLRPC.TL_error tL_error) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = tL_error;
        this.e = obj3;
        this.f = obj4;
    }

    public uf8(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public uf8(Object obj, TLObject tLObject, Object obj2, Object obj3, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.c = obj;
        this.d = tLObject;
        this.e = obj2;
        this.f = obj3;
        this.b = tL_error;
    }
}
