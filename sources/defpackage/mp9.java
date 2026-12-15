package defpackage;

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class mp9 implements x42 {
    public final b32 a;
    public final up9 b;

    public mp9(up9 up9Var, b32 b32Var) {
        this.b = up9Var;
        this.a = b32Var;
    }

    @Override
    public final void A() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("*/*");
            this.b.startActivityForResult(intent, 21);
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override
    public final void l(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        String str2;
        boolean isEmpty = arrayList.isEmpty();
        up9 up9Var = this.b;
        if (!isEmpty) {
            up9Var.Q.e2((String) arrayList.get(0));
        } else if (!arrayList3.isEmpty()) {
            kr9 kr9Var = up9Var.Q;
            bb7 bb7Var = (bb7) arrayList3.get(0);
            kr9Var.getClass();
            if (bb7Var != null && bb7Var.F0() != null) {
                TLRPC.Document F0 = bb7Var.F0();
                TLRPC.Message message = bb7Var.k;
                if (message != null) {
                    str2 = message.attachPath;
                } else {
                    str2 = null;
                }
                kr9Var.f2(F0, str2);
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
