package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class l8b implements cqc {
    public final a9b a;
    public final long b;
    public final boolean[] c;
    public final cqc d;
    public final Context e;
    public final k0c f;
    public final boolean g;
    public final String h;
    public final fc7 i;
    public final TLRPC.InputInvoice j;
    public final TLRPC.TL_payments_paymentFormStars k;
    public final int l;
    public final long m;

    public l8b(a9b a9bVar, long j, boolean[] zArr, cqc cqcVar, Context context, k0c k0cVar, boolean z, String str, fc7 fc7Var, TLRPC.InputInvoice inputInvoice, TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars, int i, long j2) {
        this.a = a9bVar;
        this.b = j;
        this.c = zArr;
        this.d = cqcVar;
        this.e = context;
        this.f = k0cVar;
        this.g = z;
        this.h = str;
        this.i = fc7Var;
        this.j = inputInvoice;
        this.k = tL_payments_paymentFormStars;
        this.l = i;
        this.m = j2;
    }

    @Override
    public final void a(Object obj) {
        cqc cqcVar = (cqc) obj;
        a9b a9bVar = this.a;
        long j = a9bVar.f.amount;
        long j2 = this.b;
        int i = (j > j2 ? 1 : (j == j2 ? 0 : -1));
        boolean[] zArr = this.c;
        cqc cqcVar2 = this.d;
        fc7 fc7Var = this.i;
        TLRPC.InputInvoice inputInvoice = this.j;
        TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars = this.k;
        int i2 = this.l;
        if (i < 0) {
            boolean l5 = pk7.u1(a9bVar.a).l5();
            Context context = this.e;
            k0c k0cVar = this.f;
            int i3 = 0;
            if (!l5) {
                if (cqcVar != null) {
                    cqcVar.a(Boolean.FALSE);
                }
                if (!zArr[0] && cqcVar2 != null) {
                    cqcVar2.a("cancelled");
                    zArr[0] = true;
                }
                a9b.d0(context, k0cVar);
                return;
            }
            boolean[] zArr2 = {false};
            if (this.g) {
                i3 = 9;
            }
            uab uabVar = new uab(context, k0cVar, j2, i3, this.h, new zy1(a9bVar, zArr2, fc7Var, inputInvoice, tL_payments_paymentFormStars, zArr, i2, cqcVar2, cqcVar), this.m);
            uabVar.setOnDismissListener(new rv0(a9bVar, cqcVar, zArr2, zArr, cqcVar2, (byte) 3));
            uabVar.show();
            return;
        }
        a9bVar.Y(fc7Var, inputInvoice, tL_payments_paymentFormStars, new k7b(a9bVar, i2, cqcVar, zArr, cqcVar2));
    }
}
