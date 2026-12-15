package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class r6b implements cnc {
    public final g7b a;
    public final long b;
    public final boolean[] c;
    public final cnc d;
    public final Context e;
    public final cyb f;
    public final boolean g;
    public final String h;
    public final db7 i;
    public final TLRPC.InputInvoice j;
    public final TLRPC.TL_payments_paymentFormStars k;
    public final int l;
    public final long m;

    public r6b(g7b g7bVar, long j, boolean[] zArr, cnc cncVar, Context context, cyb cybVar, boolean z, String str, db7 db7Var, TLRPC.InputInvoice inputInvoice, TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars, int i, long j2) {
        this.a = g7bVar;
        this.b = j;
        this.c = zArr;
        this.d = cncVar;
        this.e = context;
        this.f = cybVar;
        this.g = z;
        this.h = str;
        this.i = db7Var;
        this.j = inputInvoice;
        this.k = tL_payments_paymentFormStars;
        this.l = i;
        this.m = j2;
    }

    @Override
    public final void a(Object obj) {
        cnc cncVar = (cnc) obj;
        g7b g7bVar = this.a;
        long j = g7bVar.f.amount;
        long j2 = this.b;
        int i = (j > j2 ? 1 : (j == j2 ? 0 : -1));
        boolean[] zArr = this.c;
        cnc cncVar2 = this.d;
        db7 db7Var = this.i;
        TLRPC.InputInvoice inputInvoice = this.j;
        TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars = this.k;
        int i2 = this.l;
        if (i < 0) {
            boolean j5 = oj7.s1(g7bVar.a).j5();
            Context context = this.e;
            cyb cybVar = this.f;
            int i3 = 0;
            if (!j5) {
                if (cncVar != null) {
                    cncVar.a(Boolean.FALSE);
                }
                if (!zArr[0] && cncVar2 != null) {
                    cncVar2.a("cancelled");
                    zArr[0] = true;
                }
                g7b.d0(context, cybVar);
                return;
            }
            boolean[] zArr2 = {false};
            if (this.g) {
                i3 = 9;
            }
            b9b b9bVar = new b9b(context, cybVar, j2, i3, this.h, new gz1(g7bVar, zArr2, db7Var, inputInvoice, tL_payments_paymentFormStars, zArr, i2, cncVar2, cncVar), this.m);
            b9bVar.setOnDismissListener(new vv0(g7bVar, cncVar, zArr2, zArr, cncVar2, (byte) 3));
            b9bVar.show();
            return;
        }
        g7bVar.Y(db7Var, inputInvoice, tL_payments_paymentFormStars, new q5b(g7bVar, i2, cncVar, zArr, cncVar2));
    }
}
