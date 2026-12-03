package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class lm7 implements View.OnClickListener {
    public final byte a;
    public final qm7 b;

    public lm7(qm7 qm7Var, byte b) {
        this.a = b;
        this.b = qm7Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        qm7 qm7Var = this.b;
        switch (b) {
            case 0:
                pm7 pm7Var = qm7Var.h2;
                HashSet hashSet = qm7Var.U1;
                if (hashSet.size() != 0 && pm7Var != null) {
                    ArrayList arrayList = new ArrayList();
                    for (TLRPC.User user : qm7Var.Z1.values()) {
                        if (hashSet.contains(Long.valueOf(user.id))) {
                            arrayList.add(Long.valueOf(user.id));
                        }
                    }
                    pm7Var.a(arrayList);
                    qm7Var.dismiss();
                    return;
                }
                return;
            default:
                qm7Var.U1.clear();
                qm7Var.P1.d.b(true);
                qm7Var.W0(true, false);
                return;
        }
    }
}
