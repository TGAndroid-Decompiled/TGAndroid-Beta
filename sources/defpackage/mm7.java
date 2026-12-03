package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class mm7 implements View.OnClickListener {
    public final byte a;
    public final rm7 b;

    public mm7(rm7 rm7Var, byte b) {
        this.a = b;
        this.b = rm7Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        rm7 rm7Var = this.b;
        switch (b) {
            case 0:
                qm7 qm7Var = rm7Var.h2;
                HashSet hashSet = rm7Var.U1;
                if (hashSet.size() != 0 && qm7Var != null) {
                    ArrayList arrayList = new ArrayList();
                    for (TLRPC.User user : rm7Var.Z1.values()) {
                        if (hashSet.contains(Long.valueOf(user.id))) {
                            arrayList.add(Long.valueOf(user.id));
                        }
                    }
                    qm7Var.a(arrayList);
                    rm7Var.dismiss();
                    return;
                }
                return;
            default:
                rm7Var.U1.clear();
                rm7Var.P1.d.b(true);
                rm7Var.W0(true, false);
                return;
        }
    }
}
