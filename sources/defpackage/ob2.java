package defpackage;

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class ob2 implements w62 {
    public final a52 a;
    public final qb2 b;

    public ob2(qb2 qb2Var, a52 a52Var) {
        this.b = qb2Var;
        this.a = a52Var;
    }

    @Override
    public final void E() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("*/*");
            this.b.d.n1.startActivityForResult(intent, 21);
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override
    public final void m(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        String str2;
        b0a b0aVar = this.b.N;
        if (!arrayList.isEmpty()) {
            b0aVar.f2((String) arrayList.get(0));
        } else if (!arrayList3.isEmpty()) {
            fi7 fi7Var = (fi7) arrayList3.get(0);
            b0aVar.getClass();
            if (fi7Var != null && fi7Var.I0() != null) {
                TLRPC.Document I0 = fi7Var.I0();
                TLRPC.Message message = fi7Var.k;
                if (message != null) {
                    str2 = message.attachPath;
                } else {
                    str2 = null;
                }
                b0aVar.g2(I0, str2);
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
