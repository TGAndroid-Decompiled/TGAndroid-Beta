package defpackage;

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class gb2 implements p62 {
    public final t42 a;
    public final ib2 b;

    public gb2(ib2 ib2Var, t42 t42Var) {
        this.b = ib2Var;
        this.a = t42Var;
    }

    @Override
    public final void D() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("*/*");
            this.b.d.n1.startActivityForResult(intent, 21);
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override
    public final void m(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        String str2;
        uz9 uz9Var = this.b.N;
        if (!arrayList.isEmpty()) {
            uz9Var.g2((String) arrayList.get(0));
        } else if (!arrayList3.isEmpty()) {
            vh7 vh7Var = (vh7) arrayList3.get(0);
            uz9Var.getClass();
            if (vh7Var != null && vh7Var.I0() != null) {
                TLRPC.Document I0 = vh7Var.I0();
                TLRPC.Message message = vh7Var.k;
                if (message != null) {
                    str2 = message.attachPath;
                } else {
                    str2 = null;
                }
                uz9Var.h2(I0, str2);
            }
        }
        this.a.V(true);
    }

    @Override
    public final void Y() {
    }

    @Override
    public final void o(ArrayList arrayList, boolean z, int i, long j) {
    }
}
