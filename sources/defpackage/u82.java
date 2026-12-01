package defpackage;

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class u82 implements f42 {
    public final j22 a;
    public final w82 b;

    public u82(w82 w82Var, j22 j22Var) {
        this.b = w82Var;
        this.a = j22Var;
    }

    @Override
    public final void k(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        String str2;
        hn9 hn9Var = this.b.K;
        if (!arrayList.isEmpty()) {
            hn9Var.d2((String) arrayList.get(0));
        } else if (!arrayList3.isEmpty()) {
            a87 a87Var = (a87) arrayList3.get(0);
            hn9Var.getClass();
            if (a87Var != null && a87Var.F0() != null) {
                TLRPC.Document F0 = a87Var.F0();
                TLRPC.Message message = a87Var.k;
                if (message != null) {
                    str2 = message.attachPath;
                } else {
                    str2 = null;
                }
                hn9Var.e2(F0, str2);
            }
        }
        this.a.W(true);
    }

    @Override
    public final void z() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("*/*");
            this.b.d.k1.startActivityForResult(intent, 21);
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    @Override
    public final void S() {
    }

    @Override
    public final void m(ArrayList arrayList, boolean z, int i, long j) {
    }
}
