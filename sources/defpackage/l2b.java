package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class l2b implements qic {
    public final c3b a;
    public final long b;
    public final boolean[] c;
    public final qic d;
    public final Context e;
    public final stb f;
    public final boolean g;
    public final String h;
    public final u87 i;
    public final TLRPC.InputInvoice j;
    public final TLRPC.TL_payments_paymentFormStars k;
    public final int l;
    public final long m;

    public l2b(c3b c3bVar, long j, boolean[] zArr, qic qicVar, Context context, stb stbVar, boolean z, String str, u87 u87Var, TLRPC.InputInvoice inputInvoice, TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars, int i, long j2) {
        this.a = c3bVar;
        this.b = j;
        this.c = zArr;
        this.d = qicVar;
        this.e = context;
        this.f = stbVar;
        this.g = z;
        this.h = str;
        this.i = u87Var;
        this.j = inputInvoice;
        this.k = tL_payments_paymentFormStars;
        this.l = i;
        this.m = j2;
    }

    @Override
    public final void a(Object obj) {
        qic qicVar = (qic) obj;
        c3b c3bVar = this.a;
        long j = c3bVar.f.amount;
        long j2 = this.b;
        int i = (j > j2 ? 1 : (j == j2 ? 0 : -1));
        boolean[] zArr = this.c;
        qic qicVar2 = this.d;
        u87 u87Var = this.i;
        TLRPC.InputInvoice inputInvoice = this.j;
        TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars = this.k;
        int i2 = this.l;
        if (i < 0) {
            boolean j5 = ah7.s1(c3bVar.a).j5();
            Context context = this.e;
            stb stbVar = this.f;
            int i3 = 0;
            if (!j5) {
                if (qicVar != null) {
                    qicVar.a(Boolean.FALSE);
                }
                if (!zArr[0] && qicVar2 != null) {
                    qicVar2.a("cancelled");
                    zArr[0] = true;
                }
                c3b.d0(context, stbVar);
                return;
            }
            boolean[] zArr2 = {false};
            if (this.g) {
                i3 = 9;
            }
            v4b v4bVar = new v4b(context, stbVar, j2, i3, this.h, new cz1(c3bVar, zArr2, u87Var, inputInvoice, tL_payments_paymentFormStars, zArr, i2, qicVar2, qicVar), this.m);
            v4bVar.setOnDismissListener(new lv0(c3bVar, qicVar, zArr2, zArr, qicVar2, (byte) 3));
            v4bVar.show();
            return;
        }
        c3bVar.Y(u87Var, inputInvoice, tL_payments_paymentFormStars, new l1b(c3bVar, i2, qicVar, zArr, qicVar2));
    }
}
