package defpackage;

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class qn9 implements x42 {
    public final b32 a;
    public final yn9 b;

    public qn9(yn9 yn9Var, b32 b32Var) {
        this.b = yn9Var;
        this.a = b32Var;
    }

    @Override
    public final void A() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("*/*");
            this.b.startActivityForResult(intent, 21);
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override
    public final void l(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        String str2;
        boolean isEmpty = arrayList.isEmpty();
        yn9 yn9Var = this.b;
        if (!isEmpty) {
            yn9Var.Q.e2((String) arrayList.get(0));
        } else if (!arrayList3.isEmpty()) {
            op9 op9Var = yn9Var.Q;
            k97 k97Var = (k97) arrayList3.get(0);
            op9Var.getClass();
            if (k97Var != null && k97Var.F0() != null) {
                TLRPC.Document F0 = k97Var.F0();
                TLRPC.Message message = k97Var.k;
                if (message != null) {
                    str2 = message.attachPath;
                } else {
                    str2 = null;
                }
                op9Var.f2(F0, str2);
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
