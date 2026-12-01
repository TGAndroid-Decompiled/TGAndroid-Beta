package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class o1b implements phc {
    public final f2b a;
    public final long b;
    public final boolean[] c;
    public final phc d;
    public final Context e;
    public final vsb f;
    public final boolean g;
    public final String h;
    public final z77 i;
    public final TLRPC.InputInvoice j;
    public final TLRPC.TL_payments_paymentFormStars k;
    public final int l;
    public final long m;

    public o1b(f2b f2bVar, long j, boolean[] zArr, phc phcVar, Context context, vsb vsbVar, boolean z, String str, z77 z77Var, TLRPC.InputInvoice inputInvoice, TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars, int i, long j2) {
        this.a = f2bVar;
        this.b = j;
        this.c = zArr;
        this.d = phcVar;
        this.e = context;
        this.f = vsbVar;
        this.g = z;
        this.h = str;
        this.i = z77Var;
        this.j = inputInvoice;
        this.k = tL_payments_paymentFormStars;
        this.l = i;
        this.m = j2;
    }

    @Override
    public final void a(Object obj) {
        phc phcVar = (phc) obj;
        f2b f2bVar = this.a;
        long j = f2bVar.f.amount;
        long j2 = this.b;
        int i = (j > j2 ? 1 : (j == j2 ? 0 : -1));
        boolean[] zArr = this.c;
        phc phcVar2 = this.d;
        z77 z77Var = this.i;
        TLRPC.InputInvoice inputInvoice = this.j;
        TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars = this.k;
        int i2 = this.l;
        if (i < 0) {
            boolean i5 = fg7.s1(f2bVar.a).i5();
            Context context = this.e;
            vsb vsbVar = this.f;
            int i3 = 0;
            if (!i5) {
                if (phcVar != null) {
                    phcVar.a(Boolean.FALSE);
                }
                if (!zArr[0] && phcVar2 != null) {
                    phcVar2.a("cancelled");
                    zArr[0] = true;
                }
                f2b.d0(context, vsbVar);
                return;
            }
            boolean[] zArr2 = {false};
            if (this.g) {
                i3 = 9;
            }
            y3b y3bVar = new y3b(context, vsbVar, j2, i3, this.h, new oy1(f2bVar, zArr2, z77Var, inputInvoice, tL_payments_paymentFormStars, zArr, i2, phcVar2, phcVar), this.m);
            y3bVar.setOnDismissListener(new yu0(f2bVar, phcVar, zArr2, zArr, phcVar2, (byte) 3));
            y3bVar.show();
            return;
        }
        f2bVar.Y(z77Var, inputInvoice, tL_payments_paymentFormStars, new o0b(f2bVar, i2, phcVar, zArr, phcVar2));
    }
}
