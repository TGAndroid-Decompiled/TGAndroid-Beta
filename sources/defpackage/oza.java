package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class oza implements rfc {
    public final e0b a;
    public final long b;
    public final boolean[] c;
    public final rfc d;
    public final Context e;
    public final wqb f;
    public final boolean g;
    public final String h;
    public final s67 i;
    public final TLRPC.InputInvoice j;
    public final TLRPC.TL_payments_paymentFormStars k;
    public final int l;
    public final long m;

    public oza(e0b e0bVar, long j, boolean[] zArr, rfc rfcVar, Context context, wqb wqbVar, boolean z, String str, s67 s67Var, TLRPC.InputInvoice inputInvoice, TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars, int i, long j2) {
        this.a = e0bVar;
        this.b = j;
        this.c = zArr;
        this.d = rfcVar;
        this.e = context;
        this.f = wqbVar;
        this.g = z;
        this.h = str;
        this.i = s67Var;
        this.j = inputInvoice;
        this.k = tL_payments_paymentFormStars;
        this.l = i;
        this.m = j2;
    }

    @Override
    public final void a(Object obj) {
        rfc rfcVar = (rfc) obj;
        e0b e0bVar = this.a;
        long j = e0bVar.f.amount;
        long j2 = this.b;
        int i = (j > j2 ? 1 : (j == j2 ? 0 : -1));
        boolean[] zArr = this.c;
        rfc rfcVar2 = this.d;
        s67 s67Var = this.i;
        TLRPC.InputInvoice inputInvoice = this.j;
        TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars = this.k;
        int i2 = this.l;
        if (i < 0) {
            boolean j5 = ye7.t1(e0bVar.a).j5();
            Context context = this.e;
            wqb wqbVar = this.f;
            int i3 = 0;
            if (!j5) {
                if (rfcVar != null) {
                    rfcVar.a(Boolean.FALSE);
                }
                if (!zArr[0] && rfcVar2 != null) {
                    rfcVar2.a("cancelled");
                    zArr[0] = true;
                }
                e0b.d0(context, wqbVar);
                return;
            }
            boolean[] zArr2 = {false};
            if (this.g) {
                i3 = 9;
            }
            x1b x1bVar = new x1b(context, wqbVar, j2, i3, this.h, new az1(e0bVar, zArr2, s67Var, inputInvoice, tL_payments_paymentFormStars, zArr, i2, rfcVar2, rfcVar), this.m);
            x1bVar.setOnDismissListener(new mv0(e0bVar, rfcVar, zArr2, zArr, rfcVar2, (byte) 3));
            x1bVar.show();
            return;
        }
        e0bVar.Y(s67Var, inputInvoice, tL_payments_paymentFormStars, new nya(e0bVar, i2, rfcVar, zArr, rfcVar2));
    }
}
