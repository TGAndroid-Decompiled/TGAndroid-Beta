package defpackage;

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class lw9 implements z52 {
    public final d42 a;
    public final tw9 b;

    public lw9(tw9 tw9Var, d42 d42Var) {
        this.b = tw9Var;
        this.a = d42Var;
    }

    @Override
    public final void D() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("*/*");
            this.b.startActivityForResult(intent, 21);
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override
    public final void m(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        String str2;
        boolean isEmpty = arrayList.isEmpty();
        tw9 tw9Var = this.b;
        if (!isEmpty) {
            tw9Var.T.e2((String) arrayList.get(0));
        } else if (!arrayList3.isEmpty()) {
            ky9 ky9Var = tw9Var.T;
            ug7 ug7Var = (ug7) arrayList3.get(0);
            ky9Var.getClass();
            if (ug7Var != null && ug7Var.F0() != null) {
                TLRPC.Document F0 = ug7Var.F0();
                TLRPC.Message message = ug7Var.k;
                if (message != null) {
                    str2 = message.attachPath;
                } else {
                    str2 = null;
                }
                ky9Var.f2(F0, str2);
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
