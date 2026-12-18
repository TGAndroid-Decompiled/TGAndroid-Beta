package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class leb implements yvc {
    public final afb a;
    public final long b;
    public final boolean[] c;
    public final yvc d;
    public final Context e;
    public final f6c f;
    public final boolean g;
    public final String h;
    public final ug7 i;
    public final TLRPC.InputInvoice j;
    public final TLRPC.TL_payments_paymentFormStars k;
    public final int l;
    public final long m;

    public leb(afb afbVar, long j, boolean[] zArr, yvc yvcVar, Context context, f6c f6cVar, boolean z, String str, ug7 ug7Var, TLRPC.InputInvoice inputInvoice, TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars, int i, long j2) {
        this.a = afbVar;
        this.b = j;
        this.c = zArr;
        this.d = yvcVar;
        this.e = context;
        this.f = f6cVar;
        this.g = z;
        this.h = str;
        this.i = ug7Var;
        this.j = inputInvoice;
        this.k = tL_payments_paymentFormStars;
        this.l = i;
        this.m = j2;
    }

    @Override
    public final void a(Object obj) {
        yvc yvcVar = (yvc) obj;
        afb afbVar = this.a;
        long j = afbVar.f.amount;
        long j2 = this.b;
        int i = (j > j2 ? 1 : (j == j2 ? 0 : -1));
        boolean[] zArr = this.c;
        yvc yvcVar2 = this.d;
        ug7 ug7Var = this.i;
        TLRPC.InputInvoice inputInvoice = this.j;
        TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars = this.k;
        int i2 = this.l;
        if (i < 0) {
            boolean j5 = ep7.s1(afbVar.a).j5();
            Context context = this.e;
            f6c f6cVar = this.f;
            int i3 = 0;
            if (!j5) {
                if (yvcVar != null) {
                    yvcVar.a(Boolean.FALSE);
                }
                if (!zArr[0] && yvcVar2 != null) {
                    yvcVar2.a("cancelled");
                    zArr[0] = true;
                }
                afb.d0(context, f6cVar);
                return;
            }
            boolean[] zArr2 = {false};
            if (this.g) {
                i3 = 9;
            }
            ugb ugbVar = new ugb(context, f6cVar, j2, i3, this.h, new i02(afbVar, zArr2, ug7Var, inputInvoice, tL_payments_paymentFormStars, zArr, i2, yvcVar2, yvcVar), this.m);
            ugbVar.setOnDismissListener(new jw0(afbVar, yvcVar, zArr2, zArr, yvcVar2, (byte) 3));
            ugbVar.show();
            return;
        }
        afbVar.Y(ug7Var, inputInvoice, tL_payments_paymentFormStars, new kdb(afbVar, i2, yvcVar, zArr, yvcVar2));
    }
}
