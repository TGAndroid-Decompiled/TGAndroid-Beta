package defpackage;

import android.content.Context;
import android.content.DialogInterface;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.p;
public final class ji implements DialogInterface.OnClickListener {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public ji(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    @Override
    public final void onClick(DialogInterface dialogInterface, int i) {
        int i2;
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                Context context = (Context) obj3;
                cb3 cb3Var = (cb3) obj2;
                ii iiVar = (ii) obj;
                int i3 = ((int[]) obj4)[i];
                if (i3 == 100) {
                    new sk(context, i3, cb3Var, iiVar).show();
                    return;
                } else {
                    iiVar.a(Integer.valueOf(i3), "");
                    return;
                }
            default:
                p pVar = (p) obj4;
                ArrayList arrayList = (ArrayList) obj2;
                ArrayList arrayList2 = (ArrayList) obj;
                nj8 nj8Var = new nj8(pVar, (Runnable) obj3);
                TLRPC.TL_paymentSavedCredentialsCard tL_paymentSavedCredentialsCard = pVar.C0;
                if (tL_paymentSavedCredentialsCard == null && pVar.B0 == null) {
                    i2 = 0;
                } else {
                    i2 = 1;
                }
                if ((tL_paymentSavedCredentialsCard == null && pVar.B0 == null) || i != 0) {
                    if (i >= i2 && i < arrayList.size() + i2) {
                        TLRPC.TL_paymentSavedCredentialsCard tL_paymentSavedCredentialsCard2 = (TLRPC.TL_paymentSavedCredentialsCard) arrayList.get(i - i2);
                        pVar.C0 = tL_paymentSavedCredentialsCard2;
                        nj8Var.c(null, tL_paymentSavedCredentialsCard2.title, true, null, tL_paymentSavedCredentialsCard2);
                        return;
                    } else if (i < arrayList2.size() - 1) {
                        p pVar2 = new p(pVar.f1, pVar.G0, pVar.R0, pVar.S0, 2, pVar.I0, pVar.K0, pVar.L0, null, pVar.B0, pVar.M0, pVar.Y0, null, pVar.v0, pVar.a1);
                        pVar2.g1 = pVar.g1;
                        pVar2.h1 = pVar.h1;
                        pVar2.J0 = pVar.G0.additional_methods.get((i - arrayList.size()) - i2);
                        pVar2.X = nj8Var;
                        pVar.presentFragment(pVar2);
                        return;
                    } else if (i == arrayList2.size() - 1) {
                        p pVar3 = new p(pVar.f1, pVar.G0, pVar.R0, pVar.S0, 2, pVar.I0, pVar.K0, pVar.L0, null, pVar.B0, pVar.M0, pVar.Y0, null, pVar.v0, pVar.a1);
                        pVar3.g1 = pVar.g1;
                        pVar3.h1 = pVar.h1;
                        pVar3.X = nj8Var;
                        pVar.presentFragment(pVar3);
                        return;
                    } else {
                        return;
                    }
                }
                return;
        }
    }
}
