package defpackage;

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class lp9 implements x42 {
    public final b32 a;
    public final tp9 b;

    public lp9(tp9 tp9Var, b32 b32Var) {
        this.b = tp9Var;
        this.a = b32Var;
    }

    @Override
    public final void A() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("*/*");
            this.b.startActivityForResult(intent, 21);
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }

    @Override
    public final void l(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        String str2;
        boolean isEmpty = arrayList.isEmpty();
        tp9 tp9Var = this.b;
        if (!isEmpty) {
            tp9Var.Q.e2((String) arrayList.get(0));
        } else if (!arrayList3.isEmpty()) {
            jr9 jr9Var = tp9Var.Q;
            ab7 ab7Var = (ab7) arrayList3.get(0);
            jr9Var.getClass();
            if (ab7Var != null && ab7Var.F0() != null) {
                TLRPC.Document F0 = ab7Var.F0();
                TLRPC.Message message = ab7Var.k;
                if (message != null) {
                    str2 = message.attachPath;
                } else {
                    str2 = null;
                }
                jr9Var.f2(F0, str2);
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
