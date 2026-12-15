package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class l6b implements qmc {
    public final a7b a;
    public final long b;
    public final boolean[] c;
    public final qmc d;
    public final Context e;
    public final rxb f;
    public final boolean g;
    public final String h;
    public final xa7 i;
    public final TLRPC.InputInvoice j;
    public final TLRPC.TL_payments_paymentFormStars k;
    public final int l;
    public final long m;

    public l6b(a7b a7bVar, long j, boolean[] zArr, qmc qmcVar, Context context, rxb rxbVar, boolean z, String str, xa7 xa7Var, TLRPC.InputInvoice inputInvoice, TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars, int i, long j2) {
        this.a = a7bVar;
        this.b = j;
        this.c = zArr;
        this.d = qmcVar;
        this.e = context;
        this.f = rxbVar;
        this.g = z;
        this.h = str;
        this.i = xa7Var;
        this.j = inputInvoice;
        this.k = tL_payments_paymentFormStars;
        this.l = i;
        this.m = j2;
    }

    @Override
    public final void a(Object obj) {
        qmc qmcVar = (qmc) obj;
        a7b a7bVar = this.a;
        long j = a7bVar.f.amount;
        long j2 = this.b;
        int i = (j > j2 ? 1 : (j == j2 ? 0 : -1));
        boolean[] zArr = this.c;
        qmc qmcVar2 = this.d;
        xa7 xa7Var = this.i;
        TLRPC.InputInvoice inputInvoice = this.j;
        TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars = this.k;
        int i2 = this.l;
        if (i < 0) {
            boolean j5 = ij7.s1(a7bVar.a).j5();
            Context context = this.e;
            rxb rxbVar = this.f;
            int i3 = 0;
            if (!j5) {
                if (qmcVar != null) {
                    qmcVar.a(Boolean.FALSE);
                }
                if (!zArr[0] && qmcVar2 != null) {
                    qmcVar2.a("cancelled");
                    zArr[0] = true;
                }
                a7b.d0(context, rxbVar);
                return;
            }
            boolean[] zArr2 = {false};
            if (this.g) {
                i3 = 9;
            }
            v8b v8bVar = new v8b(context, rxbVar, j2, i3, this.h, new gz1(a7bVar, zArr2, xa7Var, inputInvoice, tL_payments_paymentFormStars, zArr, i2, qmcVar2, qmcVar), this.m);
            v8bVar.setOnDismissListener(new vv0(a7bVar, qmcVar, zArr2, zArr, qmcVar2, (byte) 3));
            v8bVar.show();
            return;
        }
        a7bVar.Y(xa7Var, inputInvoice, tL_payments_paymentFormStars, new k5b(a7bVar, i2, qmcVar, zArr, qmcVar2));
    }
}
