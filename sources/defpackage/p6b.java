package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class p6b implements zmc {
    public final e7b a;
    public final long b;
    public final boolean[] c;
    public final zmc d;
    public final Context e;
    public final ayb f;
    public final boolean g;
    public final String h;
    public final bb7 i;
    public final TLRPC.InputInvoice j;
    public final TLRPC.TL_payments_paymentFormStars k;
    public final int l;
    public final long m;

    public p6b(e7b e7bVar, long j, boolean[] zArr, zmc zmcVar, Context context, ayb aybVar, boolean z, String str, bb7 bb7Var, TLRPC.InputInvoice inputInvoice, TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars, int i, long j2) {
        this.a = e7bVar;
        this.b = j;
        this.c = zArr;
        this.d = zmcVar;
        this.e = context;
        this.f = aybVar;
        this.g = z;
        this.h = str;
        this.i = bb7Var;
        this.j = inputInvoice;
        this.k = tL_payments_paymentFormStars;
        this.l = i;
        this.m = j2;
    }

    @Override
    public final void a(Object obj) {
        zmc zmcVar = (zmc) obj;
        e7b e7bVar = this.a;
        long j = e7bVar.f.amount;
        long j2 = this.b;
        int i = (j > j2 ? 1 : (j == j2 ? 0 : -1));
        boolean[] zArr = this.c;
        zmc zmcVar2 = this.d;
        bb7 bb7Var = this.i;
        TLRPC.InputInvoice inputInvoice = this.j;
        TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars = this.k;
        int i2 = this.l;
        if (i < 0) {
            boolean j5 = mj7.s1(e7bVar.a).j5();
            Context context = this.e;
            ayb aybVar = this.f;
            int i3 = 0;
            if (!j5) {
                if (zmcVar != null) {
                    zmcVar.a(Boolean.FALSE);
                }
                if (!zArr[0] && zmcVar2 != null) {
                    zmcVar2.a("cancelled");
                    zArr[0] = true;
                }
                e7b.d0(context, aybVar);
                return;
            }
            boolean[] zArr2 = {false};
            if (this.g) {
                i3 = 9;
            }
            z8b z8bVar = new z8b(context, aybVar, j2, i3, this.h, new gz1(e7bVar, zArr2, bb7Var, inputInvoice, tL_payments_paymentFormStars, zArr, i2, zmcVar2, zmcVar), this.m);
            z8bVar.setOnDismissListener(new vv0(e7bVar, zmcVar, zArr2, zArr, zmcVar2, (byte) 3));
            z8bVar.show();
            return;
        }
        e7bVar.Y(bb7Var, inputInvoice, tL_payments_paymentFormStars, new o5b(e7bVar, i2, zmcVar, zArr, zmcVar2));
    }
}
