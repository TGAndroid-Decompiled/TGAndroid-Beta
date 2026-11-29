package defpackage;

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class hj9 implements l42 {
    public final o22 a;
    public final qj9 b;

    public hj9(qj9 qj9Var, o22 o22Var) {
        this.b = qj9Var;
        this.a = o22Var;
    }

    @Override
    public final void k(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        String str2;
        boolean isEmpty = arrayList.isEmpty();
        qj9 qj9Var = this.b;
        if (!isEmpty) {
            qj9Var.Q.Z1((String) arrayList.get(0));
        } else if (!arrayList3.isEmpty()) {
            hl9 hl9Var = qj9Var.Q;
            s67 s67Var = (s67) arrayList3.get(0);
            hl9Var.getClass();
            if (s67Var != null && s67Var.F0() != null) {
                TLRPC.Document F0 = s67Var.F0();
                TLRPC.Message message = s67Var.k;
                if (message != null) {
                    str2 = message.attachPath;
                } else {
                    str2 = null;
                }
                hl9Var.a2(F0, str2);
            }
        }
        this.a.a(true);
    }

    @Override
    public final void y() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("*/*");
            this.b.startActivityForResult(intent, 21);
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override
    public final void S() {
    }

    @Override
    public final void m(ArrayList arrayList, boolean z, int i, long j) {
    }
}
