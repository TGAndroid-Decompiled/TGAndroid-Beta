package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class k2b implements pic {
    public final b3b a;
    public final long b;
    public final boolean[] c;
    public final pic d;
    public final Context e;
    public final rtb f;
    public final boolean g;
    public final String h;
    public final s87 i;
    public final TLRPC.InputInvoice j;
    public final TLRPC.TL_payments_paymentFormStars k;
    public final int l;
    public final long m;

    public k2b(b3b b3bVar, long j, boolean[] zArr, pic picVar, Context context, rtb rtbVar, boolean z, String str, s87 s87Var, TLRPC.InputInvoice inputInvoice, TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars, int i, long j2) {
        this.a = b3bVar;
        this.b = j;
        this.c = zArr;
        this.d = picVar;
        this.e = context;
        this.f = rtbVar;
        this.g = z;
        this.h = str;
        this.i = s87Var;
        this.j = inputInvoice;
        this.k = tL_payments_paymentFormStars;
        this.l = i;
        this.m = j2;
    }

    @Override
    public final void a(Object obj) {
        pic picVar = (pic) obj;
        b3b b3bVar = this.a;
        long j = b3bVar.f.amount;
        long j2 = this.b;
        int i = (j > j2 ? 1 : (j == j2 ? 0 : -1));
        boolean[] zArr = this.c;
        pic picVar2 = this.d;
        s87 s87Var = this.i;
        TLRPC.InputInvoice inputInvoice = this.j;
        TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars = this.k;
        int i2 = this.l;
        if (i < 0) {
            boolean h5 = yg7.s1(b3bVar.a).h5();
            Context context = this.e;
            rtb rtbVar = this.f;
            int i3 = 0;
            if (!h5) {
                if (picVar != null) {
                    picVar.a(Boolean.FALSE);
                }
                if (!zArr[0] && picVar2 != null) {
                    picVar2.a("cancelled");
                    zArr[0] = true;
                }
                b3b.d0(context, rtbVar);
                return;
            }
            boolean[] zArr2 = {false};
            if (this.g) {
                i3 = 9;
            }
            u4b u4bVar = new u4b(context, rtbVar, j2, i3, this.h, new bz1(b3bVar, zArr2, s87Var, inputInvoice, tL_payments_paymentFormStars, zArr, i2, picVar2, picVar), this.m);
            u4bVar.setOnDismissListener(new kv0(b3bVar, picVar, zArr2, zArr, picVar2, (byte) 3));
            u4bVar.show();
            return;
        }
        b3bVar.Y(s87Var, inputInvoice, tL_payments_paymentFormStars, new k1b(b3bVar, i2, picVar, zArr, picVar2));
    }
}
