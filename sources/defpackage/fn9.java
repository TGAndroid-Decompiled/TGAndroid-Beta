package defpackage;

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class fn9 implements s42 {
    public final w22 a;
    public final nn9 b;

    public fn9(nn9 nn9Var, w22 w22Var) {
        this.b = nn9Var;
        this.a = w22Var;
    }

    @Override
    public final void l(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        String str2;
        boolean isEmpty = arrayList.isEmpty();
        nn9 nn9Var = this.b;
        if (!isEmpty) {
            nn9Var.Q.d2((String) arrayList.get(0));
        } else if (!arrayList3.isEmpty()) {
            dp9 dp9Var = nn9Var.Q;
            e97 e97Var = (e97) arrayList3.get(0);
            dp9Var.getClass();
            if (e97Var != null && e97Var.F0() != null) {
                TLRPC.Document F0 = e97Var.F0();
                TLRPC.Message message = e97Var.k;
                if (message != null) {
                    str2 = message.attachPath;
                } else {
                    str2 = null;
                }
                dp9Var.e2(F0, str2);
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
            ef4.g(e, true);
        }
    }

    @Override
    public final void T() {
    }

    @Override
    public final void n(ArrayList arrayList, boolean z, int i, long j) {
    }
}
