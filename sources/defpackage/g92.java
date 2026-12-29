package defpackage;

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class g92 implements s42 {
    public final w22 a;
    public final i92 b;

    public g92(i92 i92Var, w22 w22Var) {
        this.b = i92Var;
        this.a = w22Var;
    }

    @Override
    public final void E() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("*/*");
            this.b.d.n1.startActivityForResult(intent, 21);
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override
    public final void m(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        String str2;
        fs9 fs9Var = this.b.N;
        if (!arrayList.isEmpty()) {
            fs9Var.g2((String) arrayList.get(0));
        } else if (!arrayList3.isEmpty()) {
            dc7 dc7Var = (dc7) arrayList3.get(0);
            fs9Var.getClass();
            if (dc7Var != null && dc7Var.I0() != null) {
                TLRPC.Document I0 = dc7Var.I0();
                TLRPC.Message message = dc7Var.k;
                if (message != null) {
                    str2 = message.attachPath;
                } else {
                    str2 = null;
                }
                fs9Var.h2(I0, str2);
            }
        }
        this.a.W(true);
    }

    @Override
    public final void a0() {
    }

    @Override
    public final void o(ArrayList arrayList, boolean z, int i, long j) {
    }
}
