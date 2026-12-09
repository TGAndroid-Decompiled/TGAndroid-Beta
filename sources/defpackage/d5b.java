package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class d5b implements glc {
    public final s5b a;
    public final long b;
    public final boolean[] c;
    public final glc d;
    public final Context e;
    public final iwb f;
    public final boolean g;
    public final String h;
    public final pa7 i;
    public final TLRPC.InputInvoice j;
    public final TLRPC.TL_payments_paymentFormStars k;
    public final int l;
    public final long m;

    public d5b(s5b s5bVar, long j, boolean[] zArr, glc glcVar, Context context, iwb iwbVar, boolean z, String str, pa7 pa7Var, TLRPC.InputInvoice inputInvoice, TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars, int i, long j2) {
        this.a = s5bVar;
        this.b = j;
        this.c = zArr;
        this.d = glcVar;
        this.e = context;
        this.f = iwbVar;
        this.g = z;
        this.h = str;
        this.i = pa7Var;
        this.j = inputInvoice;
        this.k = tL_payments_paymentFormStars;
        this.l = i;
        this.m = j2;
    }

    @Override
    public final void a(Object obj) {
        glc glcVar = (glc) obj;
        s5b s5bVar = this.a;
        long j = s5bVar.f.amount;
        long j2 = this.b;
        int i = (j > j2 ? 1 : (j == j2 ? 0 : -1));
        boolean[] zArr = this.c;
        glc glcVar2 = this.d;
        pa7 pa7Var = this.i;
        TLRPC.InputInvoice inputInvoice = this.j;
        TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars = this.k;
        int i2 = this.l;
        if (i < 0) {
            boolean j5 = xi7.s1(s5bVar.a).j5();
            Context context = this.e;
            iwb iwbVar = this.f;
            int i3 = 0;
            if (!j5) {
                if (glcVar != null) {
                    glcVar.a(Boolean.FALSE);
                }
                if (!zArr[0] && glcVar2 != null) {
                    glcVar2.a("cancelled");
                    zArr[0] = true;
                }
                s5b.d0(context, iwbVar);
                return;
            }
            boolean[] zArr2 = {false};
            if (this.g) {
                i3 = 9;
            }
            m7b m7bVar = new m7b(context, iwbVar, j2, i3, this.h, new lz1(s5bVar, zArr2, pa7Var, inputInvoice, tL_payments_paymentFormStars, zArr, i2, glcVar2, glcVar), this.m);
            m7bVar.setOnDismissListener(new vv0(s5bVar, glcVar, zArr2, zArr, glcVar2, (byte) 3));
            m7bVar.show();
            return;
        }
        s5bVar.Y(pa7Var, inputInvoice, tL_payments_paymentFormStars, new c4b(s5bVar, i2, glcVar, zArr, glcVar2));
    }
}
