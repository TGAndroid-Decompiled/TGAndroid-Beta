package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;
public final class dw7 implements yjf {
    public final byte a = 1;
    public final Context b;
    public final int c;
    public final wue d;
    public final Object e;
    public final TLObject f;
    public final Object g;
    public final Object h;

    public dw7(Context context, int i, idc idcVar, erd erdVar, t75 t75Var, wue wueVar, j41 j41Var) {
        this.b = context;
        this.c = i;
        this.e = idcVar;
        this.f = erdVar;
        this.g = t75Var;
        this.d = wueVar;
        this.h = j41Var;
    }

    @Override
    public final void a(Object obj) {
        byte b;
        String a0;
        String M0;
        byte b2 = this.a;
        Object obj2 = this.h;
        Object obj3 = this.g;
        TLObject tLObject = this.f;
        Object obj4 = this.e;
        switch (b2) {
            case 0:
                String str = (String) obj;
                bf bfVar = new bf(3, null, this.b);
                bfVar.r(200L);
                ?? tLMethod = new TLMethod();
                ((String[]) obj4)[0] = str;
                tLMethod.match_code = str;
                tLMethod.url = ((fee) tLObject).url;
                ConnectionsManager.getInstance(this.c).sendRequestTyped(tLMethod, new mc((byte) 0), new tv0(bfVar, (y85) obj3, (String) obj2, this.d, (byte) 14));
                return;
            default:
                final idc idcVar = (idc) obj4;
                erd erdVar = (erd) tLObject;
                final t75 t75Var = (t75) obj3;
                final j41 j41Var = (j41) obj2;
                final long longValue = ((Long) obj).longValue();
                long j = erdVar.fine;
                if (j <= 0) {
                    j = 0;
                }
                long max = Math.max(0L, idcVar.amount - j);
                int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                if (i > 0) {
                    b = 0;
                    a0 = rf6.a0(null, null, 2131749411, mz7.n(j), mz7.n(max));
                } else {
                    b = 0;
                    a0 = rf6.a0(null, null, 2131749409, mz7.n(max));
                }
                SpannableStringBuilder X2 = pm.X2(a0);
                if (i > 0) {
                    String n = mz7.n(j);
                    Object[] objArr = new Object[1];
                    objArr[b] = n;
                    M0 = rf6.a0(null, null, 2131749410, objArr);
                } else {
                    M0 = rf6.M0(2131749413, null);
                }
                ?? tLObject2 = new TLObject();
                tLObject2.offer_address = idcVar.offer_address;
                int i2 = tLObject2.flags;
                tLObject2.flags = i2 | 2;
                tLObject2.price = idcVar.amount;
                tLObject2.refund_amount = max;
                long j2 = erdVar.fine;
                if (j2 > 0) {
                    tLObject2.flags = i2 | 6;
                    tLObject2.fine = j2;
                }
                fwc fwcVar = idcVar.gift;
                t75Var.h = tLObject2;
                t75Var.i = fwcVar;
                final long j3 = idcVar.offer_id;
                final boolean[] zArr = new boolean[1];
                uy7.j(j3, Long.MAX_VALUE);
                final wue wueVar = this.d;
                final Context context = this.b;
                byte b3 = b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(b3, wueVar, context);
                py7 py7Var = new py7(zArr, j3, b3);
                bf bfVar2 = alertDialog$Builder.a;
                bfVar2.setOnDismissListener(py7Var);
                bfVar2.V = rf6.M0(2131749407, null);
                bfVar2.X = X2;
                alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                final int i3 = this.c;
                alertDialog$Builder.j(M0, new te() {
                    @Override
                    public final void q(bf bfVar3, int i4) {
                        t75 t75Var2 = t75Var;
                        Context context2 = context;
                        int i5 = i3;
                        wue wueVar2 = wueVar;
                        if (!ly7.U0(context2, i5, wueVar2, t75Var2.b + longValue, 2131749476)) {
                            return;
                        }
                        t11 h = bfVar3.h(i4, true, true);
                        h.d();
                        ky7 ky7Var = new ky7(new boolean[1], h, bfVar3, (byte) 1);
                        zArr[0] = true;
                        HashSet hashSet = uy7.b;
                        long j4 = j3;
                        hashSet.add(Long.valueOf(j4));
                        uy7.j(j4, 300000L);
                        c.F(i5).w0(t75Var2, new zg1(j4, ky7Var, context2, i5, wueVar2, j41Var), new qbf(ky7Var, j4, idcVar, (byte) 5), new uu(j4, ky7Var, (byte) 23));
                    }
                });
                alertDialog$Builder.o();
                return;
        }
    }

    public dw7(Context context, String[] strArr, fee feeVar, int i, y85 y85Var, String str, wue wueVar) {
        this.b = context;
        this.e = strArr;
        this.f = feeVar;
        this.c = i;
        this.g = y85Var;
        this.h = str;
        this.d = wueVar;
    }
}
