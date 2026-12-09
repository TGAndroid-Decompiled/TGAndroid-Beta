package defpackage;

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class ko9 implements b52 {
    public final f32 a;
    public final so9 b;

    public ko9(so9 so9Var, f32 f32Var) {
        this.b = so9Var;
        this.a = f32Var;
    }

    @Override
    public final void A() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("*/*");
            this.b.startActivityForResult(intent, 21);
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override
    public final void l(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        String str2;
        boolean isEmpty = arrayList.isEmpty();
        so9 so9Var = this.b;
        if (!isEmpty) {
            so9Var.Q.e2((String) arrayList.get(0));
        } else if (!arrayList3.isEmpty()) {
            jq9 jq9Var = so9Var.Q;
            pa7 pa7Var = (pa7) arrayList3.get(0);
            jq9Var.getClass();
            if (pa7Var != null && pa7Var.F0() != null) {
                TLRPC.Document F0 = pa7Var.F0();
                TLRPC.Message message = pa7Var.k;
                if (message != null) {
                    str2 = message.attachPath;
                } else {
                    str2 = null;
                }
                jq9Var.f2(F0, str2);
            }
        }
        this.a.W(true);
    }

    @Override
    public final void T() {
    }

    @Override
    public final void n(ArrayList arrayList, boolean z, int i, long j) {
    }
}
