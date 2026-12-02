package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.voip.GroupCallMessage;
import org.telegram.messenger.voip.GroupCallMessagesController;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class ud5 implements RequestDelegate {
    public final byte a = 0;
    public final long b;
    public final long c;
    public final Object d;
    public final Object e;
    public final Object f;

    public ud5(q0b q0bVar, TLRPC.TL_inputInvoiceStarGiftTransfer tL_inputInvoiceStarGiftTransfer, long j, long j2, qic qicVar) {
        this.d = q0bVar;
        this.e = tL_inputInvoiceStarGiftTransfer;
        this.b = j;
        this.c = j2;
        this.f = qicVar;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                ((GroupCallMessagesController) obj3).lambda$sendCallMessage$6((td5) obj2, (GroupCallMessage) obj, this.b, this.c, tLObject, tL_error);
                return;
            default:
                final q0b q0bVar = (q0b) obj3;
                final TLRPC.TL_inputInvoiceStarGiftTransfer tL_inputInvoiceStarGiftTransfer = (TLRPC.TL_inputInvoiceStarGiftTransfer) obj2;
                final qic qicVar = (qic) obj;
                final long j = this.b;
                final long j2 = this.c;
                ol.d3(new Runnable() {
                    @Override
                    public final void run() {
                        TLObject tLObject2 = tLObject;
                        boolean z = tLObject2 instanceof TLRPC.PaymentForm;
                        q0b q0bVar2 = q0b.this;
                        qic qicVar2 = qicVar;
                        if (z) {
                            TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject2;
                            int i = 0;
                            zg7.s1(q0bVar2.a).i4(paymentForm.users, false);
                            TL_stars.TL_payments_sendStarsForm tL_payments_sendStarsForm = new TL_stars.TL_payments_sendStarsForm();
                            tL_payments_sendStarsForm.form_id = paymentForm.form_id;
                            tL_payments_sendStarsForm.invoice = tL_inputInvoiceStarGiftTransfer;
                            ArrayList<TLRPC.TL_labeledPrice> arrayList = paymentForm.invoice.prices;
                            int size = arrayList.size();
                            long j3 = 0;
                            while (i < size) {
                                TLRPC.TL_labeledPrice tL_labeledPrice = arrayList.get(i);
                                i++;
                                j3 += tL_labeledPrice.amount;
                            }
                            ConnectionsManager.getInstance(q0bVar2.a).sendRequest(tL_payments_sendStarsForm, new rxa(q0bVar2, j, j2, qicVar2, j3));
                            return;
                        }
                        TLRPC.TL_error tL_error2 = tL_error;
                        qicVar2.a(tL_error2);
                        t31 Z = q0bVar2.j().Z(tL_error2);
                        Z.u = true;
                        Z.j();
                    }
                });
                return;
        }
    }

    public ud5(GroupCallMessagesController groupCallMessagesController, td5 td5Var, GroupCallMessage groupCallMessage, long j, long j2) {
        this.d = groupCallMessagesController;
        this.e = td5Var;
        this.f = groupCallMessage;
        this.b = j;
        this.c = j2;
    }
}
