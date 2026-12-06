package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.p;
public final class rv7 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public rv7(gz8 gz8Var, String str, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        this.a = (byte) 14;
        this.b = gz8Var;
        this.e = str;
        this.c = arrayList;
        this.d = arrayList2;
        this.f = arrayList3;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rv7.a():void");
    }

    private final void b() {
        x4b x4bVar = (x4b) this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        lg2 lg2Var = (lg2) this.d;
        TLObject tLObject = (TLObject) this.e;
        TLRPC.TL_inputInvoiceStars tL_inputInvoiceStars = (TLRPC.TL_inputInvoiceStars) this.f;
        if (tL_error != null) {
            lg2Var.a(Boolean.FALSE, tL_error.text);
            return;
        }
        p pVar = null;
        if (tLObject instanceof TLRPC.PaymentForm) {
            TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject;
            paymentForm.invoice.recurring = true;
            qh7.s1(x4bVar.a).k4(paymentForm.users, false);
            pVar = new p(paymentForm, tL_inputInvoiceStars, null);
        } else if (tLObject instanceof TLRPC.PaymentReceipt) {
            pVar = new p((TLRPC.PaymentReceipt) tLObject);
        }
        if (pVar != null) {
            pVar.a1 = new rqa(lg2Var, (byte) 9);
            e Q = LaunchActivity.Q();
            if (Q == 0) {
                return;
            }
            if (ul.u1(Q)) {
                ?? obj = new Object();
                obj.a = true;
                Q.showAsSheet(pVar, obj);
                return;
            }
            Q.presentFragment(pVar);
            return;
        }
        lg2Var.a(Boolean.FALSE, "UNKNOWN_RESPONSE");
    }

    private final void c() {
        x4b x4bVar = (x4b) this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        gz4 gz4Var = (gz4) this.d;
        TLObject tLObject = (TLObject) this.e;
        TLRPC.TL_inputInvoiceStars tL_inputInvoiceStars = (TLRPC.TL_inputInvoiceStars) this.f;
        if (tL_error != null) {
            gz4Var.a(Boolean.FALSE, tL_error.text);
            return;
        }
        p pVar = null;
        if (tLObject instanceof TLRPC.PaymentForm) {
            TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject;
            paymentForm.invoice.recurring = true;
            qh7.s1(x4bVar.a).k4(paymentForm.users, false);
            pVar = new p(paymentForm, tL_inputInvoiceStars, null);
        } else if (tLObject instanceof TLRPC.PaymentReceipt) {
            pVar = new p((TLRPC.PaymentReceipt) tLObject);
        }
        if (pVar != null) {
            pVar.a1 = new rqa(gz4Var, (byte) 8);
            e Q = LaunchActivity.Q();
            if (Q == 0) {
                return;
            }
            if (ul.u1(Q)) {
                ?? obj = new Object();
                obj.a = true;
                Q.showAsSheet(pVar, obj);
                return;
            }
            Q.presentFragment(pVar);
            return;
        }
        gz4Var.a(Boolean.FALSE, "UNKNOWN_RESPONSE");
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rv7.run():void");
    }

    public rv7(xv7 xv7Var, ArrayList arrayList, qm6 qm6Var, ArrayList arrayList2, Collection collection) {
        this.a = (byte) 0;
        this.b = xv7Var;
        this.c = arrayList;
        this.e = qm6Var;
        this.d = arrayList2;
        this.f = collection;
    }

    public rv7(d89 d89Var, TLObject tLObject, ArrayList arrayList, TLRPC.TL_messages_sendQuickReplyMessages tL_messages_sendQuickReplyMessages, TLRPC.TL_error tL_error) {
        this.a = (byte) 16;
        this.b = d89Var;
        this.d = tLObject;
        this.c = arrayList;
        this.e = tL_messages_sendQuickReplyMessages;
        this.f = tL_error;
    }

    public rv7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }
}
