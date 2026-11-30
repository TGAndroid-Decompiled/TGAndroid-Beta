package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class gza implements gfc {
    public final wza a;
    public final long b;
    public final boolean[] c;
    public final gfc d;
    public final Context e;
    public final kqb f;
    public final boolean g;
    public final String h;
    public final y57 i;
    public final TLRPC.InputInvoice j;
    public final TLRPC.TL_payments_paymentFormStars k;
    public final int l;
    public final long m;

    public gza(wza wzaVar, long j, boolean[] zArr, gfc gfcVar, Context context, kqb kqbVar, boolean z, String str, y57 y57Var, TLRPC.InputInvoice inputInvoice, TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars, int i, long j2) {
        this.a = wzaVar;
        this.b = j;
        this.c = zArr;
        this.d = gfcVar;
        this.e = context;
        this.f = kqbVar;
        this.g = z;
        this.h = str;
        this.i = y57Var;
        this.j = inputInvoice;
        this.k = tL_payments_paymentFormStars;
        this.l = i;
        this.m = j2;
    }

    @Override
    public final void a(Object obj) {
        gfc gfcVar = (gfc) obj;
        wza wzaVar = this.a;
        long j = wzaVar.f.amount;
        long j2 = this.b;
        int i = (j > j2 ? 1 : (j == j2 ? 0 : -1));
        boolean[] zArr = this.c;
        gfc gfcVar2 = this.d;
        y57 y57Var = this.i;
        TLRPC.InputInvoice inputInvoice = this.j;
        TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars = this.k;
        int i2 = this.l;
        if (i < 0) {
            boolean i5 = ce7.s1(wzaVar.a).i5();
            Context context = this.e;
            kqb kqbVar = this.f;
            int i3 = 0;
            if (!i5) {
                if (gfcVar != null) {
                    gfcVar.a(Boolean.FALSE);
                }
                if (!zArr[0] && gfcVar2 != null) {
                    gfcVar2.a("cancelled");
                    zArr[0] = true;
                }
                wza.d0(context, kqbVar);
                return;
            }
            boolean[] zArr2 = {false};
            if (this.g) {
                i3 = 9;
            }
            r1b r1bVar = new r1b(context, kqbVar, j2, i3, this.h, new cy1(wzaVar, zArr2, y57Var, inputInvoice, tL_payments_paymentFormStars, zArr, i2, gfcVar2, gfcVar), this.m);
            r1bVar.setOnDismissListener(new mu0(wzaVar, gfcVar, zArr2, zArr, gfcVar2, (byte) 3));
            r1bVar.show();
            return;
        }
        wzaVar.Y(y57Var, inputInvoice, tL_payments_paymentFormStars, new gya(wzaVar, i2, gfcVar, zArr, gfcVar2));
    }
}
