package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class jgb implements kyc {
    public final ygb a;
    public final long b;
    public final boolean[] c;
    public final kyc d;
    public final Context e;
    public final h8c f;
    public final boolean g;
    public final String h;
    public final fi7 i;
    public final TLRPC.InputInvoice j;
    public final TLRPC.TL_payments_paymentFormStars k;
    public final int l;
    public final long m;

    public jgb(ygb ygbVar, long j, boolean[] zArr, kyc kycVar, Context context, h8c h8cVar, boolean z, String str, fi7 fi7Var, TLRPC.InputInvoice inputInvoice, TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars, int i, long j2) {
        this.a = ygbVar;
        this.b = j;
        this.c = zArr;
        this.d = kycVar;
        this.e = context;
        this.f = h8cVar;
        this.g = z;
        this.h = str;
        this.i = fi7Var;
        this.j = inputInvoice;
        this.k = tL_payments_paymentFormStars;
        this.l = i;
        this.m = j2;
    }

    @Override
    public final void a(Object obj) {
        kyc kycVar = (kyc) obj;
        ygb ygbVar = this.a;
        long j = ygbVar.f.amount;
        long j2 = this.b;
        int i = (j > j2 ? 1 : (j == j2 ? 0 : -1));
        boolean[] zArr = this.c;
        kyc kycVar2 = this.d;
        fi7 fi7Var = this.i;
        TLRPC.InputInvoice inputInvoice = this.j;
        TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars = this.k;
        int i2 = this.l;
        if (i < 0) {
            boolean n5 = pq7.v1(ygbVar.a).n5();
            Context context = this.e;
            h8c h8cVar = this.f;
            int i3 = 0;
            if (!n5) {
                if (kycVar != null) {
                    kycVar.a(Boolean.FALSE);
                }
                if (!zArr[0] && kycVar2 != null) {
                    kycVar2.a("cancelled");
                    zArr[0] = true;
                }
                ygb.d0(context, h8cVar);
                return;
            }
            boolean[] zArr2 = {false};
            if (this.g) {
                i3 = 9;
            }
            sib sibVar = new sib(context, h8cVar, j2, i3, this.h, new g12(ygbVar, zArr2, fi7Var, inputInvoice, tL_payments_paymentFormStars, zArr, i2, kycVar2, kycVar), this.m);
            sibVar.setOnDismissListener(new ix0(ygbVar, kycVar, zArr2, zArr, kycVar2, (byte) 3));
            sibVar.show();
            return;
        }
        ygbVar.Y(fi7Var, inputInvoice, tL_payments_paymentFormStars, new hfb(ygbVar, i2, kycVar, zArr, kycVar2));
    }
}
