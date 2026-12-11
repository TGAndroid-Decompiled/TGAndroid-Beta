package defpackage;

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class co9 implements x42 {
    public final b32 a;
    public final ko9 b;

    public co9(ko9 ko9Var, b32 b32Var) {
        this.b = ko9Var;
        this.a = b32Var;
    }

    @Override
    public final void A() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("*/*");
            this.b.startActivityForResult(intent, 21);
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override
    public final void l(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        String str2;
        boolean isEmpty = arrayList.isEmpty();
        ko9 ko9Var = this.b;
        if (!isEmpty) {
            ko9Var.Q.e2((String) arrayList.get(0));
        } else if (!arrayList3.isEmpty()) {
            cq9 cq9Var = ko9Var.Q;
            ca7 ca7Var = (ca7) arrayList3.get(0);
            cq9Var.getClass();
            if (ca7Var != null && ca7Var.F0() != null) {
                TLRPC.Document F0 = ca7Var.F0();
                TLRPC.Message message = ca7Var.k;
                if (message != null) {
                    str2 = message.attachPath;
                } else {
                    str2 = null;
                }
                cq9Var.f2(F0, str2);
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
