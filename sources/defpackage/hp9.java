package defpackage;

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class hp9 implements x42 {
    public final b32 a;
    public final pp9 b;

    public hp9(pp9 pp9Var, b32 b32Var) {
        this.b = pp9Var;
        this.a = b32Var;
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
        pp9 pp9Var = this.b;
        if (!isEmpty) {
            pp9Var.Q.e2((String) arrayList.get(0));
        } else if (!arrayList3.isEmpty()) {
            gr9 gr9Var = pp9Var.Q;
            xa7 xa7Var = (xa7) arrayList3.get(0);
            gr9Var.getClass();
            if (xa7Var != null && xa7Var.F0() != null) {
                TLRPC.Document F0 = xa7Var.F0();
                TLRPC.Message message = xa7Var.k;
                if (message != null) {
                    str2 = message.attachPath;
                } else {
                    str2 = null;
                }
                gr9Var.f2(F0, str2);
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
