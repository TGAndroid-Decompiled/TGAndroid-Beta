package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class n0b implements ngc {
    public final e1b a;
    public final long b;
    public final boolean[] c;
    public final ngc d;
    public final Context e;
    public final trb f;
    public final boolean g;
    public final String h;
    public final a77 i;
    public final TLRPC.InputInvoice j;
    public final TLRPC.TL_payments_paymentFormStars k;
    public final int l;
    public final long m;

    public n0b(e1b e1bVar, long j, boolean[] zArr, ngc ngcVar, Context context, trb trbVar, boolean z, String str, a77 a77Var, TLRPC.InputInvoice inputInvoice, TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars, int i, long j2) {
        this.a = e1bVar;
        this.b = j;
        this.c = zArr;
        this.d = ngcVar;
        this.e = context;
        this.f = trbVar;
        this.g = z;
        this.h = str;
        this.i = a77Var;
        this.j = inputInvoice;
        this.k = tL_payments_paymentFormStars;
        this.l = i;
        this.m = j2;
    }

    @Override
    public final void a(Object obj) {
        ngc ngcVar = (ngc) obj;
        e1b e1bVar = this.a;
        long j = e1bVar.f.amount;
        long j2 = this.b;
        int i = (j > j2 ? 1 : (j == j2 ? 0 : -1));
        boolean[] zArr = this.c;
        ngc ngcVar2 = this.d;
        a77 a77Var = this.i;
        TLRPC.InputInvoice inputInvoice = this.j;
        TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars = this.k;
        int i2 = this.l;
        if (i < 0) {
            boolean i5 = ef7.s1(e1bVar.a).i5();
            Context context = this.e;
            trb trbVar = this.f;
            int i3 = 0;
            if (!i5) {
                if (ngcVar != null) {
                    ngcVar.a(Boolean.FALSE);
                }
                if (!zArr[0] && ngcVar2 != null) {
                    ngcVar2.a("cancelled");
                    zArr[0] = true;
                }
                e1b.d0(context, trbVar);
                return;
            }
            boolean[] zArr2 = {false};
            if (this.g) {
                i3 = 9;
            }
            x2b x2bVar = new x2b(context, trbVar, j2, i3, this.h, new cy1(e1bVar, zArr2, a77Var, inputInvoice, tL_payments_paymentFormStars, zArr, i2, ngcVar2, ngcVar), this.m);
            x2bVar.setOnDismissListener(new mu0(e1bVar, ngcVar, zArr2, zArr, ngcVar2, (byte) 3));
            x2bVar.show();
            return;
        }
        e1bVar.Y(a77Var, inputInvoice, tL_payments_paymentFormStars, new nza(e1bVar, i2, ngcVar, zArr, ngcVar2));
    }
}
