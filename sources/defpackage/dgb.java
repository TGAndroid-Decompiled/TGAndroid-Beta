package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class dgb implements qhe {
    public final sgb a;
    public final long b;
    public final boolean[] c;
    public final qhe d;
    public final Context e;
    public final krd f;
    public final boolean g;
    public final String h;
    public final vh7 i;
    public final TLRPC.InputInvoice j;
    public final TLRPC.TL_payments_paymentFormStars k;
    public final int l;
    public final long m;

    public dgb(sgb sgbVar, long j, boolean[] zArr, qhe qheVar, Context context, krd krdVar, boolean z, String str, vh7 vh7Var, TLRPC.InputInvoice inputInvoice, TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars, int i, long j2) {
        this.a = sgbVar;
        this.b = j;
        this.c = zArr;
        this.d = qheVar;
        this.e = context;
        this.f = krdVar;
        this.g = z;
        this.h = str;
        this.i = vh7Var;
        this.j = inputInvoice;
        this.k = tL_payments_paymentFormStars;
        this.l = i;
        this.m = j2;
    }

    @Override
    public final void a(Object obj) {
        qhe qheVar = (qhe) obj;
        sgb sgbVar = this.a;
        long j = sgbVar.f.amount;
        long j2 = this.b;
        int i = (j > j2 ? 1 : (j == j2 ? 0 : -1));
        boolean[] zArr = this.c;
        qhe qheVar2 = this.d;
        vh7 vh7Var = this.i;
        TLRPC.InputInvoice inputInvoice = this.j;
        TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars = this.k;
        int i2 = this.l;
        if (i < 0) {
            boolean p5 = kq7.w1(sgbVar.a).p5();
            Context context = this.e;
            krd krdVar = this.f;
            int i3 = 0;
            if (!p5) {
                if (qheVar != null) {
                    qheVar.a(Boolean.FALSE);
                }
                if (!zArr[0] && qheVar2 != null) {
                    qheVar2.a("cancelled");
                    zArr[0] = true;
                }
                sgb.d0(context, krdVar);
                return;
            }
            boolean[] zArr2 = {false};
            if (this.g) {
                i3 = 9;
            }
            lib libVar = new lib(context, krdVar, j2, i3, this.h, new z02(sgbVar, zArr2, vh7Var, inputInvoice, tL_payments_paymentFormStars, zArr, i2, qheVar2, qheVar), this.m);
            libVar.setOnDismissListener(new dx0(sgbVar, qheVar, zArr2, zArr, qheVar2, (byte) 3));
            libVar.show();
            return;
        }
        sgbVar.Y(vh7Var, inputInvoice, tL_payments_paymentFormStars, new bfb(sgbVar, i2, qheVar, zArr, qheVar2));
    }
}
