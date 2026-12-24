package defpackage;

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class kr9 implements r42 {
    public final u22 a;
    public final sr9 b;

    public kr9(sr9 sr9Var, u22 u22Var) {
        this.b = sr9Var;
        this.a = u22Var;
    }

    @Override
    public final void A() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("*/*");
            this.b.startActivityForResult(intent, 21);
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override
    public final void l(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        String str2;
        boolean isEmpty = arrayList.isEmpty();
        sr9 sr9Var = this.b;
        if (!isEmpty) {
            sr9Var.Q.f2((String) arrayList.get(0));
        } else if (!arrayList3.isEmpty()) {
            ht9 ht9Var = sr9Var.Q;
            fc7 fc7Var = (fc7) arrayList3.get(0);
            ht9Var.getClass();
            if (fc7Var != null && fc7Var.I0() != null) {
                TLRPC.Document I0 = fc7Var.I0();
                TLRPC.Message message = fc7Var.k;
                if (message != null) {
                    str2 = message.attachPath;
                } else {
                    str2 = null;
                }
                ht9Var.g2(I0, str2);
            }
        }
        this.a.V(true);
    }

    @Override
    public final void S() {
    }

    @Override
    public final void n(ArrayList arrayList, boolean z, int i, long j) {
    }
}
