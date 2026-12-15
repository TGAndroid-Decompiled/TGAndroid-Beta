package defpackage;

import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.p;
public final class b98 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public b98(yda ydaVar, TLObject tLObject, TLRPC.TL_inputStorePaymentGiftPremium tL_inputStorePaymentGiftPremium, TLRPC.TL_error tL_error, TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore) {
        this.a = (byte) 21;
        this.c = ydaVar;
        this.d = tLObject;
        this.e = tL_inputStorePaymentGiftPremium;
        this.b = tL_error;
        this.f = tL_payments_canPurchaseStore;
    }

    private final void a() {
        qga qgaVar = (qga) this.c;
        cga cgaVar = (cga) this.b;
        TLRPC.Document document = (TLRPC.Document) this.e;
        ab7 ab7Var = (ab7) this.f;
        cgaVar.l = null;
        cgaVar.m.k.attachPath = ((File) this.d).toString();
        if (!document.thumbs.isEmpty()) {
            TLRPC.PhotoSize photoSize = document.thumbs.get(0);
            if (!(photoSize instanceof TLRPC.TL_photoStrippedSize)) {
                cgaVar.g = photoSize;
                cgaVar.h = document;
            }
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(ab7Var.k);
        qgaVar.getMessagesStorage().n1(arrayList, false, true, false, 0, false, ab7Var.r1 ? 1 : 0, 0L);
        cgaVar.p = true;
        qgaVar.L(cgaVar, -1);
        qgaVar.getNotificationCenter().k(rv7.n0, cgaVar.m.k);
    }

    private final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b98.b():void");
    }

    private final void c() {
        d7b d7bVar = (d7b) this.c;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.b;
        xg2 xg2Var = (xg2) this.d;
        TLObject tLObject = (TLObject) this.e;
        TLRPC.TL_inputInvoiceStars tL_inputInvoiceStars = (TLRPC.TL_inputInvoiceStars) this.f;
        if (tL_error != null) {
            xg2Var.a(Boolean.FALSE, tL_error.text);
            return;
        }
        p pVar = null;
        if (tLObject instanceof TLRPC.PaymentForm) {
            TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject;
            paymentForm.invoice.recurring = true;
            lj7.s1(d7bVar.a).k4(paymentForm.users, false);
            pVar = new p(paymentForm, tL_inputInvoiceStars, null);
        } else if (tLObject instanceof TLRPC.PaymentReceipt) {
            pVar = new p((TLRPC.PaymentReceipt) tLObject);
        }
        if (pVar != null) {
            pVar.a1 = new mpa(xg2Var, (byte) 10);
            e Q = LaunchActivity.Q();
            if (Q == 0) {
                return;
            }
            if (bm.v1(Q)) {
                ?? obj = new Object();
                obj.a = true;
                Q.showAsSheet(pVar, obj);
                return;
            }
            Q.presentFragment(pVar);
            return;
        }
        xg2Var.a(Boolean.FALSE, "UNKNOWN_RESPONSE");
    }

    private final void d() {
        d7b d7bVar = (d7b) this.c;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.b;
        yz4 yz4Var = (yz4) this.d;
        TLObject tLObject = (TLObject) this.e;
        TLRPC.TL_inputInvoiceStars tL_inputInvoiceStars = (TLRPC.TL_inputInvoiceStars) this.f;
        if (tL_error != null) {
            yz4Var.a(Boolean.FALSE, tL_error.text);
            return;
        }
        p pVar = null;
        if (tLObject instanceof TLRPC.PaymentForm) {
            TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject;
            paymentForm.invoice.recurring = true;
            lj7.s1(d7bVar.a).k4(paymentForm.users, false);
            pVar = new p(paymentForm, tL_inputInvoiceStars, null);
        } else if (tLObject instanceof TLRPC.PaymentReceipt) {
            pVar = new p((TLRPC.PaymentReceipt) tLObject);
        }
        if (pVar != null) {
            pVar.a1 = new mpa(yz4Var, (byte) 9);
            e Q = LaunchActivity.Q();
            if (Q == 0) {
                return;
            }
            if (bm.v1(Q)) {
                ?? obj = new Object();
                obj.a = true;
                Q.showAsSheet(pVar, obj);
                return;
            }
            Q.presentFragment(pVar);
            return;
        }
        yz4Var.a(Boolean.FALSE, "UNKNOWN_RESPONSE");
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b98.run():void");
    }

    public b98(byte b, Object obj, Object obj2, Object obj3, Object obj4, TLRPC.TL_error tL_error) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = tL_error;
        this.e = obj3;
        this.f = obj4;
    }

    public b98(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public b98(Object obj, TLObject tLObject, Object obj2, Object obj3, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.c = obj;
        this.d = tLObject;
        this.e = obj2;
        this.f = obj3;
        this.b = tL_error;
    }
}
