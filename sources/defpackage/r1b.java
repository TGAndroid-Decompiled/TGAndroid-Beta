package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class r1b implements shc {
    public final i2b a;
    public final long b;
    public final boolean[] c;
    public final shc d;
    public final Context e;
    public final ysb f;
    public final boolean g;
    public final String h;
    public final a87 i;
    public final TLRPC.InputInvoice j;
    public final TLRPC.TL_payments_paymentFormStars k;
    public final int l;
    public final long m;

    public r1b(i2b i2bVar, long j, boolean[] zArr, shc shcVar, Context context, ysb ysbVar, boolean z, String str, a87 a87Var, TLRPC.InputInvoice inputInvoice, TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars, int i, long j2) {
        this.a = i2bVar;
        this.b = j;
        this.c = zArr;
        this.d = shcVar;
        this.e = context;
        this.f = ysbVar;
        this.g = z;
        this.h = str;
        this.i = a87Var;
        this.j = inputInvoice;
        this.k = tL_payments_paymentFormStars;
        this.l = i;
        this.m = j2;
    }

    @Override
    public final void a(Object obj) {
        shc shcVar = (shc) obj;
        i2b i2bVar = this.a;
        long j = i2bVar.f.amount;
        long j2 = this.b;
        int i = (j > j2 ? 1 : (j == j2 ? 0 : -1));
        boolean[] zArr = this.c;
        shc shcVar2 = this.d;
        a87 a87Var = this.i;
        TLRPC.InputInvoice inputInvoice = this.j;
        TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars = this.k;
        int i2 = this.l;
        if (i < 0) {
            boolean i5 = fg7.s1(i2bVar.a).i5();
            Context context = this.e;
            ysb ysbVar = this.f;
            int i3 = 0;
            if (!i5) {
                if (shcVar != null) {
                    shcVar.a(Boolean.FALSE);
                }
                if (!zArr[0] && shcVar2 != null) {
                    shcVar2.a("cancelled");
                    zArr[0] = true;
                }
                i2b.d0(context, ysbVar);
                return;
            }
            boolean[] zArr2 = {false};
            if (this.g) {
                i3 = 9;
            }
            b4b b4bVar = new b4b(context, ysbVar, j2, i3, this.h, new oy1(i2bVar, zArr2, a87Var, inputInvoice, tL_payments_paymentFormStars, zArr, i2, shcVar2, shcVar), this.m);
            b4bVar.setOnDismissListener(new yu0(i2bVar, shcVar, zArr2, zArr, shcVar2, (byte) 3));
            b4bVar.show();
            return;
        }
        i2bVar.Y(a87Var, inputInvoice, tL_payments_paymentFormStars, new r0b(i2bVar, i2, shcVar, zArr, shcVar2));
    }
}
