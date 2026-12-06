package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class i4b implements mkc {
    public final x4b a;
    public final long b;
    public final boolean[] c;
    public final mkc d;
    public final Context e;
    public final nvb f;
    public final boolean g;
    public final String h;
    public final k97 i;
    public final TLRPC.InputInvoice j;
    public final TLRPC.TL_payments_paymentFormStars k;
    public final int l;
    public final long m;

    public i4b(x4b x4bVar, long j, boolean[] zArr, mkc mkcVar, Context context, nvb nvbVar, boolean z, String str, k97 k97Var, TLRPC.InputInvoice inputInvoice, TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars, int i, long j2) {
        this.a = x4bVar;
        this.b = j;
        this.c = zArr;
        this.d = mkcVar;
        this.e = context;
        this.f = nvbVar;
        this.g = z;
        this.h = str;
        this.i = k97Var;
        this.j = inputInvoice;
        this.k = tL_payments_paymentFormStars;
        this.l = i;
        this.m = j2;
    }

    @Override
    public final void a(Object obj) {
        mkc mkcVar = (mkc) obj;
        x4b x4bVar = this.a;
        long j = x4bVar.f.amount;
        long j2 = this.b;
        int i = (j > j2 ? 1 : (j == j2 ? 0 : -1));
        boolean[] zArr = this.c;
        mkc mkcVar2 = this.d;
        k97 k97Var = this.i;
        TLRPC.InputInvoice inputInvoice = this.j;
        TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars = this.k;
        int i2 = this.l;
        if (i < 0) {
            boolean j5 = qh7.s1(x4bVar.a).j5();
            Context context = this.e;
            nvb nvbVar = this.f;
            int i3 = 0;
            if (!j5) {
                if (mkcVar != null) {
                    mkcVar.a(Boolean.FALSE);
                }
                if (!zArr[0] && mkcVar2 != null) {
                    mkcVar2.a("cancelled");
                    zArr[0] = true;
                }
                x4b.d0(context, nvbVar);
                return;
            }
            boolean[] zArr2 = {false};
            if (this.g) {
                i3 = 9;
            }
            q6b q6bVar = new q6b(context, nvbVar, j2, i3, this.h, new gz1(x4bVar, zArr2, k97Var, inputInvoice, tL_payments_paymentFormStars, zArr, i2, mkcVar2, mkcVar), this.m);
            q6bVar.setOnDismissListener(new qv0(x4bVar, mkcVar, zArr2, zArr, mkcVar2, (byte) 3));
            q6bVar.show();
            return;
        }
        x4bVar.Y(k97Var, inputInvoice, tL_payments_paymentFormStars, new h3b(x4bVar, i2, mkcVar, zArr, mkcVar2));
    }
}
