package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class s1b implements vhc {
    public final j2b a;
    public final long b;
    public final boolean[] c;
    public final vhc d;
    public final Context e;
    public final atb f;
    public final boolean g;
    public final String h;
    public final z77 i;
    public final TLRPC.InputInvoice j;
    public final TLRPC.TL_payments_paymentFormStars k;
    public final int l;
    public final long m;

    public s1b(j2b j2bVar, long j, boolean[] zArr, vhc vhcVar, Context context, atb atbVar, boolean z, String str, z77 z77Var, TLRPC.InputInvoice inputInvoice, TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars, int i, long j2) {
        this.a = j2bVar;
        this.b = j;
        this.c = zArr;
        this.d = vhcVar;
        this.e = context;
        this.f = atbVar;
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
        vhc vhcVar = (vhc) obj;
        j2b j2bVar = this.a;
        long j = j2bVar.f.amount;
        long j2 = this.b;
        int i = (j > j2 ? 1 : (j == j2 ? 0 : -1));
        boolean[] zArr = this.c;
        vhc vhcVar2 = this.d;
        z77 z77Var = this.i;
        TLRPC.InputInvoice inputInvoice = this.j;
        TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars = this.k;
        int i2 = this.l;
        if (i < 0) {
            boolean i5 = fg7.s1(j2bVar.a).i5();
            Context context = this.e;
            atb atbVar = this.f;
            int i3 = 0;
            if (!i5) {
                if (vhcVar != null) {
                    vhcVar.a(Boolean.FALSE);
                }
                if (!zArr[0] && vhcVar2 != null) {
                    vhcVar2.a("cancelled");
                    zArr[0] = true;
                }
                j2b.d0(context, atbVar);
                return;
            }
            boolean[] zArr2 = {false};
            if (this.g) {
                i3 = 9;
            }
            c4b c4bVar = new c4b(context, atbVar, j2, i3, this.h, new oy1(j2bVar, zArr2, z77Var, inputInvoice, tL_payments_paymentFormStars, zArr, i2, vhcVar2, vhcVar), this.m);
            c4bVar.setOnDismissListener(new yu0(j2bVar, vhcVar, zArr2, zArr, vhcVar2, (byte) 3));
            c4bVar.show();
            return;
        }
        j2bVar.Y(z77Var, inputInvoice, tL_payments_paymentFormStars, new s0b(j2bVar, i2, vhcVar, zArr, vhcVar2));
    }
}
