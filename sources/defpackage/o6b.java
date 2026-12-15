package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class o6b implements xmc {
    public final d7b a;
    public final long b;
    public final boolean[] c;
    public final xmc d;
    public final Context e;
    public final yxb f;
    public final boolean g;
    public final String h;
    public final ab7 i;
    public final TLRPC.InputInvoice j;
    public final TLRPC.TL_payments_paymentFormStars k;
    public final int l;
    public final long m;

    public o6b(d7b d7bVar, long j, boolean[] zArr, xmc xmcVar, Context context, yxb yxbVar, boolean z, String str, ab7 ab7Var, TLRPC.InputInvoice inputInvoice, TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars, int i, long j2) {
        this.a = d7bVar;
        this.b = j;
        this.c = zArr;
        this.d = xmcVar;
        this.e = context;
        this.f = yxbVar;
        this.g = z;
        this.h = str;
        this.i = ab7Var;
        this.j = inputInvoice;
        this.k = tL_payments_paymentFormStars;
        this.l = i;
        this.m = j2;
    }

    @Override
    public final void a(Object obj) {
        xmc xmcVar = (xmc) obj;
        d7b d7bVar = this.a;
        long j = d7bVar.f.amount;
        long j2 = this.b;
        int i = (j > j2 ? 1 : (j == j2 ? 0 : -1));
        boolean[] zArr = this.c;
        xmc xmcVar2 = this.d;
        ab7 ab7Var = this.i;
        TLRPC.InputInvoice inputInvoice = this.j;
        TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars = this.k;
        int i2 = this.l;
        if (i < 0) {
            boolean j5 = lj7.s1(d7bVar.a).j5();
            Context context = this.e;
            yxb yxbVar = this.f;
            int i3 = 0;
            if (!j5) {
                if (xmcVar != null) {
                    xmcVar.a(Boolean.FALSE);
                }
                if (!zArr[0] && xmcVar2 != null) {
                    xmcVar2.a("cancelled");
                    zArr[0] = true;
                }
                d7b.d0(context, yxbVar);
                return;
            }
            boolean[] zArr2 = {false};
            if (this.g) {
                i3 = 9;
            }
            y8b y8bVar = new y8b(context, yxbVar, j2, i3, this.h, new gz1(d7bVar, zArr2, ab7Var, inputInvoice, tL_payments_paymentFormStars, zArr, i2, xmcVar2, xmcVar), this.m);
            y8bVar.setOnDismissListener(new vv0(d7bVar, xmcVar, zArr2, zArr, xmcVar2, (byte) 3));
            y8bVar.show();
            return;
        }
        d7bVar.Y(ab7Var, inputInvoice, tL_payments_paymentFormStars, new n5b(d7bVar, i2, xmcVar, zArr, xmcVar2));
    }
}
