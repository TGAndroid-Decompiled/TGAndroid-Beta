package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.voip.GroupCallMessage;
import org.telegram.messenger.voip.GroupCallMessagesController;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class fm5 implements RequestDelegate {
    public final byte a = 1;
    public final long b;
    public final long c;
    public final Object d;
    public final Object e;
    public final Object f;

    public fm5(geb gebVar, TLRPC.TL_inputInvoiceStarGiftTransfer tL_inputInvoiceStarGiftTransfer, long j, long j2, qhe qheVar) {
        this.d = gebVar;
        this.e = tL_inputInvoiceStarGiftTransfer;
        this.b = j;
        this.c = j2;
        this.f = qheVar;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                ((GroupCallMessagesController) obj3).lambda$sendCallMessage$6((em5) obj2, (GroupCallMessage) obj, this.b, this.c, tLObject, tL_error);
                return;
            default:
                final geb gebVar = (geb) obj3;
                final TLRPC.TL_inputInvoiceStarGiftTransfer tL_inputInvoiceStarGiftTransfer = (TLRPC.TL_inputInvoiceStarGiftTransfer) obj2;
                final qhe qheVar = (qhe) obj;
                final long j = this.b;
                final long j2 = this.c;
                an.h3(new Runnable() {
                    @Override
                    public final void run() {
                        TLObject tLObject2 = tLObject;
                        boolean z = tLObject2 instanceof TLRPC.PaymentForm;
                        geb gebVar2 = geb.this;
                        qhe qheVar2 = qheVar;
                        if (z) {
                            TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject2;
                            int i = 0;
                            kq7.w1(gebVar2.a).q4(paymentForm.users, false);
                            ?? tLMethod = new TLMethod();
                            tLMethod.form_id = paymentForm.form_id;
                            tLMethod.invoice = tL_inputInvoiceStarGiftTransfer;
                            ArrayList<u5c> arrayList = paymentForm.invoice.prices;
                            int size = arrayList.size();
                            long j3 = 0;
                            while (i < size) {
                                u5c u5cVar = arrayList.get(i);
                                i++;
                                j3 += u5cVar.amount;
                            }
                            ConnectionsManager.getInstance(gebVar2.a).sendRequest(tLMethod, new sab(gebVar2, j, j2, qheVar2, j3));
                            return;
                        }
                        TLRPC.TL_error tL_error2 = tL_error;
                        qheVar2.a(tL_error2);
                        q51 Z = gebVar2.j().Z(tL_error2);
                        Z.u = true;
                        Z.j();
                    }
                });
                return;
        }
    }

    public fm5(GroupCallMessagesController groupCallMessagesController, em5 em5Var, GroupCallMessage groupCallMessage, long j, long j2) {
        this.d = groupCallMessagesController;
        this.e = em5Var;
        this.f = groupCallMessage;
        this.b = j;
        this.c = j2;
    }
}
