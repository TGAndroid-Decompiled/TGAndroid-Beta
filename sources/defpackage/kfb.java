package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class kfb implements cxc {
    public final zfb a;
    public final long b;
    public final boolean[] c;
    public final cxc d;
    public final Context e;
    public final z6c f;
    public final boolean g;
    public final String h;
    public final qh7 i;
    public final TLRPC.InputInvoice j;
    public final TLRPC.TL_payments_paymentFormStars k;
    public final int l;
    public final long m;

    public kfb(zfb zfbVar, long j, boolean[] zArr, cxc cxcVar, Context context, z6c z6cVar, boolean z, String str, qh7 qh7Var, TLRPC.InputInvoice inputInvoice, TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars, int i, long j2) {
        this.a = zfbVar;
        this.b = j;
        this.c = zArr;
        this.d = cxcVar;
        this.e = context;
        this.f = z6cVar;
        this.g = z;
        this.h = str;
        this.i = qh7Var;
        this.j = inputInvoice;
        this.k = tL_payments_paymentFormStars;
        this.l = i;
        this.m = j2;
    }

    @Override
    public final void a(Object obj) {
        cxc cxcVar = (cxc) obj;
        zfb zfbVar = this.a;
        long j = zfbVar.f.amount;
        long j2 = this.b;
        int i = (j > j2 ? 1 : (j == j2 ? 0 : -1));
        boolean[] zArr = this.c;
        cxc cxcVar2 = this.d;
        qh7 qh7Var = this.i;
        TLRPC.InputInvoice inputInvoice = this.j;
        TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars = this.k;
        int i2 = this.l;
        if (i < 0) {
            boolean o5 = cq7.w1(zfbVar.a).o5();
            Context context = this.e;
            z6c z6cVar = this.f;
            int i3 = 0;
            if (!o5) {
                if (cxcVar != null) {
                    cxcVar.a(Boolean.FALSE);
                }
                if (!zArr[0] && cxcVar2 != null) {
                    cxcVar2.a("cancelled");
                    zArr[0] = true;
                }
                zfb.d0(context, z6cVar);
                return;
            }
            boolean[] zArr2 = {false};
            if (this.g) {
                i3 = 9;
            }
            thb thbVar = new thb(context, z6cVar, j2, i3, this.h, new e12(zfbVar, zArr2, qh7Var, inputInvoice, tL_payments_paymentFormStars, zArr, i2, cxcVar2, cxcVar), this.m);
            thbVar.setOnDismissListener(new hx0(zfbVar, cxcVar, zArr2, zArr, cxcVar2, (byte) 3));
            thbVar.show();
            return;
        }
        zfbVar.Y(qh7Var, inputInvoice, tL_payments_paymentFormStars, new ieb(zfbVar, i2, cxcVar, zArr, cxcVar2));
    }
}
