package defpackage;

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class f92 implements r42 {
    public final v22 a;
    public final h92 b;

    public f92(h92 h92Var, v22 v22Var) {
        this.b = h92Var;
        this.a = v22Var;
    }

    @Override
    public final void E() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("*/*");
            this.b.d.n1.startActivityForResult(intent, 21);
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override
    public final void m(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        String str2;
        mq9 mq9Var = this.b.N;
        if (!arrayList.isEmpty()) {
            mq9Var.g2((String) arrayList.get(0));
        } else if (!arrayList3.isEmpty()) {
            xa7 xa7Var = (xa7) arrayList3.get(0);
            mq9Var.getClass();
            if (xa7Var != null && xa7Var.I0() != null) {
                TLRPC.Document I0 = xa7Var.I0();
                TLRPC.Message message = xa7Var.k;
                if (message != null) {
                    str2 = message.attachPath;
                } else {
                    str2 = null;
                }
                mq9Var.h2(I0, str2);
            }
        }
        this.a.V(true);
    }

    @Override
    public final void Z() {
    }

    @Override
    public final void o(ArrayList arrayList, boolean z, int i, long j) {
    }
}
