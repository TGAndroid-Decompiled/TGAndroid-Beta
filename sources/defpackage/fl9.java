package defpackage;

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class fl9 implements f42 {
    public final j22 a;
    public final nl9 b;

    public fl9(nl9 nl9Var, j22 j22Var) {
        this.b = nl9Var;
        this.a = j22Var;
    }

    @Override
    public final void k(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        String str2;
        boolean isEmpty = arrayList.isEmpty();
        nl9 nl9Var = this.b;
        if (!isEmpty) {
            nl9Var.Q.d2((String) arrayList.get(0));
        } else if (!arrayList3.isEmpty()) {
            en9 en9Var = nl9Var.Q;
            z77 z77Var = (z77) arrayList3.get(0);
            en9Var.getClass();
            if (z77Var != null && z77Var.F0() != null) {
                TLRPC.Document F0 = z77Var.F0();
                TLRPC.Message message = z77Var.k;
                if (message != null) {
                    str2 = message.attachPath;
                } else {
                    str2 = null;
                }
                en9Var.e2(F0, str2);
            }
        }
        this.a.W(true);
    }

    @Override
    public final void z() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("*/*");
            this.b.startActivityForResult(intent, 21);
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override
    public final void S() {
    }

    @Override
    public final void m(ArrayList arrayList, boolean z, int i, long j) {
    }
}
